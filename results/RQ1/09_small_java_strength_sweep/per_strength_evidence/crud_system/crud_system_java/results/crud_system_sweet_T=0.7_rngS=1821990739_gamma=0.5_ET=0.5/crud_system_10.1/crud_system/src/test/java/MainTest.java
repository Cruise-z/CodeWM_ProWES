import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture printed output
        var outContent = new java.io.ByteArrayOutputStream();
        var originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[] {});

        // Restore original stdout and check the content
        System.setOut(originalOut);
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create a record with code "ABC"
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        // Try to create another record with code "abc" that should be considered a duplicate
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create a record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Read by ID
        Main.Result<Main.Record> readResultById = store.readById(record1.getId());
        assertTrue(readResultById.isOk());
        assertEquals(record1, readResultById.getValue());

        // Read by Code
        Main.Result<Main.Record> readResultByCode = store.readByCode("CODE1");
        assertTrue(readResultByCode.isOk());
        assertEquals(record1, readResultByCode.getValue());

        // Update the name of the record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "NewName1");
        assertTrue(updateResult.isOk());
        assertEquals("NewName1", updateResult.getValue().getName());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(updateResult.getValue(), listResult.getItems().get(0));

        // Delete the record
        Main.Result<Boolean> deleteResult = store.delete(record1.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Verify deletion by ID
        Main.Result<Main.Record> readResultByIdAfterDelete = store.readById(record1.getId());
        assertFalse(readResultByIdAfterDelete.isOk());
        assertEquals("not_found", readResultByIdAfterDelete.getError());

        // Verify deletion by Code
        Main.Result<Main.Record> readResultByCodeAfterDelete = store.readByCode("CODE1");
        assertFalse(readResultByCodeAfterDelete.isOk());
        assertEquals("not_found", readResultByCodeAfterDelete.getError());

        // Verify list is empty
        Main.Page<Main.Record> listResultAfterDelete = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(0, listResultAfterDelete.getTotal());
        assertTrue(listResultAfterDelete.getItems().isEmpty());

        // Verify audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Check CREATE event
        Main.AuditEvent createEvent = auditEvents.get(0);
        assertEquals(1, createEvent.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent.getType());
        assertEquals(record1.getId(), createEvent.getRecordId());
        assertEquals("CODE1", createEvent.getCode());
        assertEquals("Name1", createEvent.getName());

        // Check UPDATE event
        Main.AuditEvent updateEvent = auditEvents.get(1);
        assertEquals(2, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(record1.getId(), updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("NewName1", updateEvent.getName());

        // Check DELETE event
        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(3, deleteEvent.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(record1.getId(), deleteEvent.getRecordId());
        assertEquals("CODE1", deleteEvent.getCode());
        assertEquals("NewName1", deleteEvent.getName());
    }
}