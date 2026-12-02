import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        final String[] args = {};
        final String expectedOutput = "p10_crud_system_java OK\n";
        final OutputCapture capture = new OutputCapture();
        capture.startCapture();
        try {
            Main.main(args);
            final String output = capture.stopCapture();
            assertEquals(expectedOutput, output, "Main.main did not print the correct message");
        } catch (Exception e) {
            fail("Main.main threw an exception: " + e.getMessage());
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk(), "Failed to create first record");

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk(), "Second record creation should have failed due to duplicate code");
        assertEquals("duplicate", result2.getError(), "Error message should be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create Records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk(), "Failed to create first record");

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk(), "Failed to create second record");

        // Read Records
        Main.Result<Main.Record> resultReadById = store.readById(resultCreate1.getValue().getId());
        assertTrue(resultReadById.isOk(), "Failed to read record by ID");
        assertEquals("CODE1", resultReadById.getValue().getCode());

        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE1");
        assertTrue(resultReadByCode.isOk(), "Failed to read record by Code");
        assertEquals("Name1", resultReadByCode.getValue().getName());

        // Update Record
        Main.Result<Main.Record> resultUpdate = store.updateName(resultCreate1.getValue().getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk(), "Failed to update record name");

        Main.Record updatedRecord = resultUpdate.getValue();
        assertEquals("UpdatedName1", updatedRecord.getName());

        // Delete Record
        Main.Result<Boolean> resultDelete = store.delete(resultCreate2.getValue().getId());
        assertTrue(resultDelete.isOk(), "Failed to delete record");

        assertFalse(store.readById(resultCreate2.getValue().getId()).isOk(), "Record was not deleted");

        // List Records
        Main.Page<Main.Record> pageResult = store.list("", 0, 10);
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getItems().size());
        assertEquals(updatedRecord.getId(), pageResult.getItems().get(0).getId());

        // Audit Events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(1L, event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("Name1", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(2L, event2.getRecordId());
        assertEquals("CODE2", event2.getCode());
        assertEquals("Name2", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertEquals(1L, event3.getRecordId());
        assertEquals("CODE1", event3.getCode());
        assertEquals("UpdatedName1", event3.getName());

        Main.Result<Main.Record> resultReadDeleted = store.readById(resultCreate2.getValue().getId());
        assertFalse(resultReadDeleted.isOk(), "Deleted record still accessible");

        Main.Result<Main.Record> resultReadDeletedCode = store.readByCode("CODE2");
        assertFalse(resultReadDeletedCode.isOk(), "Deleted record still accessible by code");

        Main.Page<Main.Record> pageResultAfterDelete = store.list("", 0, 10);
        assertEquals(1, pageResultAfterDelete.getTotal());
        assertEquals(1, pageResultAfterDelete.getItems().size());

        Main.AuditEvent event4 = store.audit().get(3);
        assertEquals(Main.EventType.DELETE, event4.getType());
        assertEquals(2L, event4.getRecordId());
        assertEquals("CODE2", event4.getCode());
        assertEquals("Name2", event4.getName());
    }

    private static class OutputCapture {
        private final java.io.ByteArrayOutputStream outStream;
        private final java.io.OutputStream oldOut;

        public OutputCapture() {
            this.outStream = new java.io.ByteArrayOutputStream();
            this.oldOut = System.out;
        }

        public void startCapture() {
            System.setOut(new java.io.PrintStream(outStream));
        }

        public String stopCapture() {
            System.setOut(this.oldOut);
            return outStream.toString();
        }
    }
}