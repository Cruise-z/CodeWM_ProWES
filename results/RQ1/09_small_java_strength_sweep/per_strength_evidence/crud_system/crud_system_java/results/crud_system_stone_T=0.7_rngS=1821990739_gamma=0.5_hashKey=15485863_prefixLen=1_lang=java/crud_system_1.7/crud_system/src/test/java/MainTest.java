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

        // Restore System.out to its original value
        System.setOut(originalOut);

        // Assert that the printed message is as expected
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());
        assertEquals("ABC", result1.getValue().getCode());

        // Attempt to create a second record with code "abc" (duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("XYZ", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());
        assertEquals("XYZ", result1.getValue().getCode());

        Main.Result<Main.Record> result2 = store.create("UVW", "Second");
        assertTrue(result2.isOk());
        assertNotNull(result2.getValue());
        assertEquals("UVW", result2.getValue().getCode());

        // Read records by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(result1.getValue().getId());
        assertTrue(readByIdResult1.isOk());
        assertNotNull(readByIdResult1.getValue());
        assertEquals("First", readByIdResult1.getValue().getName());

        Main.Result<Main.Record> readByIdResult2 = store.readById(result2.getValue().getId());
        assertTrue(readByIdResult2.isOk());
        assertNotNull(readByIdResult2.getValue());
        assertEquals("Second", readByIdResult2.getValue().getName());

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(result1.getValue().getId(), "Updated First");
        assertTrue(updateResult.isOk());
        assertNotNull(updateResult.getValue());
        assertEquals("Updated First", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(result2.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Attempt to read deleted record by ID
        Main.Result<Main.Record> readByIdAfterDeleteResult = store.readById(result2.getValue().getId());
        assertFalse(readByIdAfterDeleteResult.isOk());
        assertNull(readByIdAfterDeleteResult.getValue());
        assertEquals("not_found", readByIdAfterDeleteResult.getError());

        // List all records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("XYZ", items.get(0).getCode());
        assertEquals("Updated First", items.get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(result1.getValue().getId(), auditEvents.get(0).getRecordId());
        assertEquals("XYZ", auditEvents.get(0).getCode());
        assertEquals("First", auditEvents.get(0).getName());

        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(result2.getValue().getId(), auditEvents.get(1).getRecordId());
        assertEquals("UVW", auditEvents.get(1).getCode());
        assertEquals("Second", auditEvents.get(1).getName());

        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(result1.getValue().getId(), auditEvents.get(2).getRecordId());
        assertEquals("XYZ", auditEvents.get(2).getCode());
        assertEquals("Updated First", auditEvents.get(2).getName());

        assertEquals(4, auditEvents.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(result2.getValue().getId(), auditEvents.get(3).getRecordId());
        assertEquals("UVW", auditEvents.get(3).getCode());
        assertEquals("Second", auditEvents.get(3).getName());
    }
}