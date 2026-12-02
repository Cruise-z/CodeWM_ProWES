import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Reset the standard output
        System.setOut(originalOut);

        // Assert the output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create second record with code "abc" (case-insensitive duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "First");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Second");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedFirst");
        assertTrue(resultUpdate.isOk());
        assertEquals("UpdatedFirst", resultUpdate.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        // Read records by ID
        Main.Result<Main.Record> resultReadById1 = store.readById(record1.getId());
        assertTrue(resultReadById1.isOk());
        assertEquals("UpdatedFirst", resultReadById1.getValue().getName());

        Main.Result<Main.Record> resultReadById2 = store.readById(record2.getId());
        assertFalse(resultReadById2.isOk());
        assertEquals("not_found", resultReadById2.getError());

        // Read records by code
        Main.Result<Main.Record> resultReadByCode1 = store.readByCode("CODE1");
        assertTrue(resultReadByCode1.isOk());
        assertEquals("UpdatedFirst", resultReadByCode1.getValue().getName());

        Main.Result<Main.Record> resultReadByCode2 = store.readByCode("CODE2");
        assertFalse(resultReadByCode2.isOk());
        assertEquals("not_found", resultReadByCode2.getError());

        // List all records with query
        Main.Page<Main.Record> resultPage = store.list("", 0, 10);
        assertEquals(1, resultPage.getTotal());
        assertEquals(1, resultPage.getItems().size());
        assertEquals("CODE1", resultPage.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", resultPage.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("First", auditEvents.get(0).getName());

        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(record2.getId(), auditEvents.get(1).getRecordId());
        assertEquals("CODE2", auditEvents.get(1).getCode());
        assertEquals("Second", auditEvents.get(1).getName());

        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(record1.getId(), auditEvents.get(2).getRecordId());
        assertEquals("CODE1", auditEvents.get(2).getCode());
        assertEquals("First", auditEvents.get(2).getName());

        // Additional audit event for deletion
        List<Main.AuditEvent> auditEventsAfterDelete = store.audit();
        assertEquals(4, auditEventsAfterDelete.size());

        assertEquals(4, auditEventsAfterDelete.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, auditEventsAfterDelete.get(3).getType());
        assertEquals(record2.getId(), auditEventsAfterDelete.get(3).getRecordId());
        assertEquals("CODE2", auditEventsAfterDelete.get(3).getCode());
        assertEquals("Second", auditEventsAfterDelete.get(3).getName());
    }
}