import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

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

        // Assert the output is exactly as expected
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());
        assertNotNull(firstResult.getValue());

        // Attempt to create a second record with code "abc" (should be rejected as a duplicate)
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertNull(secondResult.getValue());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstResult = store.create("XYZ", "First");
        assertTrue(firstResult.isOk());
        Main.Record firstRecord = firstResult.getValue();
        assertNotNull(firstRecord);

        // Create second record
        Main.Result<Main.Record> secondResult = store.create("uvw", "Second");
        assertTrue(secondResult.isOk());
        Main.Record secondRecord = secondResult.getValue();
        assertNotNull(secondRecord);

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "UpdatedFirst");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();
        assertNotNull(updatedFirstRecord);
        assertEquals("UpdatedFirst", updatedFirstRecord.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read records by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readByIdRecord = readByIdResult.getValue();
        assertNotNull(readByIdRecord);
        assertEquals("UpdatedFirst", readByIdRecord.getName());

        // Read records by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ");
        assertTrue(readByCodeResult.isOk());
        Main.Record readByCodeRecord = readByCodeResult.getValue();
        assertNotNull(readByCodeRecord);
        assertEquals("UpdatedFirst", readByCodeRecord.getName());

        // List all records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("UpdatedFirst", listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Check CREATE event
        Main.AuditEvent createEvent = auditEvents.get(0);
        assertEquals(1, createEvent.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent.getType());
        assertEquals(firstRecord.getId(), createEvent.getRecordId());
        assertEquals("XYZ", createEvent.getCode());
        assertEquals("First", createEvent.getName());

        // Check UPDATE event
        Main.AuditEvent updateEvent = auditEvents.get(1);
        assertEquals(2, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(firstRecord.getId(), updateEvent.getRecordId());
        assertEquals("XYZ", updateEvent.getCode());
        assertEquals("UpdatedFirst", updateEvent.getName());

        // Check DELETE event
        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(3, deleteEvent.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(secondRecord.getId(), deleteEvent.getRecordId());
        assertEquals("uvw", deleteEvent.getCode());
        assertEquals("Second", deleteEvent.getName());
    }
}