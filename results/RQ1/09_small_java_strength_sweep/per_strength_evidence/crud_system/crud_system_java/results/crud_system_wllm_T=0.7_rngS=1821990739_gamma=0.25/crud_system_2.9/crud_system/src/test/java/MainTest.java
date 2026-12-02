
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
        
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        
        // Read by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(createResult1.getValue().getId());
        Main.Result<Main.Record> readByIdResult2 = store.readById(createResult2.getValue().getId());
        
        // Read by Code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("CODE1");
        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("CODE2");
        
        // Update name
        Main.Result<Main.Record> updateResult1 = store.updateName(createResult1.getValue().getId(), "Updated First Record");
        
        // Delete record
        Main.Result<Boolean> deleteResult2 = store.delete(createResult2.getValue().getId());
        
        // List with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        
        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        
        // Verify create results
        assertNotNull(createResult1.getValue());
        assertNotNull(createResult2.getValue());
        
        // Verify read by ID results
        assertTrue(readByIdResult1.isOk());
        assertTrue(readByIdResult2.isOk());
        assertEquals("CODE1", readByIdResult1.getValue().getCode());
        assertEquals("CODE2", readByIdResult2.getValue().getCode());
        
        // Verify read by Code results
        assertTrue(readByCodeResult1.isOk());
        assertTrue(readByCodeResult2.isOk());
        assertEquals("CODE1", readByCodeResult1.getValue().getCode());
        assertEquals("CODE2", readByCodeResult2.getValue().getCode());
        
        // Verify update result
        assertTrue(updateResult1.isOk());
        assertEquals("Updated First Record", updateResult1.getValue().getName());
        
        // Verify delete result
        assertTrue(deleteResult2.isOk());
        
        // Verify list result
        assertEquals(2, listResult.getTotal());
        assertEquals(2, listResult.getItems().size());
        
        // Verify audit events
        assertEquals(3, auditEvents.size());
        
        Main.AuditEvent event1 = auditEvents.get(0);
        Main.AuditEvent event2 = auditEvents.get(1);
        Main.AuditEvent event3 = auditEvents.get(2);
        
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(Main.EventType.DELETE, event3.getType());
        
        assertEquals(createResult1.getValue().getRecordId(), event1.getRecordId());
        assertEquals(createResult2.getValue().getRecordId(), event2.getRecordId());
        assertEquals(createResult2.getValue().getRecordId(), event3.getRecordId());
        
        assertEquals("CODE1", event1.getCode());
        assertEquals("CODE1", event2.getCode());
        assertEquals("CODE2", event3.getCode());
        
        assertEquals("First Record", event1.getName());
        assertEquals("Updated First Record", event2.getName());
        assertEquals("Second Record", event3.getName());
    }
}