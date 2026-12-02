
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void test_main_prints_ok() {
        // Capture the output of main
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        // Run the main method
        Main.main(new String[]{});

        // Assert that the output is exactly "p10_crud_system_java OK\n"
        assertEquals("p10_crud_system_java OK\n", outContent.toString());

        // Reset the output stream to original
        System.setOut(originalOut);
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        // Try to create a second record with code "abc" (should be rejected as duplicate)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Example");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        Main.Result<Main.Record> createResult2 = store.create("PQR", "Sample");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());

        long id1 = createResult1.getValue().getId();
        long id2 = createResult2.getValue().getId();

        // Read the first record by ID and verify the name
        Main.Result<Main.Record> readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertEquals("XYZ", readByIdResult.getValue().getCode());
        assertEquals("Example", readByIdResult.getValue().getName());

        // Read the second record by Code and verify the name
        Main.Result<Main.Record> readByCodeResult = store.readByCode("PQR");
        assertTrue(readByCodeResult.isOk());
        assertEquals("PQR", readByCodeResult.getValue().getCode());
        assertEquals("Sample", readByCodeResult.getValue().getName());

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Modified Example");
        assertTrue(updateResult.isOk());
        assertEquals("XYZ", updateResult.getValue().getCode());
        assertEquals("Modified Example", updateResult.getValue().getName());

        // Read the updated first record and verify the name
        readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertEquals("XYZ", readByIdResult.getValue().getCode());
        assertEquals("Modified Example", readByIdResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // Verify the second record is deleted
        readByIdResult = store.readById(id2);
        assertFalse(readByIdResult.isOk());
        assertEquals("not_found", readByIdResult.getError());

        // Perform a list operation and verify the contents
        Main.Page<Main.Record> pageResult = store.list("", 0, 10);
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getItems().size());
        assertEquals("XYZ", pageResult.getItems().get(0).getCode());
        assertEquals("Modified Example", pageResult.getItems().get(0).getName());

        // Perform a paginated list operation and verify the contents
        pageResult = store.list("", 0, 1);
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getItems().size());
        assertEquals("XYZ", pageResult.getItems().get(0).getCode());
        assertEquals("Modified Example", pageResult.getItems().get(0).getName());

        // Perform a paginated list operation and verify the contents
        pageResult = store.list("", 1, 10);
        assertEquals(1, pageResult.getTotal());
        assertEquals(0, pageResult.getItems().size());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals("XYZ", auditEvents.get(0).getCode());
        assertEquals("Example", auditEvents.get(0).getName());
        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals("PQR", auditEvents.get(1).getCode());
        assertEquals("Sample", auditEvents.get(1).getName());
        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals("XYZ", auditEvents.get(2).getCode());
        assertEquals("Modified Example", auditEvents.get(2).getName());
        assertEquals(4, auditEvents.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals("PQR", auditEvents.get(3).getCode());
        assertEquals("Sample", auditEvents.get(3).getName());
    }
}