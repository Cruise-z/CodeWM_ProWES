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

        // Call Main.main
        Main.main(new String[]{});

        // Reset System.out to its original state
        System.setOut(originalOut);

        // Assert the output is exactly "p10_crud_system_java OK\n"
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create second record with code "abc" (should be duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedFirst");
        assertTrue(updateResult.isOk());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Read updated first record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("UpdatedFirst", readByIdResult.getValue().getName());

        // Read deleted second record by ID (should not found)
        Main.Result<Main.Record> readByIdNotFoundResult = store.readById(record2.getId());
        assertFalse(readByIdNotFoundResult.isOk());
        assertEquals("not_found", readByIdNotFoundResult.getError());

        // Read updated first record by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals("UpdatedFirst", readByCodeResult.getValue().getName());

        // Read deleted second record by code (should not found)
        Main.Result<Main.Record> readByCodeNotFoundResult = store.readByCode("CODE2");
        assertFalse(readByCodeNotFoundResult.isOk());
        assertEquals("not_found", readByCodeNotFoundResult.getError());

        // List all records with empty query
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("CODE1", items.get(0).getCode());
        assertEquals("UpdatedFirst", items.get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // First event should be CREATE for record1
        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("First", event1.getName()); // Original name at creation time

        // Second event should be UPDATE for record1
        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(record1.getId(), event2.getRecordId());
        assertEquals("CODE1", event2.getCode());
        assertEquals("UpdatedFirst", event2.getName()); // Updated name

        // Third event should be DELETE for record2
        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals("CODE2", event3.getCode());
        assertEquals("Second", event3.getName()); // Name at deletion time
    }
}