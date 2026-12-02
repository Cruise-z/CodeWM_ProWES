import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;

        try {
            System.setOut(new java.io.PrintStream(outContent));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", outContent.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());
        
        // Attempt to create a duplicate record with different case
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> firstResult = store.create("CODE1", "First Record");
        Main.Result<Main.Record> secondResult = store.create("CODE2", "Second Record");
        assertTrue(firstResult.isOk());
        assertTrue(secondResult.isOk());
        
        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstResult.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("First Record", readByIdResult.getValue().getName());
        
        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals("First Record", readByCodeResult.getValue().getName());
        
        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(firstResult.getValue().getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());
        
        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(secondResult.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());
        
        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());
        
        // Audit events
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        
        Main.AuditEvent firstAudit = auditEvents.get(0);
        assertEquals(1, firstAudit.getSeq());
        assertEquals(Main.EventType.CREATE, firstAudit.getType());
        assertEquals(firstResult.getValue().getId(), firstAudit.getRecordId());
        assertEquals("CODE1", firstAudit.getCode());
        assertEquals("First Record", firstAudit.getName());
        
        Main.AuditEvent secondAudit = auditEvents.get(1);
        assertEquals(2, secondAudit.getSeq());
        assertEquals(Main.EventType.CREATE, secondAudit.getType());
        assertEquals(secondResult.getValue().getId(), secondAudit.getRecordId());
        assertEquals("CODE2", secondAudit.getCode());
        assertEquals("Second Record", secondAudit.getName());
        
        Main.AuditEvent thirdAudit = auditEvents.get(2);
        assertEquals(3, thirdAudit.getSeq());
        assertEquals(Main.EventType.UPDATE, thirdAudit.getType());
        assertEquals(firstResult.getValue().getId(), thirdAudit.getRecordId());
        assertEquals("CODE1", thirdAudit.getCode());
        assertEquals("Updated First Record", thirdAudit.getName());
        
        Main.AuditEvent fourthAudit = auditEvents.get(3);
        assertEquals(4, fourthAudit.getSeq());
        assertEquals(Main.EventType.DELETE, fourthAudit.getType());
        assertEquals(secondResult.getValue().getId(), fourthAudit.getRecordId());
        assertEquals("CODE2", fourthAudit.getCode());
        assertEquals("Second Record", fourthAudit.getName());
    }
}