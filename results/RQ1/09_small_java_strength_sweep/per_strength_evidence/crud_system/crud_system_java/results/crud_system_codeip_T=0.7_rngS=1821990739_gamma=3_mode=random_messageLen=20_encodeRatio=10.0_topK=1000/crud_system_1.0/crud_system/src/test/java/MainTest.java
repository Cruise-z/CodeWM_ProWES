import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call main method
        Main.main(new String[]{});

        // Reset System.out to its original value
        System.setOut(originalOut);

        // Assert captured output is as expected
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());
        assertNotNull(firstCreateResult.getValue());

        // Attempt to create second record with code "abc" (should be rejected as duplicate)
        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Record");
        assertTrue(firstCreateResult.isOk());
        Main.Record firstRecord = firstCreateResult.getValue();

        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");
        assertTrue(secondCreateResult.isOk());
        Main.Record secondRecord = secondCreateResult.getValue();

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(firstRecord, readByIdResult.getValue());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(firstRecord, readByCodeResult.getValue());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord = updateResult.getValue();
        assertEquals("Updated First Record", updatedRecord.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List all records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(updatedRecord, listResult.getItems().get(0));

        // Audit log should contain 3 events: CREATE, UPDATE, DELETE
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("CODE1", auditEvents.get(1).getCode());
        assertEquals("CODE2", auditEvents.get(2).getCode());
        assertEquals("First Record", auditEvents.get(0).getName());
        assertEquals("Updated First Record", auditEvents.get(1).getName());
        assertEquals("Second Record", auditEvents.get(2).getName());
    }
}