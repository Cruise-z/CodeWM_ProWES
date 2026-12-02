import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture Main.main output
        var outContent = new java.io.ByteArrayOutputStream();
        var oldOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[]{});

        // Restore stdout and check the result
        System.setOut(oldOut);
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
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

        // Create two records
        Main.Result<Main.Record> firstResult = store.create("CODE1", "First Item");
        Main.Result<Main.Record> secondResult = store.create("CODE2", "Second Item");

        // Verify create operation
        assertTrue(firstResult.isOk());
        assertTrue(secondResult.isOk());

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstResult.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("CODE1", readByIdResult.getValue().getCode());
        assertEquals("First Item", readByIdResult.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE2");
        assertTrue(readByCodeResult.isOk());
        assertEquals("CODE2", readByCodeResult.getValue().getCode());
        assertEquals("Second Item", readByCodeResult.getValue().getName());

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(firstResult.getValue().getId(), "Updated First Item");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Item", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondResult.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Verify deletion by reading
        Main.Result<Main.Record> deletedReadResult = store.readById(secondResult.getValue().getId());
        assertFalse(deletedReadResult.isOk());
        assertEquals("not_found", deletedReadResult.getError());

        // List operation
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Item", listResult.getItems().get(0).getName());

        // Audit operation
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify create audit events
        Main.AuditEvent create1Event = auditEvents.get(0);
        assertEquals(1L, create1Event.getSeq());
        assertEquals(Main.EventType.CREATE, create1Event.getType());
        assertEquals(firstResult.getValue().getId(), create1Event.getRecordId());
        assertEquals("CODE1", create1Event.getCode());
        assertEquals("First Item", create1Event.getName());

        Main.AuditEvent create2Event = auditEvents.get(1);
        assertEquals(2L, create2Event.getSeq());
        assertEquals(Main.EventType.CREATE, create2Event.getType());
        assertEquals(secondResult.getValue().getId(), create2Event.getRecordId());
        assertEquals("CODE2", create2Event.getCode());
        assertEquals("Second Item", create2Event.getName());

        // Verify update audit event
        Main.AuditEvent updateEvent = auditEvents.get(2);
        assertEquals(3L, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(firstResult.getValue().getId(), updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("Updated First Item", updateEvent.getName());
    }
}