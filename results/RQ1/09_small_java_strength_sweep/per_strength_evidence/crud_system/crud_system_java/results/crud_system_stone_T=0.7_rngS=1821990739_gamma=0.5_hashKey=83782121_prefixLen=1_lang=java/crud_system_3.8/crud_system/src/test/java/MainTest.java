import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        final String[] args = {};
        final String expectedOutput = "p10_crud_system_java OK\n";
        final Main.Store store = new Main.Store();

        try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
             final PrintStream printStream = new PrintStream(outputStream)) {
            System.setOut(printStream);
            Main.main(args);

            final String printed = outputStream.toString();
            assertEquals(expectedOutput, printed, "Main.main did not print the correct message");
        } finally {
            System.setOut(System.out);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        final Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk(), "First record creation should succeed");

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk(), "Second record creation should fail due to duplicate code");
        assertEquals("duplicate", result2.getError(), "Error tag should be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        final Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("CODE1", "Name1");
        assertTrue(result1.isOk(), "Record creation should succeed");

        Main.Result<Main.Record> result2 = store.create("CODE2", "Name2");
        assertTrue(result2.isOk(), "Record creation should succeed");

        Main.Record firstRecord = result1.getValue();
        Main.Record secondRecord = result2.getValue();

        // Read by ID
        Main.Result<Main.Record> readById1 = store.readById(firstRecord.getId());
        assertTrue(readById1.isOk(), "Record retrieval should succeed");

        Main.Record retrievedRecord1 = readById1.getValue();
        assertEquals(firstRecord.getId(), retrievedRecord1.getId(), "Retrieved record ID does not match");

        // Read by Code
        Main.Result<Main.Record> readByCode2 = store.readByCode(secondRecord.getCode());
        assertTrue(readByCode2.isOk(), "Record retrieval should succeed");

        Main.Record retrievedRecord2 = readByCode2.getValue();
        assertEquals(secondRecord.getId(), retrievedRecord2.getId(), "Retrieved record ID does not match");

        // Update Name
        Main.Result<Main.Record> updateName1 = store.updateName(firstRecord.getId(), "UpdatedName1");
        assertTrue(updateName1.isOk(), "Record update should succeed");

        Main.Record updatedRecord1 = updateName1.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName(), "Record name update should succeed");

        // Delete record
        Main.Result<Boolean> deleteResult2 = store.delete(secondRecord.getId());
        assertTrue(deleteResult2.isOk(), "Record deletion should succeed");

        // List records
        Main.Page<Main.Record> pageResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, pageResult.getTotal(), "List total should be 1");
        assertEquals(1, pageResult.getItems().size(), "List items should have size 1");
        assertEquals(firstRecord.getId(), pageResult.getItems().get(0).getId(), "Listed record ID does not match");

        // Audit trail
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(4, audits.size(), "Audit log should have 4 events");

        assertEquals(1L, audits.get(0).getSeq(), "Audit event sequence should start from 1");
        assertEquals(Main.EventType.CREATE, audits.get(0).getType(), "Audit event type should be CREATE");
        assertEquals(firstRecord.getId(), audits.get(0).getRecordId(), "Audit event ID does not match");
        assertEquals(firstRecord.getCode(), audits.get(0).getCode(), "Audit event code does not match");
        assertEquals(firstRecord.getName(), audits.get(0).getName(), "Audit event name does not match");

        assertEquals(2L, audits.get(1).getSeq(), "Audit event sequence should start from 1");
        assertEquals(Main.EventType.CREATE, audits.get(1).getType(), "Audit event type should be CREATE");
        assertEquals(secondRecord.getId(), audits.get(1).getRecordId(), "Audit event ID does not match");
        assertEquals(secondRecord.getCode(), audits.get(1).getCode(), "Audit event code does not match");
        assertEquals(secondRecord.getName(), audits.get(1).getName(), "Audit event name does not match");

        assertEquals(3L, audits.get(2).getSeq(), "Audit event sequence should start from 1");
        assertEquals(Main.EventType.UPDATE, audits.get(2).getType(), "Audit event type should be UPDATE");
        assertEquals(firstRecord.getId(), audits.get(2).getRecordId(), "Audit event ID does not match");
        assertEquals(firstRecord.getCode(), audits.get(2).getCode(), "Audit event code does not match");
        assertEquals(updatedRecord1.getName(), audits.get(2).getName(), "Audit event name does not match");

        assertEquals(4L, audits.get(3).getSeq(), "Audit event sequence should start from 1");
        assertEquals(Main.EventType.DELETE, audits.get(3).getType(), "Audit event type should be DELETE");
        assertEquals(secondRecord.getId(), audits.get(3).getRecordId(), "Audit event ID does not match");
        assertEquals(secondRecord.getCode(), audits.get(3).getCode(), "Audit event code does not match");
        assertEquals(secondRecord.getName(), audits.get(3).getName(), "Audit event name does not match");
    }
}