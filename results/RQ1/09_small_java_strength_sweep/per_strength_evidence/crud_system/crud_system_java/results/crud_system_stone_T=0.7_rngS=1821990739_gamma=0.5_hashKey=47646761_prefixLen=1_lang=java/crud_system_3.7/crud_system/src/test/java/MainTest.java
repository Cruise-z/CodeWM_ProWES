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
            assertEquals("p10_crud_system_java OK\n", baos.toString(), "Captured stdout should match the expected output");
        } finally {
            System.setOut(oldOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk(), "Creating \"ABC\" should be successful");

        // Try to create duplicate record with different case
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk(), "Creating \"abc\" should fail as it's a case-insensitive duplicate");
        assertEquals("duplicate", createResult2.getError(), "The error should be \"duplicate\"");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        Main.Result<Main.Record> createResult2 = store.create("XYZ", "Second");

        assertEquals("ABC", createResult1.getValue().getCode());
        assertEquals("XYZ", createResult2.getValue().getCode());
        
        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(createResult1.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("ABC", readByIdResult.getValue().getCode());
        assertEquals("First", readByIdResult.getValue().getName());
        
        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ".toUpperCase(Locale.ROOT));
        assertTrue(readByCodeResult.isOk());
        assertEquals("XYZ", readByCodeResult.getValue().getCode());
        assertEquals("Second", readByCodeResult.getValue().getName());
        
        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "UpdatedFirst");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedFirst", updateResult.getValue().getName());
        
        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals("ABC", auditEvents.get(0).getCode());
        assertEquals("First", auditEvents.get(0).getName());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals("XYZ", auditEvents.get(1).getCode());
        assertEquals("Second", auditEvents.get(1).getName());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals("ABC", auditEvents.get(2).getCode());
        assertEquals("UpdatedFirst", auditEvents.get(2).getName());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals("XYZ", auditEvents.get(3).getCode());
        assertEquals("Second", auditEvents.get(3).getName());
        
        // Verify listing
        Main.Page<Main.Record> pageResult = store.list("", 0, 5);
        assertEquals(1, pageResult.getTotal());
        assertEquals("ABC", pageResult.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", pageResult.getItems().get(0).getName());
    }
}