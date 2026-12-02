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

        // Reset System.out to original
        System.setOut(originalOut);

        // Assert output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Try to create duplicate record with different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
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

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Read by ID after update
        Main.Result<Main.Record> readResult1 = store.readById(record1.getId());
        assertTrue(readResult1.isOk());
        assertEquals("Updated First Record", readResult1.getValue().getName());

        // Read by ID after deletion
        Main.Result<Main.Record> readResult2 = store.readById(record2.getId());
        assertFalse(readResult2.isOk());
        assertEquals("not_found", readResult2.getError());

        // Read by Code after update
        Main.Result<Main.Record> readResult3 = store.readByCode("CODE1");
        assertTrue(readResult3.isOk());
        assertEquals("Updated First Record", readResult3.getValue().getName());

        // List records
        Main.Page<Main.Record> pageResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getItems().size());
        assertEquals("CODE1", pageResult.getItems().get(0).getCode());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify CREATE event for first record
        Main.AuditEvent createEvent1 = auditEvents.get(0);
        assertEquals(1, createEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(record1.getId(), createEvent1.getRecordId());
        assertEquals("CODE1", createEvent1.getCode());
        assertEquals("First Record", createEvent1.getName());

        // Verify UPDATE event for first record
        Main.AuditEvent updateEvent1 = auditEvents.get(1);
        assertEquals(2, updateEvent1.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent1.getType());
        assertEquals(updatedRecord1.getId(), updateEvent1.getRecordId());
        assertEquals("CODE1", updateEvent1.getCode());
        assertEquals("Updated First Record", updateEvent1.getName());

        // Verify DELETE event for second record
        Main.AuditEvent deleteEvent2 = auditEvents.get(2);
        assertEquals(3, deleteEvent2.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent2.getType());
        assertEquals(record2.getId(), deleteEvent2.getRecordId());
        assertEquals("CODE2", deleteEvent2.getCode());
        assertEquals("Second Record", deleteEvent2.getName());
    }
}