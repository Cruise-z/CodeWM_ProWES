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
            assertEquals(expectedOutput, baos.toString(), "Main should output a specific line followed by new line");
        } finally {
            System.setOut(previous);  // Make sure stdout gets restored
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // First creation with code "ABC"
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        // Second creation with code "abc" should fail as a duplicate
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError(), "Creating a case-insensitively identical record should result in a 'duplicate' error.");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ123", "Alpha");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        Main.Result<Main.Record> createResult2 = store.create("_BETA_", "Beta");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());

        long idFirst = createResult1.getValue().getId();
        long idSecond = createResult2.getValue().getId();
        
        // Read by ID
        assertEquals("Alpha", store.readById(idFirst).getValue().getName());
        assertEquals("Beta", store.readById(idSecond).getValue().getName());
        
        // Read by Code
        assertEquals("Alpha", store.readByCode("XYZ123").getValue().getName());
        assertEquals("Beta", store.readByCode("_BETA_").getValue().getName());
        
        // Update name
        store.updateName(idFirst, "AlphaUpdated");

        assertEquals("AlphaUpdated", store.readById(idFirst).getValue().getName());
                
        // Delete the second record
        store.delete(idSecond);
        assertEquals("not_found", store.readById(idSecond).getError());
                
        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();  
        assertEquals(4, auditEvents.size());
                
        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals("XYZ123", auditEvents.get(0).getCode());
        assertEquals("Alpha", auditEvents.get(0).getName());
                
        assertEquals(2, auditEvents.get(1).getSeq()); 
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals("_BETA_", auditEvents.get(1).getCode());
        assertEquals("Beta", auditEvents.get(1).getName());
                
        assertEquals(3, auditEvents.get(2).getSeq()); 
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals("XYZ123", auditEvents.get(2).getCode());
        assertEquals("AlphaUpdated", auditEvents.get(2).getName());
                
        assertEquals(4, auditEvents.get(3).getSeq()); 
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals("_BETA_", auditEvents.get(3).getCode());
        assertEquals("Beta", auditEvents.get(3).getName());
                
        // Pagination and listing
        Main.Page<Main.Record> pageResult = store.list("", 0, 5);
        assertEquals(1, pageResult.getTotal());
                
        List<Main.Record> records = pageResult.getItems();  
        assertEquals(1, records.size());
                
        assertEquals("AlphaUpdated", records.get(0).getName());
    }
}