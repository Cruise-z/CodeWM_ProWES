import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect System.out to capture output
        StringBuilder output = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) {
                output.append((char) b);
            }
        }));

        // Call main method
        Main.main(new String[0]);

        // Verify output
        assertEquals("p10_crud_system_java OK\n", output.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        // Attempt to create second record with code "abc" (case-insensitive duplicate)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Alpha");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("PQR", "Beta");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "NewAlpha");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("NewAlpha", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read the first record by id to verify update
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("NewAlpha", readByIdResult.getValue().getName());

        // Read the second record by id to verify deletion
        Main.Result<Main.Record> deletedReadByIdResult = store.readById(record2.getId());
        assertFalse(deletedReadByIdResult.isOk());
        assertEquals("not_found", deletedReadByIdResult.getError());

        // Read the second record by code to verify deletion
        Main.Result<Main.Record> deletedReadByCodeResult = store.readByCode("PQR");
        assertFalse(deletedReadByCodeResult.isOk());
        assertEquals("not_found", deletedReadByCodeResult.getError());

        // List all records with pagination
        Main.Page<Main.Record> pageResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, pageResult.getTotal());
        assertEquals(Arrays.asList(record1), pageResult.getItems());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());

        // Verify audit event details for CREATE
        Main.AuditEvent createEvent = auditEvents.get(0);
        assertEquals(1L, createEvent.getSeq());
        assertEquals(record1.getId(), createEvent.getRecordId());
        assertEquals("XYZ", createEvent.getCode());
        assertEquals("Alpha", createEvent.getName());

        // Verify audit event details for UPDATE
        Main.AuditEvent updateEvent = auditEvents.get(1);
        assertEquals(2L, updateEvent.getSeq());
        assertEquals(record1.getId(), updateEvent.getRecordId());
        assertEquals("XYZ", updateEvent.getCode());
        assertEquals("NewAlpha", updateEvent.getName());

        // Verify audit event details for DELETE
        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(3L, deleteEvent.getSeq());
        assertEquals(record2.getId(), deleteEvent.getRecordId());
        assertEquals("PQR", deleteEvent.getCode());
        assertEquals("Beta", deleteEvent.getName());
    }
}