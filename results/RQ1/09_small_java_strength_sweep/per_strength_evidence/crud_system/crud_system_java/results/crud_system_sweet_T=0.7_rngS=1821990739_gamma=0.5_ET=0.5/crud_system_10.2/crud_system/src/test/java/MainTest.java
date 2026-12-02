import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Locale;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture printed output
        StringBuilder output = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) {
                output.append((char) b);
            }
        }));

        // Call the main method
        Main.main(new String[] {});

        // Verify the expected output
        assertEquals("p10_crud_system_java OK\n", output.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());
        assertNotNull(firstResult.getValue());

        // Attempt to create a duplicate record with the same code but different case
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

        // Read by id
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(firstRecord, readByIdResult.getValue());

        // Read by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(firstRecord, readByCodeResult.getValue());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "UpdatedName");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord = updateResult.getValue();
        assertEquals("UpdatedName", updatedRecord.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedRecord, listResult.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent createEventOne = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, createEventOne.getType());
        assertEquals(firstRecord.getId(), createEventOne.getRecordId());
        assertEquals(firstRecord.getCode(), createEventOne.getCode());
        assertEquals(firstRecord.getName(), createEventOne.getName());

        Main.AuditEvent createEventTwo = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, createEventTwo.getType());
        assertEquals(secondRecord.getId(), createEventTwo.getRecordId());
        assertEquals(secondRecord.getCode(), createEventTwo.getCode());
        assertEquals(secondRecord.getName(), createEventTwo.getName());

        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(secondRecord.getId(), deleteEvent.getRecordId());
        assertEquals(secondRecord.getCode(), deleteEvent.getCode());
        assertEquals(secondRecord.getName(), deleteEvent.getName());
    }
}