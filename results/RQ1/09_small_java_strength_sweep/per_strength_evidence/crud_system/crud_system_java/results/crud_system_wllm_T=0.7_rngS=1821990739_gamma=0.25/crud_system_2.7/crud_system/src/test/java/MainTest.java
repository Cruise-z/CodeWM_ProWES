
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Capture standard output
        var outContent = new java.io.ByteArrayOutputStream();
        var originalOut = System.out;

        try {
            System.setOut(new java.io.PrintStream(outContent));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", outContent.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // First create with "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        
        // Then try to create with "abc"
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Item");
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Item");
        assertTrue(createResult1.isOk());
        assertTrue(createResult2.isOk());
        
        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(createResult1.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("CODE1", readByIdResult.getValue().getCode());
        
        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals("CODE1", readByCodeResult.getValue().getCode());
        
        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "Updated Name");
        assertTrue(updateResult.isOk());
        assertEquals("Updated Name", updateResult.getValue().getName());
        
        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());
        
        // List with pagination
        Main.Page<Main.Record> listPage = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage.getTotal());
        assertEquals("CODE1", listPage.getItems().get(0).getCode());
        
        // Audit events
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        
        // Verify audit event types and sequence
        Main.AuditEvent createEvent = auditEvents.get(0);
        Main.AuditEvent updateEvent = auditEvents.get(1);
        Main.AuditEvent deleteEvent = auditEvents.get(2);
        
        assertEquals(Main.EventType.CREATE, createEvent.getType());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        
        assertEquals(1, createEvent.getSeq());
        assertEquals(2, updateEvent.getSeq());
        assertEquals(3, deleteEvent.getSeq());
        
        // Verify capture of record id, code, name at event time
        assertEquals(createResult1.getValue().getId(), createEvent.getRecordId());
        assertEquals("CODE1", createEvent.getCode());
        assertEquals("First Item", createEvent.getName());
        
        assertEquals(createResult1.getValue().getId(), updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("Updated Name", updateEvent.getName());
        
        assertEquals(createResult2.getValue().getId(), deleteEvent.getRecordId());
        assertEquals("CODE2", deleteEvent.getCode());
        assertEquals("Second Item", deleteEvent.getName());
    }
}