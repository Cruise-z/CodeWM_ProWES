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
        assertEquals("duplicate", result2.getError(), "Error should be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("CODE1", "Name1");
        assertTrue(result1.isOk(), "Failed to create first record");

        Main.Record firstRecord = result1.getValue();
        assertNotNull(firstRecord, "Record should not be null");

        Main.Result<Main.Record> result2 = store.create("CODE2", "Name2");
        assertTrue(result2.isOk(), "Failed to create second record");

        Main.Record secondRecord = result2.getValue();
        assertNotNull(secondRecord, "Record should not be null");

        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk(), "Failed to update record name");

        Main.Record updatedRecord = updateResult.getValue();
        assertNotNull(updatedRecord, "Updated record should not be null");
        assertEquals("UpdatedName1", updatedRecord.getName(), "Record name did not update correctly");

        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk(), "Failed to delete record");

        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk(), "Failed to read record by ID");
        assertEquals(firstRecord.getId(), readByIdResult.getValue().getId(), "Record ID does not match");

        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk(), "Failed to read record by code");
        assertEquals(firstRecord.getId(), readByCodeResult.getValue().getId(), "Record ID does not match");

        Main.Page<Main.Record> listResult = store.list("", 0, 100);
        assertEquals(1, listResult.getTotal(), "List result total is incorrect");
        assertEquals(1, listResult.getItems().size(), "List result item count is incorrect");
        assertEquals(firstRecord.getId(), listResult.getItems().get(0).getId(), "List result record ID does not match");

        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size(), "Audit event count is incorrect");
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType(), "Audit event type is incorrect");
        assertEquals(firstRecord.getId(), auditEvents.get(0).getRecordId(), "Audit event ID does not match");
        assertEquals(firstRecord.getCode(), auditEvents.get(0).getCode(), "Audit event code does not match");
        assertEquals(firstRecord.getName(), auditEvents.get(0).getName(), "Audit event name does not match");

        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType(), "Audit event type is incorrect");
        assertEquals(firstRecord.getId(), auditEvents.get(1).getRecordId(), "Audit event ID does not match");
        assertEquals(updatedRecord.getCode(), auditEvents.get(1).getCode(), "Audit event code does not match");
        assertEquals(updatedRecord.getName(), auditEvents.get(1).getName(), "Audit event name does not match");

        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType(), "Audit event type is incorrect");
        assertEquals(secondRecord.getId(), auditEvents.get(2).getRecordId(), "Audit event ID does not match");
        assertEquals(secondRecord.getCode(), auditEvents.get(2).getCode(), "Audit event code does not match");
        assertEquals(secondRecord.getName(), auditEvents.get(2).getName(), "Audit event name does not match");
    }

    private static class OutputCapture {
        private final java.io.ByteArrayOutputStream outContent;
        private final java.util.logging.StreamHandler streamHandler;

        public OutputCapture() {
            this.outContent = new java.io.ByteArrayOutputStream();
            this.streamHandler = new java.util.logging.StreamHandler(outContent, null);
            java.util.logging.Logger rootLogger = java.util.logging.Logger.getLogger("");
            rootLogger.addHandler(this.streamHandler);
            rootLogger.setUseParentHandlers(false); // Disable parent handlers to avoid double-output
        }

        public void startCapture() {
            streamHandler.setLevel(java.util.logging.Level.ALL);
            streamHandler.flush();
            streamHandler.start();
        }

        public String stopCapture() {
            streamHandler.flush();
            streamHandler.close();
            return outContent.toString();
        }
    }
}