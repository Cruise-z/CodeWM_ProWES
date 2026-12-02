
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final PrintStream standardOut = System.out;
        try {
            ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
            System.setOut(new PrintStream(outputStreamCaptor));

            // Call the main method
            Main.main(new String[]{});

            // Verify the output
            assertEquals("p10_crud_system_java OK\n", outputStreamCaptor.toString());
        } finally {
            // Reset standard output
            System.setOut(standardOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create the first record with code "ABC"
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());
        assertNotNull(firstResult.getValue());

        // Attempt to create a duplicate record with code "abc"
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertNotNull(secondResult.getError());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create the first record
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Record");
        assertTrue(firstCreateResult.isOk());
        Main.Record firstRecord = firstCreateResult.getValue();

        // Create the second record
        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");
        assertTrue(secondCreateResult.isOk());
        Main.Record secondRecord = secondCreateResult.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read by ID after update and delete
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readRecord = readByIdResult.getValue();
        assertEquals(updatedFirstRecord.getName(), readRecord.getName());

        // Read by code after update and delete
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        Main.Record readRecordByCode = readByCodeResult.getValue();
        assertEquals(updatedFirstRecord.getName(), readRecordByCode.getName());

        // List with pagination and filtering
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(updatedFirstRecord, listResult.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent createEvent = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, createEvent.getType());
        assertEquals(firstRecord.getId(), createEvent.getRecordId());
        assertEquals(firstRecord.getCode(), createEvent.getCode());
        assertEquals(firstRecord.getName(), createEvent.getName());

        Main.AuditEvent updateEvent = auditEvents.get(1);
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(updatedFirstRecord.getId(), updateEvent.getRecordId());
        assertEquals(updatedFirstRecord.getCode(), updateEvent.getCode());
        assertEquals(updatedFirstRecord.getName(), updateEvent.getName());

        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(secondRecord.getId(), deleteEvent.getRecordId());
        assertEquals(secondRecord.getCode(), deleteEvent.getCode());
        assertEquals(secondRecord.getName(), deleteEvent.getName());
    }
}