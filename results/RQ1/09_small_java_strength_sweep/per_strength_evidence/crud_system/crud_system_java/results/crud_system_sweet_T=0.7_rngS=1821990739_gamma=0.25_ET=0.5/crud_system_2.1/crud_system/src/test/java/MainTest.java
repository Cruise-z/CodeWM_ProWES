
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

        // Call the main method
        Main.main(new String[]{});

        // Restore System.out to its original state
        System.setOut(originalOut);

        // Verify the output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create the first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create a second record with code "abc" (same code as "ABC" but case-insensitive)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create the first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Item");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create the second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Item");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Read by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(record1.getId());
        assertTrue(readByIdResult1.isOk());
        assertEquals(record1, readByIdResult1.getValue());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("CODE1");
        assertTrue(readByCodeResult1.isOk());
        assertEquals(record1, readByCodeResult1.getValue());

        // Update the name of the first record
        Main.Result<Main.Record> updateResult1 = store.updateName(record1.getId(), "Updated First Item");
        assertTrue(updateResult1.isOk());
        Main.Record updatedRecord1 = updateResult1.getValue();
        assertEquals("Updated First Item", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult2 = store.delete(record2.getId());
        assertTrue(deleteResult2.isOk());
        assertTrue(deleteResult2.getValue());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedRecord1, listResult.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        Main.AuditEvent createEvent1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(record1.getId(), createEvent1.getRecordId());
        assertEquals("CODE1", createEvent1.getCode());
        assertEquals("First Item", createEvent1.getName());

        Main.AuditEvent createEvent2 = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, createEvent2.getType());
        assertEquals(record2.getId(), createEvent2.getRecordId());
        assertEquals("CODE2", createEvent2.getCode());
        assertEquals("Second Item", createEvent2.getName());

        Main.AuditEvent updateEvent1 = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, updateEvent1.getType());
        assertEquals(record1.getId(), updateEvent1.getRecordId());
        assertEquals("CODE1", updateEvent1.getCode());
        assertEquals("Updated First Item", updateEvent1.getName());

        Main.AuditEvent deleteEvent2 = auditEvents.get(3);
        assertEquals(Main.EventType.DELETE, deleteEvent2.getType());
        assertEquals(record2.getId(), deleteEvent2.getRecordId());
        assertEquals("CODE2", deleteEvent2.getCode());
        assertEquals("Second Item", deleteEvent2.getName());
    }
}