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

        // Verify first audit event (CREATE)
        Main.AuditEvent audit1 = audits.get(0);
        assertEquals(Main.EventType.CREATE, audit1.getType());
        assertEquals(record1.getId(), audit1.getRecordId());
        assertEquals("XYZ", audit1.getCode());
        assertEquals("Alpha", audit1.getName());

        // Verify second audit event (UPDATE)
        Main.AuditEvent audit2 = audits.get(1);
        assertEquals(Main.EventType.UPDATE, audit2.getType());
        assertEquals(updatedRecord1.getId(), audit2.getRecordId());
        assertEquals("XYZ", audit2.getCode());
        assertEquals("NewAlpha", audit2.getName());

        // Verify third audit event (DELETE)
        Main.AuditEvent audit3 = audits.get(2);
        assertEquals(Main.EventType.DELETE, audit3.getType());
        assertEquals(record2.getId(), audit3.getRecordId());
        assertEquals("PQR", audit3.getCode());
        assertEquals("Beta", audit3.getName());
    }
}