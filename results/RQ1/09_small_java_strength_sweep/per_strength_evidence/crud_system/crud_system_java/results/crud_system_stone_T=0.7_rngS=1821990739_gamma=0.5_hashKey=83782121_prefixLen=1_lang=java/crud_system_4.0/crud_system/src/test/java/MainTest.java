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

        assertNotNull(firstRecord, "Record should not be null");
        assertNotNull(secondRecord, "Record should not be null");

        // Read by ID
        Main.Result<Main.Record> readById = store.readById(firstRecord.getId());
        assertTrue(readById.isOk(), "Record retrieval should succeed");

        Main.Record retrievedRecord = readById.getValue();
        assertNotNull(retrievedRecord, "Retrieved record should not be null");
        assertEquals(firstRecord.getId(), retrievedRecord.getId(), "Record IDs should match");
        assertEquals(firstRecord.getCode(), retrievedRecord.getCode(), "Record codes should match");
        assertEquals(firstRecord.getName(), retrievedRecord.getName(), "Record names should match");

        // Read by Code
        Main.Result<Main.Record> readByCode = store.readByCode(firstRecord.getCode());
        assertTrue(readByCode.isOk(), "Record retrieval should succeed");

        Main.Record retrievedRecordByCode = readByCode.getValue();
        assertNotNull(retrievedRecordByCode, "Retrieved record by code should not be null");
        assertEquals(firstRecord.getId(), retrievedRecordByCode.getId(), "Record IDs should match");
        assertEquals(firstRecord.getCode(), retrievedRecordByCode.getCode(), "Record codes should match");
        assertEquals(firstRecord.getName(), retrievedRecordByCode.getName(), "Record names should match");

        // Update name
        Main.Result<Main.Record> updateName = store.updateName(firstRecord.getId(), "UpdatedName1");
        assertTrue(updateName.isOk(), "Record name update should succeed");

        Main.Record updatedRecord = updateName.getValue();
        assertNotNull(updatedRecord, "Updated record should not be null");
        assertEquals(firstRecord.getId(), updatedRecord.getId(), "Record IDs should match");
        assertEquals(firstRecord.getCode(), updatedRecord.getCode(), "Record codes should remain the same");
        assertEquals("UpdatedName1", updatedRecord.getName(), "Record name should be updated");

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk(), "Record deletion should succeed");

        Main.Record nonExistingRecord = store.readById(secondRecord.getId()).getValue();
        assertNull(nonExistingRecord, "Deleted record should not exist");

        // List records
        Main.Page<Main.Record> page = store.list("", 0, 100);
        assertEquals(1, page.getTotal(), "Only one record should remain");
        assertEquals(1, page.getItems().size(), "Only one record should remain in the list");
        assertEquals(firstRecord.getId(), page.getItems().get(0).getId(), "Record IDs should match");
        assertEquals(firstRecord.getCode(), page.getItems().get(0).getCode(), "Record codes should remain the same");
        assertEquals("UpdatedName1", page.getItems().get(0).getName(), "Record name should remain the same");

        // Audit trail
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(5, audits.size(), "Audit log should have 5 entries");

        assertEquals(1, audits.get(0).getSeq(), "Audit sequence number should start from 1");
        assertEquals(Main.EventType.CREATE, audits.get(0).getType(), "Audit type should be CREATE");
        assertEquals(firstRecord.getId(), audits.get(0).getRecordId(), "Audit record ID should match");
        assertEquals(firstRecord.getCode(), audits.get(0).getCode(), "Audit record code should match");
        assertEquals(firstRecord.getName(), audits.get(0).getName(), "Audit record name should match");

        assertEquals(2, audits.get(1).getSeq(), "Audit sequence number should start from 1");
        assertEquals(Main.EventType.CREATE, audits.get(1).getType(), "Audit type should be CREATE");
        assertEquals(secondRecord.getId(), audits.get(1).getRecordId(), "Audit record ID should match");
        assertEquals(secondRecord.getCode(), audits.get(1).getCode(), "Audit record code should match");
        assertEquals(secondRecord.getName(), audits.get(1).getName(), "Audit record name should match");

        assertEquals(3, audits.get(2).getSeq(), "Audit sequence number should start from 1");
        assertEquals(Main.EventType.UPDATE, audits.get(2).getType(), "Audit type should be UPDATE");
        assertEquals(firstRecord.getId(), audits.get(2).getRecordId(), "Audit record ID should match");
        assertEquals(firstRecord.getCode(), audits.get(2).getCode(), "Audit record code should remain the same");
        assertEquals(updatedRecord.getName(), audits.get(2).getName(), "Audit record name should reflect update");

        assertEquals(4, audits.get(3).getSeq(), "Audit sequence number should start from 1");
        assertEquals(Main.EventType.DELETE, audits.get(3).getType(), "Audit type should be DELETE");
        assertEquals(secondRecord.getId(), audits.get(3).getRecordId(), "Audit record ID should match");
        assertEquals(secondRecord.getCode(), audits.get(3).getCode(), "Audit record code should remain the same");
        assertEquals(secondRecord.getName(), audits.get(3).getName(), "Audit record name should remain the same");

        assertEquals(5, audits.get(4).getSeq(), "Audit sequence number should start from 1");
        assertEquals(Main.EventType.CREATE, audits.get(4).getType(), "Audit type should be CREATE");
        assertEquals(firstRecord.getId(), audits.get(4).getRecordId(), "Audit record ID should match");
        assertEquals(firstRecord.getCode(), audits.get(4).getCode(), "Audit record code should remain the same");
        assertEquals(firstRecord.getName(), audits.get(4).getName(), "Audit record name should remain the same");
    }
}