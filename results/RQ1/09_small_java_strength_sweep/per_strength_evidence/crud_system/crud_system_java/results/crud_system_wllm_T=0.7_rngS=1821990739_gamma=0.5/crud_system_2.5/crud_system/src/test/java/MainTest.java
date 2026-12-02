import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Capture the standard output
        StringBuilder output = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) {
                output.append((char) b);
            }
        }));

        // Call the main method
        Main.main(new String[0]);

        // Restore standard output
        System.setOut(System.out);

        // Verify the output
        assertEquals("p10_crud_system_java OK\n", output.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());
        assertNotNull(firstResult.getValue());

        // Attempt to create a duplicate record
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertNull(secondResult.getValue());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "Name1");
        assertTrue(firstCreateResult.isOk());
        Main.Record firstRecord = firstCreateResult.getValue();

        // Create second record
        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Name2");
        assertTrue(secondCreateResult.isOk());
        Main.Record secondRecord = secondCreateResult.getValue();

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(firstRecord, readByIdResult.getValue());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("code1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(firstRecord, readByCodeResult.getValue());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();
        assertEquals("UpdatedName1", updatedFirstRecord.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals(updatedFirstRecord, items.get(0));

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        // Verify CREATE events
        Main.AuditEvent createEvent1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(firstRecord.getId(), createEvent1.getRecordId());
        assertEquals("CODE1", createEvent1.getCode());
        assertEquals("Name1", createEvent1.getName());

        Main.AuditEvent createEvent2 = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, createEvent2.getType());
        assertEquals(secondRecord.getId(), createEvent2.getRecordId());
        assertEquals("CODE2", createEvent2.getCode());
        assertEquals("Name2", createEvent2.getName());

        // Verify UPDATE event
        Main.AuditEvent updateEvent = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(updatedFirstRecord.getId(), updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("UpdatedName1", updateEvent.getName());

        // Verify DELETE event
        Main.AuditEvent deleteEvent = auditEvents.get(3);
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(secondRecord.getId(), deleteEvent.getRecordId());
        assertEquals("CODE2", deleteEvent.getCode());
        assertEquals("Name2", deleteEvent.getName());
    }
}