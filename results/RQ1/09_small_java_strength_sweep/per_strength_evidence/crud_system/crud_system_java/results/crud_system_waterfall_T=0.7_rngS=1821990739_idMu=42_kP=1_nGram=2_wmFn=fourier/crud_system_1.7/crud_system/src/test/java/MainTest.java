import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Assert the printed message
        assertEquals("p10_crud_system_java OK\n", outContent.toString());

        // Reset the standard output
        System.setOut(System.out);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // First creation should succeed
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());
        assertEquals("ABC", result1.getValue().getCode());

        // Second creation with same code in different case should fail due to duplicate
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());
        assertEquals("CODE1", createResult1.getValue().getCode());

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());
        assertEquals("CODE2", createResult2.getValue().getCode());

        // Read by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(createResult1.getValue().getId());
        assertTrue(readByIdResult1.isOk());
        assertNotNull(readByIdResult1.getValue());
        assertEquals("CODE1", readByIdResult1.getValue().getCode());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("code1");
        assertTrue(readByCodeResult1.isOk());
        assertNotNull(readByCodeResult1.getValue());
        assertEquals("CODE1", readByCodeResult1.getValue().getCode());

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "UpdatedFirst");
        assertTrue(updateResult.isOk());
        assertNotNull(updateResult.getValue());
        assertEquals("UpdatedFirst", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List all records with query
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // First event should be CREATE for CODE1
        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(createResult1.getValue().getId(), auditEvents.get(0).getRecordId());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("First", auditEvents.get(0).getName());

        // Second event should be CREATE for CODE2
        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(createResult2.getValue().getId(), auditEvents.get(1).getRecordId());
        assertEquals("CODE2", auditEvents.get(1).getCode());
        assertEquals("Second", auditEvents.get(1).getName());

        // Third event should be UPDATE for CODE1
        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(updateResult.getValue().getId(), auditEvents.get(2).getRecordId());
        assertEquals("CODE1", auditEvents.get(2).getCode());
        assertEquals("First", auditEvents.get(2).getName());

        // Fourth event should be DELETE for CODE2
        assertEquals(4, auditEvents.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(deleteResult.getValue().booleanValue(), true);
        assertEquals(createResult2.getValue().getId(), auditEvents.get(3).getRecordId());
        assertEquals("CODE2", auditEvents.get(3).getCode());
        assertEquals("Second", auditEvents.get(3).getName());
    }
}