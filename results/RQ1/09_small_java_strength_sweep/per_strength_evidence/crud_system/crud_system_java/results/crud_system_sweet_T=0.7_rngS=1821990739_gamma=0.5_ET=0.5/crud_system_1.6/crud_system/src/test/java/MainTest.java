import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final StringBuilder outContent = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.ByteArrayOutputStream() {
            public void write(byte[] b, int off, int len) {
                outContent.append(new String(b, off, len));
            }
        }));

        Main.main(new String[0]);

        // Reset System.out
        System.setOut(System.out);

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());
        assertNotNull(firstCreateResult.getValue());

        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Record");
        assertTrue(firstCreateResult.isOk());
        Main.Record firstRecord = firstCreateResult.getValue();

        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");
        assertTrue(secondCreateResult.isOk());
        Main.Record secondRecord = secondCreateResult.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read by ID and Code
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(updatedFirstRecord, readByIdResult.getValue());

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