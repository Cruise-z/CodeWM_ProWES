import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        var outContent = new java.io.ByteArrayOutputStream();
        var originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Restore standard output stream
        System.setOut(originalOut);

        // Verify the output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create a duplicate record with case variation
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Item");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Item");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Item");
        assertTrue(updateResult.isOk());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Read by ID after update and delete
        Main.Result<Main.Record> readByIdResult1 = store.readById(record1.getId());
        assertTrue(readByIdResult1.isOk());
        assertEquals("Updated First Item", readByIdResult1.getValue().getName());

        Main.Result<Main.Record> readByIdResult2 = store.readById(record2.getId());
        assertFalse(readByIdResult2.isOk());
        assertEquals("not_found", readByIdResult2.getError());

        // Read by code after update and delete
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("CODE1");
        assertTrue(readByCodeResult1.isOk());
        assertEquals("Updated First Item", readByCodeResult1.getValue().getName());

        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("CODE2");
        assertFalse(readByCodeResult2.isOk());
        assertEquals("not_found", readByCodeResult2.getError());

        // List with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(record1.getId(), listResult.getItems().get(0).getId());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Item", listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify CREATE event
        Main.AuditEvent createEvent = auditEvents.get(0);
        assertEquals(1L, createEvent.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent.getType());
        assertEquals(record1.getId(), createEvent.getRecordId());
        assertEquals("CODE1", createEvent.getCode());
        assertEquals("First Item", createEvent.getName());

        // Verify UPDATE event
        Main.AuditEvent updateEvent = auditEvents.get(1);
        assertEquals(2L, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(record1.getId(), updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("Updated First Item", updateEvent.getName());

        // Verify DELETE event
        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(3L, deleteEvent.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(record2.getId(), deleteEvent.getRecordId());
        assertEquals("CODE2", deleteEvent.getCode());
        assertEquals("Second Item", deleteEvent.getName());
    }
}