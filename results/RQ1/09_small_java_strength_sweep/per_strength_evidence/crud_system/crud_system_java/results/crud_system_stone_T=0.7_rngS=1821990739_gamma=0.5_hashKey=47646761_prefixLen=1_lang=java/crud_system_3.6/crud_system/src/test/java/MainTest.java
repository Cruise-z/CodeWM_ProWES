import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream oldOut = System.out;
        try {
            System.setOut(new PrintStream(baos));

            Main.main(new String[]{});
            
            String expectedOutput = "p10_crud_system_java OK\n";
            assertEquals(expectedOutput, baos.toString());
        } finally {
            System.setOut(oldOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNull(createResult1.getError());
        
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertNotNull(createResult2.getError());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        Main.Result<Main.Record> createResult2 = store.create("XYZ", "Second");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());

        long id1 = createResult1.getValue().getId();
        long id2 = createResult2.getValue().getId();
        
        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertEquals("ABC", readByIdResult.getValue().getCode());
        assertEquals("First", readByIdResult.getValue().getName());
        
        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ");
        assertTrue(readByCodeResult.isOk());
        assertEquals("XYZ", readByCodeResult.getValue().getCode());
        assertEquals("Second", readByCodeResult.getValue().getName());
        
        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated Name");
        assertTrue(updateResult.isOk());
        assertEquals("Updated Name", updateResult.getValue().getName());
        
        readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertEquals("Updated Name", readByIdResult.getValue().getName());
        
        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        readByIdResult = store.readById(id2);
        assertFalse(readByIdResult.isOk());
        assertEquals("not_found", readByIdResult.getError());
        
        // List records
        Main.Page<Main.Record> pageResult = store.list("", 0, 10);
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getItems().size());
        assertEquals("ABC", pageResult.getItems().get(0).getCode());
        assertEquals("Updated Name", pageResult.getItems().get(0).getName());
        
        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(4, auditEvents.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
    }
}