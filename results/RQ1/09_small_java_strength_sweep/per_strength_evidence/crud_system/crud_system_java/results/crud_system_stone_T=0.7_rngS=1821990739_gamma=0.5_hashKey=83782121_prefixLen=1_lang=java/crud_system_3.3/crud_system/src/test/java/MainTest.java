import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final String expectedOutput = "p10_crud_system_java OK\n";
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[0]);

        // Reset the standard output
        System.setOut(System.out);

        assertEquals(expectedOutput, outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
        assertNull(result2.getValue());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("CODE1", "Record1");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        Main.Result<Main.Record> result2 = store.create("CODE2", "Record2");
        assertTrue(result2.isOk());
        assertNotNull(result2.getValue());

        Main.Record record1 = result1.getValue();
        Main.Record record2 = result2.getValue();

        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedRecord1");
        assertTrue(updateResult.isOk());
        assertNotNull(updateResult.getValue());
        assertEquals("UpdatedRecord1", updateResult.getValue().getName());

        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        Main.Page<Main.Record> listResult = store.list("", 0, 100);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(record1.getId(), listResult.getItems().get(0).getId());

        Main.Record retrievedRecord = store.readById(record1.getId()).getValue();
        assertEquals(record1.getId(), retrievedRecord.getId());
        assertEquals(record1.getCode(), retrievedRecord.getCode());
        assertEquals("UpdatedRecord1", retrievedRecord.getName());

        Main.Record nonExistentRecord = store.readById(record2.getId()).getValue();
        assertNull(nonExistentRecord);

        Main.Record byCodeRecord = store.readByCode("CODE1").getValue();
        assertNotNull(byCodeRecord);
        assertEquals(record1.getId(), byCodeRecord.getId());

        Main.Record byNonExistentCodeRecord = store.readByCode("CODE2").getValue();
        assertNull(byNonExistentCodeRecord);

        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        Main.AuditEvent event1 = audits.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals(record1.getCode(), event1.getCode());
        assertEquals(record1.getName(), event1.getName());

        Main.AuditEvent event2 = audits.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(record2.getId(), event2.getRecordId());
        assertEquals(record2.getCode(), event2.getCode());
        assertEquals(record2.getName(), event2.getName());

        Main.AuditEvent event3 = audits.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertEquals(record1.getId(), event3.getRecordId());
        assertEquals(record1.getCode(), event3.getCode());
        assertEquals("UpdatedRecord1", event3.getName());

        Main.AuditEvent event4 = store.audit().get(3);
        assertEquals(4L, event4.getSeq());
        assertEquals(Main.EventType.DELETE, event4.getType());
        assertEquals(record2.getId(), event4.getRecordId());
        assertEquals(record2.getCode(), event4.getCode());
        assertEquals(record2.getName(), event4.getName());
    }
}