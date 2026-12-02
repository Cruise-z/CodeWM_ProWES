import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect System.out to capture output
        StringBuilder output = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) {
                output.append((char) b);
            }
        }));

        // Call main method
        Main.main(new String[0]);

        // Verify output
        assertEquals("p10_crud_system_java OK\n", output.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        // Attempt to create second record with code "abc" (case-insensitive duplicate)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Alpha");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("PQR", "Beta");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "NewAlpha");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("NewAlpha", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read the updated first record by id
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readRecordById = readByIdResult.getValue();
        assertEquals("NewAlpha", readRecordById.getName());

        // Read the second record by id (should return not found)
        Main.Result<Main.Record> readByIdNotFoundResult = store.readById(record2.getId());
        assertFalse(readByIdNotFoundResult.isOk());
        assertEquals("not_found", readByIdNotFoundResult.getError());

        // Read the second record by code (should return not found)
        Main.Result<Main.Record> readByCodeNotFoundResult = store.readByCode("PQR");
        assertFalse(readByCodeNotFoundResult.isOk());
        assertEquals("not_found", readByCodeNotFoundResult.getError());

        // List all records with no query (both records should still be visible before pagination)
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(record1.getId(), listResult.getItems().get(0).getId());

        // List all records with query "alpha"
        Main.Page<Main.Record> listQueryResult = store.list("alpha", 0, Integer.MAX_VALUE);
        assertEquals(1, listQueryResult.getTotal());
        assertEquals(record1.getId(), listQueryResult.getItems().get(0).getId());

        // List all records with query "beta" (should return empty list)
        Main.Page<Main.Record> listQueryNotFoundResult = store.list("beta", 0, Integer.MAX_VALUE);
        assertEquals(0, listQueryNotFoundResult.getTotal());
        assertTrue(listQueryNotFoundResult.getItems().isEmpty());

        // Verify audit events
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());
        assertEquals(Main.AuditEvent.EventType.CREATE, audits.get(0).getType());
        assertEquals(record1.getId(), audits.get(0).getRecordId());
        assertEquals("XYZ", audits.get(0).getCode());
        assertEquals("Alpha", audits.get(0).getName());

        assertEquals(Main.AuditEvent.EventType.CREATE, audits.get(1).getType());
        assertEquals(record2.getId(), audits.get(1).getRecordId());
        assertEquals("PQR", audits.get(1).getCode());
        assertEquals("Beta", audits.get(1).getName());

        assertEquals(Main.AuditEvent.EventType.UPDATE, audits.get(2).getType());
        assertEquals(record1.getId(), audits.get(2).getRecordId());
        assertEquals("XYZ", audits.get(2).getCode());
        assertEquals("NewAlpha", audits.get(2).getName());

        // List all audit events
        assertEquals(3, audits.size());
        assertEquals(Main.AuditEvent.EventType.CREATE, audits.get(0).getType());
        assertEquals(Main.AuditEvent.EventType.CREATE, audits.get(1).getType());
        assertEquals(Main.AuditEvent.EventType.UPDATE, audits.get(2).getType());

        // Verify audit event sequences
        assertEquals(1, audits.get(0).getSeq());
        assertEquals(2, audits.get(1).getSeq());
        assertEquals(3, audits.get(2).getSeq());
    }
}