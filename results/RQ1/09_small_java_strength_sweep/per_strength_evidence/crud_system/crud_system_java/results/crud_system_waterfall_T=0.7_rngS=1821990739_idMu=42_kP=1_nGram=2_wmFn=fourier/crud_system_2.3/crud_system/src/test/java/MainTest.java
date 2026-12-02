import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Reset the standard output
        System.setOut(System.out);

        // Assert the output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create the first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create a second record with code "abc" (case-insensitive duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> resultCreate1 = store.create("XYZ", "First");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("uvw", "Second");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedFirst");
        assertTrue(resultUpdate.isOk());
        assertEquals("UpdatedFirst", resultUpdate.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        // Read the first record by ID
        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        assertEquals("UpdatedFirst", resultReadById.getValue().getName());

        // Read the second record by ID (should not found)
        Main.Result<Main.Record> resultReadByIdNotFound = store.readById(record2.getId());
        assertFalse(resultReadByIdNotFound.isOk());
        assertEquals("not_found", resultReadByIdNotFound.getError());

        // Read the first record by code
        Main.Result<Main.Record> resultReadByCode = store.readByCode("XYZ");
        assertTrue(resultReadByCode.isOk());
        assertEquals("UpdatedFirst", resultReadByCode.getValue().getName());

        // List all records
        Main.Page<Main.Record> resultPage = store.list("", 0, 10);
        assertEquals(1, resultPage.getTotal());
        assertEquals(1, resultPage.getItems().size());
        assertEquals("XYZ", resultPage.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", resultPage.getItems().get(0).getName());

        // List records with query
        Main.Page<Main.Record> resultPageWithQuery = store.list("first", 0, 10);
        assertEquals(1, resultPageWithQuery.getTotal());
        assertEquals(1, resultPageWithQuery.getItems().size());
        assertEquals("XYZ", resultPageWithQuery.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", resultPageWithQuery.getItems().get(0).getName());

        // Get audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // First event should be CREATE
        assertEquals(1L, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals("XYZ", auditEvents.get(0).getCode());
        assertEquals("First", auditEvents.get(0).getName());

        // Second event should be CREATE
        assertEquals(2L, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(record2.getId(), auditEvents.get(1).getRecordId());
        assertEquals("uvw", auditEvents.get(1).getCode());
        assertEquals("Second", auditEvents.get(1).getName());

        // Third event should be UPDATE
        assertEquals(3L, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(record1.getId(), auditEvents.get(2).getRecordId());
        assertEquals("XYZ", auditEvents.get(2).getCode());
        assertEquals("First", auditEvents.get(2).getName());

        // Fourth event should be DELETE
        assertEquals(4L, auditEvents.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(record2.getId(), auditEvents.get(3).getRecordId());
        assertEquals("uvw", auditEvents.get(3).getCode());
        assertEquals("Second", auditEvents.get(3).getName());
    }
}