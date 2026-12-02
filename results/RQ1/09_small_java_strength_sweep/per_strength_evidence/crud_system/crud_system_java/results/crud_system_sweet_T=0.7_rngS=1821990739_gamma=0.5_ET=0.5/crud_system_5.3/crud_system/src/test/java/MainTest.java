import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture Main.main output
        StringBuilder outContent = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.ByteArrayOutputStream() {
            @Override
            public void write(byte[] b, int off, int len) {
                outContent.append(new String(b, off, len));
            }
        }));

        Main.main(new String[] {});

        // Restore original stdout
        System.setOut(System.out);

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());
        assertNotNull(firstCreateResult.getValue());

        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Name");
        assertTrue(firstCreateResult.isOk());
        Main.Record firstRecord = firstCreateResult.getValue();

        // Create second record
        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Name");
        assertTrue(secondCreateResult.isOk());
        Main.Record secondRecord = secondCreateResult.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Name");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // Read by ID - first record
        Main.Result<Main.Record> readFirstResult = store.readById(firstRecord.getId());
        assertTrue(readFirstResult.isOk());
        assertEquals(updatedFirstRecord.getCode(), readFirstResult.getValue().getCode());
        assertEquals(updatedFirstRecord.getName(), readFirstResult.getValue().getName());

        // Read by ID - deleted record
        Main.Result<Main.Record> readDeletedResult = store.readById(secondRecord.getId());
        assertFalse(readDeletedResult.isOk());
        assertEquals("not_found", readDeletedResult.getError());

        // Read by code - first record
        Main.Result<Main.Record> readByCodeResult = store.readByCode(firstRecord.getCode());
        assertTrue(readByCodeResult.isOk());
        assertEquals(updatedFirstRecord.getCode(), readByCodeResult.getValue().getCode());
        assertEquals(updatedFirstRecord.getName(), readByCodeResult.getValue().getName());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedFirstRecord.getCode(), listResult.getItems().get(0).getCode());
        assertEquals(updatedFirstRecord.getName(), listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify CREATE event for first record
        Main.AuditEvent createEventOne = auditEvents.get(0);
        assertEquals(1, createEventOne.getSeq());
        assertEquals(Main.EventType.CREATE, createEventOne.getType());
        assertEquals(firstRecord.getId(), createEventOne.getRecordId());
        assertEquals(firstRecord.getCode(), createEventOne.getCode());
        assertEquals(firstRecord.getName(), createEventOne.getName());

        // Verify CREATE event for second record
        Main.AuditEvent createEventTwo = auditEvents.get(1);
        assertEquals(2, createEventTwo.getSeq());
        assertEquals(Main.EventType.CREATE, createEventTwo.getType());
        assertEquals(secondRecord.getId(), createEventTwo.getRecordId());
        assertEquals(secondRecord.getCode(), createEventTwo.getCode());
        assertEquals(secondRecord.getName(), createEventTwo.getName());

        // Verify DELETE event for second record
        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(3, deleteEvent.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(secondRecord.getId(), deleteEvent.getRecordId());
        assertEquals(secondRecord.getCode(), deleteEvent.getCode());
        assertEquals(secondRecord.getName(), deleteEvent.getName());
    }
}