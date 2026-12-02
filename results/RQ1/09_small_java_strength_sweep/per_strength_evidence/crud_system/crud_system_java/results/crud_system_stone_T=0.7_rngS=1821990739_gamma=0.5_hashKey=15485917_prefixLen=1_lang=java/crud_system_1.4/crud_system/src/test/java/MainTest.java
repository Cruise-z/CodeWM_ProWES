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

        Main.main(new String[]{});

        // Reset System.out to original
        System.setOut(originalOut);

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());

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

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();
        assertEquals("Updated First Record", updatedFirstRecord.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // Read the updated first record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readByIdRecord = readByIdResult.getValue();
        assertEquals("CODE1", readByIdRecord.getCode());
        assertEquals("Updated First Record", readByIdRecord.getName());

        // Read the deleted second record by ID
        Main.Result<Main.Record> readDeletedByIdResult = store.readById(secondRecord.getId());
        assertFalse(readDeletedByIdResult.isOk());
        assertEquals("not_found", readDeletedByIdResult.getError());

        // Read the deleted second record by code
        Main.Result<Main.Record> readDeletedByCodeResult = store.readByCode("CODE2");
        assertFalse(readDeletedByCodeResult.isOk());
        assertEquals("not_found", readDeletedByCodeResult.getError());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> listedRecords = listResult.getItems();
        assertEquals(1, listedRecords.size());
        assertEquals("CODE1", listedRecords.get(0).getCode());
        assertEquals("Updated First Record", listedRecords.get(0).getName());

        // Check audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent createEvent = auditEvents.get(0);
        assertEquals(1, createEvent.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent.getType());
        assertEquals(firstRecord.getId(), createEvent.getRecordId());
        assertEquals("CODE1", createEvent.getCode());
        assertEquals("First Record", createEvent.getName());

        Main.AuditEvent updateEvent = auditEvents.get(1);
        assertEquals(2, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(firstRecord.getId(), updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("Updated First Record", updateEvent.getName());

        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(3, deleteEvent.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(secondRecord.getId(), deleteEvent.getRecordId());
        assertEquals("CODE2", deleteEvent.getCode());
        assertEquals("Second Record", deleteEvent.getName());
    }
}