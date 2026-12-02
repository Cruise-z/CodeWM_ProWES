import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Store store;

    @BeforeEach
    public void setUp() {
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(outContent));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", outContent.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        // Create the first record with code "ABC"
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk(), "Creating the first record should succeed");

        // Try to create a second record with code "abc" (should fail due to duplicate)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk(), "Creating the second record with a case-insensitive duplicate code should fail");
        assertEquals("duplicate", createResult2.getError(), "Error message for duplicate creation should be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Test1");
        assertTrue(createResult1.isOk(), "Creating the first record should succeed");

        Main.Result<Main.Record> createResult2 = store.create("LMN", "Test2");
        assertTrue(createResult2.isOk(), "Creating the second record should succeed");

        // Update the name of the first record
        long id1 = createResult1.getValue().getId();
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated Test1");
        assertTrue(updateResult.isOk(), "Updating the record name should succeed");

        // Delete the second record
        long id2 = createResult2.getValue().getId();
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk(), "Deleting the record should succeed");

        // Read by ID should return the updated record
        Main.Result<Main.Record> readResult1 = store.readById(id1);
        assertTrue(readResult1.isOk(), "Reading the updated record by ID should succeed");
        assertEquals("Updated Test1", readResult1.getValue().getName());

        // Reading the deleted record by ID should fail
        Main.Result<Main.Record> readResult2 = store.readById(id2);
        assertFalse(readResult2.isOk(), "Reading the deleted record by ID should fail");
        assertEquals("not_found", readResult2.getError());

        // Reading the record by code should succeed
        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ");
        assertTrue(readByCodeResult.isOk(), "Reading the record by code should succeed");

        // List all records with no filter
        Main.Page<Main.Record> listResult = store.list("", 0, 5);
        assertEquals(1, listResult.getTotal(), "Total number of records should be 1 after deletion and update");
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size(), "Number of records items in the list should be 1 after deletion and update");
        assertEquals("XYZ", items.get(0).getCode());
        assertEquals("Updated Test1", items.get(0).getName());

        // Audit log should have 3 entries in correct order
        List<Main.AuditEvent> auditLog = store.audit();
        assertEquals(3, auditLog.size());

        Main.AuditEvent event1 = auditLog.get(0);
        assertEquals(1, event1.getSeq(), "First audit event should have seq 1");
        assertEquals(Main.EventType.CREATE, event1.getType(), "First audit event should be CREATE type");
        assertEquals("XYZ", event1.getCode(), "First audit event should have code 'XYZ'");
        assertEquals("Test1", event1.getName(), "First audit event should have original name 'Test1'");

        Main.AuditEvent event2 = auditLog.get(1);
        assertEquals(2, event2.getSeq(), "Second audit event should have seq 2");
        assertEquals(Main.EventType.UPDATE, event2.getType(), "Second audit event should be UPDATE type");
        assertEquals("XYZ", event2.getCode(), "Second audit event should have code 'XYZ'");
        assertEquals("Updated Test1", event2.getName(), "Second audit event should have updated name 'Updated Test1'");

        Main.AuditEvent event3 = auditLog.get(2);
        assertEquals(3, event3.getSeq(), "Third audit event should have seq 3");
        assertEquals(Main.EventType.DELETE, event3.getType(), "Third audit event should be DELETE type");
        assertEquals("LMN", event3.getCode(), "Third audit event should have code 'LMN'");
        assertEquals("Test2", event3.getName(), "Third audit event should have original name 'Test2'");
    }
}