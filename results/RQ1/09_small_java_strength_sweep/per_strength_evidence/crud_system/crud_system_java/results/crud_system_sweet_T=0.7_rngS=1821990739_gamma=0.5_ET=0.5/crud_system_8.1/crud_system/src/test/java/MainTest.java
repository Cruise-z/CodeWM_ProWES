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

        // Restore original stdout and check the content
        System.setOut(originalOut);
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Creating a record with code "ABC"
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        // Trying to create another record with the same code but in lowercase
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
        assertEquals("Updated First Name", updateResult.getValue().getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read first record by ID
        Main.Result<Main.Record> readResultById = store.readById(record1.getId());
        assertTrue(readResultById.isOk());
        assertEquals("Updated First Name", readResultById.getValue().getName());

        // Read first record by code
        Main.Result<Main.Record> readResultByCode = store.readByCode("CODE1");
        assertTrue(readResultByCode.isOk());
        assertEquals("Updated First Name", readResultByCode.getValue().getName());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(record1.getId(), listResult.getItems().get(0).getId());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify CREATE event for first record
        Main.AuditEvent createAuditEvent1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, createAuditEvent1.getType());
        assertEquals(record1.getId(), createAuditEvent1.getRecordId());
        assertEquals("CODE1", createAuditEvent1.getCode());
        assertEquals("First Name", createAuditEvent1.getName());

        // Verify UPDATE event for first record
        Main.AuditEvent updateAuditEvent = auditEvents.get(1);
        assertEquals(Main.EventType.UPDATE, updateAuditEvent.getType());
        assertEquals(record1.getId(), updateAuditEvent.getRecordId());
        assertEquals("CODE1", updateAuditEvent.getCode());
        assertEquals("Updated First Name", updateAuditEvent.getName());

        // Verify DELETE event for second record
        Main.AuditEvent deleteAuditEvent = auditEvents.get(2);
        assertEquals(Main.EventType.DELETE, deleteAuditEvent.getType());
        assertEquals(record2.getId(), deleteAuditEvent.getRecordId());
        assertEquals("CODE2", deleteAuditEvent.getCode());
        assertEquals("Second Name", deleteAuditEvent.getName());
    }
}