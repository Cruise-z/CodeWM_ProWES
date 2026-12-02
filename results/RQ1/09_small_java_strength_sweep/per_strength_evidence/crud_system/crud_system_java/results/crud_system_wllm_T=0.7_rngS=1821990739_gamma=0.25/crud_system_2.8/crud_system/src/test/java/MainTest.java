
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture output
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));
        
        Main.main(new String[]{});
        
        // Reset stdout back to normal
        System.setOut(System.out);
        
        // Verify output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        
        // Attempt to create a duplicate record with different case
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Item");
        assertTrue(createResult1.isOk());
        Main.Record firstRecord = createResult1.getValue();
        
        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Item");
        assertTrue(createResult2.isOk());
        Main.Record secondRecord = createResult2.getValue();
        
        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(firstRecord, readByIdResult.getValue());
        
        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(firstRecord, readByCodeResult.getValue());
        
        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Item");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();
        assertEquals("Updated First Item", updatedFirstRecord.getName());
        
        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        
        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        
        Main.AuditEvent createEvent1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(firstRecord.getId(), createEvent1.getRecordId());
        assertEquals(firstRecord.getCode(), createEvent1.getCode());
        assertEquals(firstRecord.getName(), createEvent1.getName());
        
        Main.AuditEvent createEvent2 = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, createEvent2.getType());
        assertEquals(secondRecord.getId(), createEvent2.getRecordId());
        assertEquals(secondRecord.getCode(), createEvent2.getCode());
        assertEquals(secondRecord.getName(), createEvent2.getName());
        
        Main.AuditEvent updateEvent = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(updatedFirstRecord.getId(), updateEvent.getRecordId());
        assertEquals(updatedFirstRecord.getCode(), updateEvent.getCode());
        assertEquals(updatedFirstRecord.getName(), updateEvent.getName());
        
        // List with filter and pagination
        Main.Page<Main.Record> listResult = store.list("updated", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedFirstRecord, listResult.getItems().get(0));
    }
}