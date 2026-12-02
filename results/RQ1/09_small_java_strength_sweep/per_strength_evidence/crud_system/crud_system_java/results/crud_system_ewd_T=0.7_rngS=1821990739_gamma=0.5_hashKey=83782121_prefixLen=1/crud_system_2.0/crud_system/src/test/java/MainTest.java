import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final StringBuilder outContent = new StringBuilder();
        final java.io.ByteArrayOutputStream outStream = new java.io.ByteArrayOutputStream() {
            @Override
            public void write(int b) {
                outContent.append((char) b);
            }
        };

        System.setOut(new java.io.PrintStream(outStream));

        Main.main(new String[]{});

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
        System.setOut(System.out); // Reset to standard out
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
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("CODE1", "Name1");
        assertTrue(result1.isOk());
        Main.Record record1 = result1.getValue();

        Main.Result<Main.Record> result2 = store.create("CODE2", "Name2");
        assertTrue(result2.isOk());
        Main.Record record2 = result2.getValue();

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readRecord1 = readByIdResult.getValue();
        assertEquals(record1.getId(), readRecord1.getId());

        // Read by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        Main.Record readRecordByCode = readByCodeResult.getValue();
        assertEquals(record1.getCode(), readRecordByCode.getCode());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals(record1.getId(), items.get(0).getId());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals(record1.getCode(), event1.getCode());
        assertEquals(record1.getName(), event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(updatedRecord1.getId(), event2.getRecordId());
        assertEquals(updatedRecord1.getCode(), event2.getCode());
        assertEquals(updatedRecord1.getName(), event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals(record2.getCode(), event3.getCode());
        assertEquals(record2.getName(), event3.getName());
    }
}