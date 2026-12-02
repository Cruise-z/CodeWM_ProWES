import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture printed output
        var outContent = new java.io.ByteArrayOutputStream();
        var originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[] {});

        // Restore original stdout and check the output
        System.setOut(originalOut);
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create a record with code "ABC"
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        // Attempt to create another record with code "abc" (case-insensitive duplicate)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertNull(createResult2.getValue());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Name");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Name");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Name");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("Updated First Name", updatedRecord1.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read updated first record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readRecord1 = readByIdResult.getValue();
        assertEquals(updatedRecord1.getId(), readRecord1.getId());
        assertEquals(updatedRecord1.getCode(), readRecord1.getCode());
        assertEquals(updatedRecord1.getName(), readRecord1.getName());

        // Read by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        Main.Record readRecord2 = readByCodeResult.getValue();
        assertEquals(readRecord1.getId(), readRecord2.getId());
        assertEquals(readRecord1.getCode(), readRecord2.getCode());
        assertEquals(readRecord1.getName(), readRecord2.getName());

        // List records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals(readRecord1.getId(), items.get(0).getId());
        assertEquals(readRecord1.getCode(), items.get(0).getCode());
        assertEquals(readRecord1.getName(), items.get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals(record1.getId(), auditEvents.get(1).getRecordId());
        assertEquals(record2.getId(), auditEvents.get(2).getRecordId());
        assertEquals(record1.getCode(), auditEvents.get(0).getCode());
        assertEquals(record1.getCode(), auditEvents.get(1).getCode());
        assertEquals(record2.getCode(), auditEvents.get(2).getCode());
        assertEquals(record1.getName(), auditEvents.get(0).getName());
        assertEquals(updatedRecord1.getName(), auditEvents.get(1).getName());
        assertEquals(record2.getName(), auditEvents.get(2).getName());
    }
}