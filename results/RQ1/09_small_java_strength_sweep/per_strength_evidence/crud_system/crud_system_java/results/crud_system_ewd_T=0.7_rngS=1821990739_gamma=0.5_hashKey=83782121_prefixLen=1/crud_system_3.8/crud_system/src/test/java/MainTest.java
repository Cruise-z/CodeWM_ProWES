import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Locale;

class MainTest {

    @Test
    void test_main_prints_ok() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        Main.main(new String[]{});
        assertEquals("p10_crud_system_java OK\n", outputStream.toString());
        System.setOut(System.out); // Reset to standard output
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        Main.Page<Main.Record> listResult = store.list("", 0, 100);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(updatedRecord1, listResult.getItems().get(0));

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
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(updatedRecord1.getId(), event2.getRecordId());
        assertEquals(updatedRecord1.getCode(), event2.getCode());
        assertEquals(updatedRecord1.getName(), event2.getName());

        Main.AuditEvent event3 = audits.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals(record2.getCode(), event3.getCode());
        assertEquals(record2.getName(), event3.getName());
    }
}