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
            assertEquals(expectedOutput, baos.toString(), "Main should print exact message");
        } finally {
            System.setOut(previous);  // Make sure stdout is reset to previous state
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk(), "Creating record with code ABC should be successful");

        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk(), "Creating record with code abc should fail as it's a case-insensitive duplicate");
        assertEquals("duplicate", createResult2.getError(), "The error should be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertNotNull(createResult1.getValue(), "Created record ABC should have a non-null value");
        assertEquals(1L, createResult1.getValue().getId(), "Created record ABC should have ID 1");

        Main.Result<Main.Record> createResult2 = store.create("XYZ", "Second");
        assertNotNull(createResult2.getValue(), "Created record XYZ should have a non-null value");
        assertEquals(2L, createResult2.getValue().getId(), "Created record XYZ should have ID 2");

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(1L);
        assertNotNull(readByIdResult.getValue(), "Read by ID 1 should return a non-null value");
        assertEquals("ABC", readByIdResult.getValue().getCode(), "Read by ID 1 code should be ABC");

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("xyz");
        assertNotNull(readByCodeResult.getValue(), "Read by Code xyz should return a non-null value");
        assertEquals(2L, readByCodeResult.getValue().getId(), "Read by Code xyz should have ID 2");

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(1L, "Updated Name");
        assertNotNull(updateResult.getValue(), "Updating Record ID 1 name should succeed");
        assertEquals("Updated Name", updateResult.getValue().getName(), "Record ID 1 name should be 'Updated Name'");

        // Delete
        Main.Result<Boolean> deleteResult = store.delete(2L);
        assertTrue(deleteResult.isOk() && deleteResult.getValue() == Boolean.TRUE, "Deleting Record ID 2 should be successful");

        // Read by ID after delete
        Main.Result<Main.Record> deletedReadResult = store.readById(2L);
        assertNotNull(deletedReadResult.getError(), "Deleted Record ID 2 read by ID should return error 'not_found'");
        assertEquals("not_found", deletedReadResult.getError(), "Deleted Record ID 2 read by ID error should be 'not_found'");

        // List all records
        Main.Page<Main.Record> page = store.list("", 0, 5);
        assertEquals(1, page.getTotal(), "Listing with empty query and limit 5 should return total 1 record");
        assertEquals(1, page.getItems().size(), "Listing with empty query and limit 5 should return 1 record");
        assertEquals("ABC", page.getItems().get(0).getCode(), "Listing should return code ABC");
        assertEquals("Updated Name", page.getItems().get(0).getName(), "Listing should return name 'Updated Name'");

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size(), "Audit should have 4 events");
        assertEquals(1L, auditEvents.get(0).getSeq(), "Audit sequence for first event should be 1");
        assertEquals(4L, auditEvents.get(3).getSeq(), "Audit sequence for last event should be 4");
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType(), "Audit type for first event should be 'CREATE'");
        assertEquals(1L, auditEvents.get(0).getRecordId(), "Audit record ID for first event should be 1");
        assertEquals("ABC", auditEvents.get(0).getCode(), "Audit code for first event should be 'ABC'");
        assertEquals("First", auditEvents.get(0).getName(), "Audit name for first event should be 'First'");
        assertEquals("Updated Name", auditEvents.get(2).getName(), "Audit name for third event should be 'Updated Name'");
        assertEquals("DELETE", auditEvents.get(3).getType(), "Audit type for last event should be 'DELETE'");
        assertEquals(2L, auditEvents.get(3).getRecordId(), "Audit record ID for last event should be 2");
        assertEquals("XYZ", auditEvents.get(3).getCode(), "Audit code for last event should be 'XYZ'");
        assertEquals("Second", auditEvents.get(3).getName(), "Audit name for last event should be 'Second'");
    }
}