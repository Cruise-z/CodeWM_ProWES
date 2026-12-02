
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture output
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));
        
        Main.main(new String[]{});
        
        // Restore stdout
        System.setOut(System.out);
        
        // Verify output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create Records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        assertTrue(createResult1.isOk());
        assertTrue(createResult2.isOk());
        
        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(createResult1.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("First Record", readByIdResult.getValue().getName());
        
        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("code1");
        assertTrue(readByCodeResult.isOk());
        assertEquals("First Record", readByCodeResult.getValue().getName());
        
        // Update Name
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());
        
        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());
        
        // List with pagination
        Main.Page<Main.Record> listPage = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage.getTotal());
        assertEquals("CODE1", listPage.getItems().get(0).getCode());
        
        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        
        // Verify audit event types and sequence
        Main.AuditEvent event1 = auditEvents.get(0);
        Main.AuditEvent event2 = auditEvents.get(1);
        Main.AuditEvent event3 = auditEvents.get(2);
        Main.AuditEvent event4 = auditEvents.get(3);
        
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertEquals(Main.EventType.DELETE, event4.getType());
        
        assertEquals(1L, event1.getSeq());
        assertEquals(2L, event2.getSeq());
        assertEquals(3L, event3.getSeq());
        assertEquals(4L, event4.getSeq());
        
        // Verify captured data for events
        assertEquals("CODE1", event1.getCode());
        assertEquals("CODE2", event2.getCode());
        assertEquals("CODE1", event3.getCode());
        assertEquals("CODE2", event4.getCode());
        
        assertEquals("First Record", event1.getName());
        assertEquals("Second Record", event2.getName());
        assertEquals("Updated First Record", event3.getName());
        assertEquals("Second Record", event4.getName());
    }
}