import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream previous = System.out;
        try {
            System.setOut(new PrintStream(baos));

            Main.main(new String[]{});
            
            String expectedOutput = "p10_crud_system_java OK\n";
            assertEquals(expectedOutput, baos.toString());
        } finally {
            System.setOut(previous);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk());
        
        Main.Result<Main.Record> createSecondResult = store.create("abc", "Second");
        assertFalse(createSecondResult.isOk());
        assertEquals("duplicate", createSecondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create two records
        Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk());
        long firstRecordId = createFirstResult.getValue().getId();
        
        Main.Result<Main.Record> createSecondResult = store.create("XYZ", "Second");
        assertTrue(createSecondResult.isOk());
        long secondRecordId = createSecondResult.getValue().getId();
        
        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecordId);
        assertTrue(readByIdResult.isOk());
        assertEquals("ABC", readByIdResult.getValue().getCode());
        
        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ");
        assertTrue(readByCodeResult.isOk());
        assertEquals("XYZ", readByCodeResult.getValue().getCode());
        
        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(firstRecordId, "Updated First");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First", updateResult.getValue().getName());
        
        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(secondRecordId);
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());
        
        // List records
        Main.Page<Main.Record> pageResult = store.list("", 0, 10);
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getItems().size());
        assertEquals("ABC", pageResult.getItems().get(0).getCode());
        assertEquals("Updated First", pageResult.getItems().get(0).getName());
        
        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        
        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(firstRecordId, auditEvents.get(0).getRecordId());
        assertEquals("ABC", auditEvents.get(0).getCode());
        assertEquals("First", auditEvents.get(0).getName());
        
        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(secondRecordId, auditEvents.get(1).getRecordId());
        assertEquals("XYZ", auditEvents.get(1).getCode());
        assertEquals("Second", auditEvents.get(1).getName());
        
        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(firstRecordId, auditEvents.get(2).getRecordId());
        assertEquals("ABC", auditEvents.get(2).getCode());
        assertEquals("Updated First", auditEvents.get(2).getName());
        
        assertEquals(4, auditEvents.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(secondRecordId, auditEvents.get(3).getRecordId());
        assertEquals("XYZ", auditEvents.get(3).getCode());
        assertEquals("Second", auditEvents.get(3).getName());
    }
}