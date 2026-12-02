import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Capture the standard output
        StringBuilder output = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            public void write(int b) {
                output.append((char) b);
            }
        }));

        // Call the main method
        Main.main(new String[]{});

        // Reset the standard output
        System.setOut(System.out);

        // Verify the output
        assertEquals("p10_crud_system_java OK\n", output.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create the first record
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());

        // Attempt to create a duplicate record with different case
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Name");
        assertTrue(firstCreateResult.isOk());
        Main.Record firstRecord = firstCreateResult.getValue();

        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Name");
        assertTrue(secondCreateResult.isOk());
        Main.Record secondRecord = secondCreateResult.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Name");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(updatedFirstRecord, readByIdResult.getValue());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(updatedFirstRecord, readByCodeResult.getValue());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(updatedFirstRecord, listResult.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent createEvent = auditEvents.get(0);
        assertEquals(1, createEvent.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent.getType());
        assertEquals(firstRecord.getId(), createEvent.getRecordId());
        assertEquals(firstRecord.getCode(), createEvent.getCode());
        assertEquals(firstRecord.getName(), createEvent.getName());

        Main.AuditEvent updateEvent = auditEvents.get(1);
        assertEquals(2, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(updatedFirstRecord.getId(), updateEvent.getRecordId());
        assertEquals(updatedFirstRecord.getCode(), updateEvent.getCode());
        assertEquals(updatedFirstRecord.getName(), updateEvent.getName());

        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(3, deleteEvent.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(secondRecord.getId(), deleteEvent.getRecordId());
        assertEquals(secondRecord.getCode(), deleteEvent.getCode());
        assertEquals(secondRecord.getName(), deleteEvent.getName());
    }
}