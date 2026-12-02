import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture output
        java.io.ByteArrayOutputStream outputStream = new java.io.ByteArrayOutputStream();
        java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outputStream));

        // Call the main method
        Main.main(new String[0]);

        // Restore standard out
        System.setOut(originalOut);

        // Verify the output
        assertEquals("p10_crud_system_java OK\n", outputStream.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create the first record
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());

        // Attempt to create a duplicate record (case-insensitive)
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        assertTrue(createResult1.isOk());
        assertTrue(createResult2.isOk());

        // Read by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(createResult1.getValue().getId());
        Main.Result<Main.Record> readByIdResult2 = store.readById(createResult2.getValue().getId());
        assertTrue(readByIdResult1.isOk());
        assertTrue(readByIdResult2.isOk());
        assertEquals("First Record", readByIdResult1.getValue().getName());
        assertEquals("Second Record", readByIdResult2.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("CODE1");
        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("CODE2");
        assertTrue(readByCodeResult1.isOk());
        assertTrue(readByCodeResult2.isOk());
        assertEquals("First Record", readByCodeResult1.getValue().getName());
        assertEquals("Second Record", readByCodeResult2.getValue().getName());

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read by ID after deletion should fail
        Main.Result<Main.Record> readByIdAfterDeleteResult = store.readById(createResult2.getValue().getId());
        assertFalse(readByIdAfterDeleteResult.isOk());
        assertEquals("not_found", readByIdAfterDeleteResult.getError());

        // List with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify CREATE event
        Main.AuditEvent createEvent1 = auditEvents.get(0);
        assertEquals(1L, createEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(createResult1.getValue().getId(), createEvent1.getRecordId());
        assertEquals("CODE1", createEvent1.getCode());
        assertEquals("First Record", createEvent1.getName());

        // Verify UPDATE event
        Main.AuditEvent updateEvent = auditEvents.get(1);
        assertEquals(2L, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(createResult1.getValue().getId(), updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("Updated First Record", updateEvent.getName());

        // Verify DELETE event
        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(3L, deleteEvent.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(createResult2.getValue().getId(), deleteEvent.getRecordId());
        assertEquals("CODE2", deleteEvent.getCode());
        assertEquals("Second Record", deleteEvent.getName());
    }
}