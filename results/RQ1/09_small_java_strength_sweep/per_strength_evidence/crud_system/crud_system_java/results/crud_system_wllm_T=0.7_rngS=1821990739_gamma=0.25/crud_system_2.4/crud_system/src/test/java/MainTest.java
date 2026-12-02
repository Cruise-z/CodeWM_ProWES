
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
        assertNotNull(result1.getValue());
        
        // Then try to create with "abc" (same code normalized)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Item");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Item");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());
        Main.Record record2 = createResult2.getValue();

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertNotNull(readByIdResult.getValue());
        assertEquals(record1.getId(), readByIdResult.getValue().getId());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertNotNull(readByCodeResult.getValue());
        assertEquals(record1.getId(), readByCodeResult.getValue().getId());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Item");
        assertTrue(updateResult.isOk());
        assertNotNull(updateResult.getValue());
        assertEquals("Updated First Item", updateResult.getValue().getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertNotNull(deleteResult.getValue());
        assertTrue(deleteResult.getValue());

        // Verify list function with pagination and filtering
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(record1.getId(), listResult.getItems().get(0).getId());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Item", listResult.getItems().get(0).getName());

        // Verify audit function
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent audit1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, audit1.getType());
        assertEquals(record1.getId(), audit1.getRecordId());
        assertEquals("CODE1", audit1.getCode());
        assertEquals("First Item", audit1.getName());

        Main.AuditEvent audit2 = auditEvents.get(1);
        assertEquals(Main.EventType.UPDATE, audit2.getType());
        assertEquals(record1.getId(), audit2.getRecordId());
        assertEquals("CODE1", audit2.getCode());
        assertEquals("Updated First Item", audit2.getName());

        Main.AuditEvent audit3 = auditEvents.get(2);
        assertEquals(Main.EventType.DELETE, audit3.getType());
        assertEquals(record2.getId(), audit3.getRecordId());
        assertEquals("CODE2", audit3.getCode());
        assertEquals("Second Item", audit3.getName());
    }
}