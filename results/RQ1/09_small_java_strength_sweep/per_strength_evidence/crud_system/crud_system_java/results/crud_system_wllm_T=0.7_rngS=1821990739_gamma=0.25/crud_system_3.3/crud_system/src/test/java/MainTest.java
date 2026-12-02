
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture Main.main output
        var oldOut = System.out;
        var outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));
        
        // Call the main method
        Main.main(new String[]{});
        
        // Restore stdout
        System.setOut(oldOut);
        
        // Assert the expected output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create the first record
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());
        
        // Attempt to create a record with duplicate normalized code
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> firstResult = store.create("CODE1", "First Item");
        Main.Result<Main.Record> secondResult = store.create("CODE2", "Second Item");
        Main.Record firstRecord = firstResult.getValue();
        Main.Record secondRecord = secondResult.getValue();
        
        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(firstRecord.getCode(), readByIdResult.getValue().getCode());
        
        // Read by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode(firstRecord.getCode());
        assertTrue(readByCodeResult.isOk());
        assertEquals(firstRecord.getId(), readByCodeResult.getValue().getId());
        
        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Item");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Item", updateResult.getValue().getName());
        
        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        assertFalse(store.readById(secondRecord.getId()).isOk());
        
        // List with pagination
        Main.Page<Main.Record> listPage = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(2, listPage.getTotal());
        assertEquals(firstRecord.getCode().toUpperCase(Locale.ROOT).compareTo(secondRecord.getCode().toUpperCase(Locale.ROOT)),
                     listPage.getItems().get(0).getCode().toUpperCase(Locale.ROOT).compareTo(listPage.getItems().get(1).getCode().toUpperCase(Locale.ROOT)));
        
        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        
        // Verify create audit events
        Main.AuditEvent firstCreateAudit = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, firstCreateAudit.getType());
        assertEquals(firstRecord.getId(), firstCreateAudit.getRecordId());
        
        Main.AuditEvent secondCreateAudit = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, secondCreateAudit.getType());
        assertEquals(secondRecord.getId(), secondCreateAudit.getRecordId());
        
        // Verify update audit event
        Main.AuditEvent updateAudit = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, updateAudit.getType());
        assertEquals(firstRecord.getId(), updateAudit.getRecordId());
        
        // Verify delete audit event
        Main.AuditEvent deleteAudit = auditEvents.get(3);
        assertEquals(Main.EventType.DELETE, deleteAudit.getType());
        assertEquals(secondRecord.getId(), deleteAudit.getRecordId());
    }
}