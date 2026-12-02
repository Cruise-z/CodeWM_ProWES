import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final String expectedOutput = "p10_crud_system_java OK\n";
        final var originalOut = System.out;
        try {
            final var outContent = new java.io.ByteArrayOutputStream();
            System.setOut(new java.io.PrintStream(outContent));

            // Call the main method
            Main.main(new String[]{});

            // Reset the standard output and assert the captured output
            System.setOut(originalOut);
            assertEquals(expectedOutput, outContent.toString());
        } catch (AssertionError | Exception e) {
            System.setOut(originalOut);
            throw e;
        }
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

        // Create two records
        Main.Result<Main.Record> result1 = store.create("CODE1", "Name1");
        assertTrue(result1.isOk());
        Main.Record record1 = result1.getValue();

        Main.Result<Main.Record> result2 = store.create("CODE2", "Name2");
        assertTrue(result2.isOk());
        Main.Record record2 = result2.getValue();

        // Read by ID
        Main.Result<Main.Record> readById1 = store.readById(record1.getId());
        assertTrue(readById1.isOk());
        assertEquals(record1, readById1.getValue());

        Main.Result<Main.Record> readById2 = store.readById(record2.getId());
        assertTrue(readById2.isOk());
        assertEquals(record2, readById2.getValue());

        // Read by Code
        Main.Result<Main.Record> readByCode1 = store.readByCode("CODE1");
        assertTrue(readByCode1.isOk());
        assertEquals(record1, readByCode1.getValue());

        Main.Result<Main.Record> readByCode2 = store.readByCode("CODE2");
        assertTrue(readByCode2.isOk());
        assertEquals(record2, readByCode2.getValue());

        // Update the first record's name
        Main.Result<Main.Record> updateNameResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateNameResult.isOk());
        Main.Record updatedRecord1 = updateNameResult.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 100);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedRecord1, listResult.getItems().get(0));

        // List records by query
        Main.Page<Main.Record> listByQueryResult = store.list("updatedname1", 0, 100);
        assertEquals(1, listByQueryResult.getTotal());
        assertEquals(updatedRecord1, listByQueryResult.getItems().get(0));

        // Audit trail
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
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(record2.getId(), event2.getRecordId());
        assertEquals(record2.getCode(), event2.getCode());
        assertEquals(record2.getName(), event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertEquals(updatedRecord1.getId(), event3.getRecordId());
        assertEquals(updatedRecord1.getCode(), event3.getCode());
        assertEquals(updatedRecord1.getName(), event3.getName());

        Main.AuditEvent event4 = store.audit().get(3);
        assertEquals(4L, event4.getSeq());
        assertEquals(Main.EventType.DELETE, event4.getType());
        assertEquals(record2.getId(), event4.getRecordId());
        assertEquals(record2.getCode(), event4.getCode());
        assertEquals(record2.getName(), event4.getName());
    }
}