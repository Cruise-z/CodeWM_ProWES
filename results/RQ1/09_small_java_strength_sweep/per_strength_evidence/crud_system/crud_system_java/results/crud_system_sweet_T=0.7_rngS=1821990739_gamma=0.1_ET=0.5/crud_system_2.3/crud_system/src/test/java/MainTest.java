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

        // Restore standard output stream
        System.setOut(originalOut);

        // Verify output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create a second record with code "abc" (should be rejected)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("Updated First Record", updatedRecord1.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read by ID (should return updated record)
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(updatedRecord1, readByIdResult.getValue());

        // Read by code (should return updated record)
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(updatedRecord1, readByCodeResult.getValue());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedRecord1, listResult.getItems().get(0));

        // Audit log should contain 3 events in order: CREATE, UPDATE, DELETE
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify CREATE event
        Main.AuditEvent createEvent = auditEvents.get(0);
        assertEquals(1L, createEvent.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent.getType());
        assertEquals(record1.getId(), createEvent.getRecordId());
        assertEquals("CODE1", createEvent.getCode());
        assertEquals("First Record", createEvent.getName());

        // Verify UPDATE event
        Main.AuditEvent updateEvent = auditEvents.get(1);
        assertEquals(2L, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(updatedRecord1.getId(), updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("Updated First Record", updateEvent.getName());

        // Verify DELETE event
        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(3L, deleteEvent.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(record2.getId(), deleteEvent.getRecordId());
        assertEquals("CODE2", deleteEvent.getCode());
        assertEquals("Second Record", deleteEvent.getName());
    }
}