import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect System.out to capture output
        final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        final PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(outContent));

            Main.main(new String[]{});

            assertEquals("p10_crud_system_java OK\n", outContent.toString());
        } finally {
            // Reset System.out to its original stream
            System.setOut(originalOut);
        }
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());
        assertNotNull(firstResult.getValue());

        // Attempt to create second record with code "abc" (case-insensitive duplicate)
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record with code "CODE1"
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create second record with code "CODE2"
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "NewName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("NewName1", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read by id to verify changes
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readRecordById = readByIdResult.getValue();
        assertEquals(updatedRecord1, readRecordById);

        // Read by code to verify changes
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        Main.Record readRecordByCode = readByCodeResult.getValue();
        assertEquals(updatedRecord1, readRecordByCode);

        // List all records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(Arrays.asList(updatedRecord1), listResult.getItems());

        // Verify audit trail
        List<Main.AuditEvent> auditTrail = store.audit();
        assertEquals(3, auditTrail.size());
        assertEquals(Main.AuditEvent.EventType.CREATE, auditTrail.get(0).getType());
        assertEquals(Main.AuditEvent.EventType.UPDATE, auditTrail.get(1).getType());
        assertEquals(Main.AuditEvent.EventType.DELETE, auditTrail.get(2).getType());
        assertEquals("NewName1", auditTrail.get(1).getName());
    }
}