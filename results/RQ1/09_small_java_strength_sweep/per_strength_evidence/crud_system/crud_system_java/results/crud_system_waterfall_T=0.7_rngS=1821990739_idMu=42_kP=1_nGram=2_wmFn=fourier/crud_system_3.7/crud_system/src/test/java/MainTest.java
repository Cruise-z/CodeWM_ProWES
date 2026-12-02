import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Reset the standard output
        System.setOut(originalOut);

        // Assert the printed message
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create a record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());
        assertEquals("ABC", result1.getValue().getCode());

        // Attempt to create a record with code "abc" (case-insensitive duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> resultCreate1 = store.create("XYZ", "First");
        assertTrue(resultCreate1.isOk());
        assertNotNull(resultCreate1.getValue());
        assertEquals("XYZ", resultCreate1.getValue().getCode());

        Main.Result<Main.Record> resultCreate2 = store.create("uvw", "Second");
        assertTrue(resultCreate2.isOk());
        assertNotNull(resultCreate2.getValue());
        assertEquals("uvw", resultCreate2.getValue().getCode());

        // Update the name of the first record
        Main.Result<Main.Record> resultUpdate = store.updateName(resultCreate1.getValue().getId(), "Updated First");
        assertTrue(resultUpdate.isOk());
        assertNotNull(resultUpdate.getValue());
        assertEquals("Updated First", resultUpdate.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> resultDelete = store.delete(resultCreate2.getValue().getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        // Read the first record by ID
        Main.Result<Main.Record> resultReadById = store.readById(resultCreate1.getValue().getId());
        assertTrue(resultReadById.isOk());
        assertNotNull(resultReadById.getValue());
        assertEquals("XYZ", resultReadById.getValue().getCode());
        assertEquals("Updated First", resultReadById.getValue().getName());

        // Read the second record by ID (should not be found)
        Main.Result<Main.Record> resultReadByIdNotFound = store.readById(resultCreate2.getValue().getId());
        assertFalse(resultReadByIdNotFound.isOk());
        assertNull(resultReadByIdNotFound.getValue());
        assertEquals("not_found", resultReadByIdNotFound.getError());

        // Read the first record by Code
        Main.Result<Main.Record> resultReadByCode = store.readByCode("XYZ");
        assertTrue(resultReadByCode.isOk());
        assertNotNull(resultReadByCode.getValue());
        assertEquals("XYZ", resultReadByCode.getValue().getCode());
        assertEquals("Updated First", resultReadByCode.getValue().getName());

        // List all records
        Main.Page<Main.Record> listPage = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage.getTotal());
        assertEquals(1, listPage.getItems().size());
        assertEquals("XYZ", listPage.getItems().get(0).getCode());
        assertEquals("Updated First", listPage.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        // First event: CREATE for "XYZ"
        assertEquals(1L, audits.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, audits.get(0).getType());
        assertEquals(resultCreate1.getValue().getId(), audits.get(0).getRecordId());
        assertEquals("XYZ", audits.get(0).getCode());
        assertEquals("First", audits.get(0).getName());

        // Second event: UPDATE for "XYZ"
        assertEquals(2L, audits.get(1).getSeq());
        assertEquals(Main.EventType.UPDATE, audits.get(1).getType());
        assertEquals(resultUpdate.getValue().getId(), audits.get(1).getRecordId());
        assertEquals("XYZ", audits.get(1).getCode());
        assertEquals("First", audits.get(1).getName());

        // Third event: DELETE for "uvw"
        assertEquals(3L, audits.get(2).getSeq());
        assertEquals(Main.EventType.DELETE, audits.get(2).getType());
        assertEquals(resultDelete.getValue().booleanValue(), true);
        assertEquals("uvw", audits.get(2).getCode());
        assertEquals("Second", audits.get(2).getName());
    }
}