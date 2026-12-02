import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[]{});
        
        // Reset System.out
        System.setOut(System.out);

        assertEquals("p10_crud_system_java OK\n", outContent.toString(), "Main should print the correct message");
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk(), "First record creation should succeed");
        assertNotNull(createResult1.getValue(), "First record creation should return a valid record");
        assertNull(createResult1.getError(), "First record creation should have no error");

        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk(), "Second record creation with duplicate code should fail");
        assertNull(createResult2.getValue(), "Second record creation with duplicate code should return null value");
        assertEquals("duplicate", createResult2.getError(), "Second record creation with duplicate code should have error 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk(), "First record creation should succeed");
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("XYZ", "Second");
        assertTrue(createResult2.isOk(), "Second record creation should succeed");
        Main.Record record2 = createResult2.getValue();

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First");
        assertTrue(updateResult.isOk(), "Record name update should succeed");
        assertEquals("Updated First", updateResult.getValue().getName(), "Record name should be updated correctly");

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk(), "Record deletion should succeed");
        assertEquals(Boolean.TRUE, deleteResult.getValue(), "Delete result value should be Boolean.TRUE");

        // Read by ID should return not_found for deleted record
        Main.Result<Main.Record> readByIdResult = store.readById(record2.getId());
        assertFalse(readByIdResult.isOk(), "Read by ID for deleted record should fail");
        assertEquals("not_found", readByIdResult.getError(), "Read by ID for deleted record should have error 'not_found'");

        // Read by Code should return not_found for deleted record
        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ");
        assertFalse(readByCodeResult.isOk(), "Read by Code for deleted record should fail");
        assertEquals("not_found", readByCodeResult.getError(), "Read by Code for deleted record should have error 'not_found'");

        // List all records with empty query
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal(), "Total number of records should be 1 after deletion");
        assertEquals(1, listResult.getItems().size(), "List should contain 1 record after deletion");
        assertEquals("ABC", listResult.getItems().get(0).getCode(), "Remaining record should have code 'ABC'");

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size(), "There should be 3 audit events");

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1L, event1.getSeq(), "First audit event seq should be 1");
        assertEquals(Main.EventType.CREATE, event1.getType(), "First audit event type should be CREATE");
        assertEquals(record1.getId(), event1.getRecordId(), "First audit event record ID should match");
        assertEquals("ABC", event1.getCode(), "First audit event code should be 'ABC'");
        assertEquals("First", event1.getName(), "First audit event name should be 'First'");

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2L, event2.getSeq(), "Second audit event seq should be 2");
        assertEquals(Main.EventType.CREATE, event2.getType(), "Second audit event type should be CREATE");
        assertEquals(record2.getId(), event2.getRecordId(), "Second audit event record ID should match");
        assertEquals("XYZ", event2.getCode(), "Second audit event code should be 'XYZ'");
        assertEquals("Second", event2.getName(), "Second audit event name should be 'Second'");

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq(), "Third audit event seq should be 3");
        assertEquals(Main.EventType.UPDATE, event3.getType(), "Third audit event type should be UPDATE");
        assertEquals(record1.getId(), event3.getRecordId(), "Third audit event record ID should match");
        assertEquals("ABC", event3.getCode(), "Third audit event code should be 'ABC'");
        assertEquals("Updated First", event3.getName(), "Third audit event name should be 'Updated First'");

        Main.AuditEvent event4 = store.audit().get(3);
        assertEquals(4L, event4.getSeq(), "Fourth audit event seq should be 4");
        assertEquals(Main.EventType.DELETE, event4.getType(), "Fourth audit event type should be DELETE");
        assertEquals(record2.getId(), event4.getRecordId(), "Fourth audit event record ID should match");
        assertEquals("XYZ", event4.getCode(), "Fourth audit event code should be 'XYZ'");
        assertEquals("Second", event4.getName(), "Fourth audit event name should be 'Second'");
    }
}