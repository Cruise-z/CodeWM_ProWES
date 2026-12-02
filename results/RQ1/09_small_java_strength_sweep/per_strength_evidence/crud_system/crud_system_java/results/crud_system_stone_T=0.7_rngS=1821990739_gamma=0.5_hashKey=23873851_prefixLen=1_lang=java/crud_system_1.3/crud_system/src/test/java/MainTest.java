import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final PrintStream standardOut = System.out;
        final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));

        // Execute the main method
        Main.main(new String[]{});

        // Assert the output is correct
        assertEquals("p10_crud_system_java OK\n", outputStreamCaptor.toString());

        // Reset System.out to its original state
        System.setOut(standardOut);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create a second record with code "abc" (case-insensitive duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate1.isOk());
        assertTrue(resultCreate2.isOk());

        // Update the name of the first record
        Main.Result<Main.Record> resultUpdate = store.updateName(resultCreate1.getValue().getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk());
        assertEquals("UpdatedName1", resultUpdate.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> resultDelete = store.delete(resultCreate2.getValue().getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        // Read the updated record by ID
        Main.Result<Main.Record> resultReadById = store.readById(resultCreate1.getValue().getId());
        assertTrue(resultReadById.isOk());
        assertEquals("UpdatedName1", resultReadById.getValue().getName());

        // Read the deleted record by ID
        Main.Result<Main.Record> resultReadByIdDeleted = store.readById(resultCreate2.getValue().getId());
        assertFalse(resultReadByIdDeleted.isOk());
        assertEquals("not_found", resultReadByIdDeleted.getError());

        // List all records
        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal());
        assertEquals(1, page.getItems().size());
        assertEquals("UpdatedName1", page.getItems().get(0).getName());

        // List with query
        Main.Page<Main.Record> pageWithQuery = store.list("updated", 0, 10);
        assertEquals(1, pageWithQuery.getTotal());
        assertEquals(1, pageWithQuery.getItems().size());
        assertEquals("UpdatedName1", pageWithQuery.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify CREATE event
        Main.AuditEvent createEvent = auditEvents.get(0);
        assertEquals(1, createEvent.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent.getType());
        assertEquals(resultCreate1.getValue().getId(), createEvent.getRecordId());
        assertEquals("CODE1", createEvent.getCode());
        assertEquals("Name1", createEvent.getName());

        // Verify UPDATE event
        Main.AuditEvent updateEvent = auditEvents.get(1);
        assertEquals(2, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(resultUpdate.getValue().getId(), updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("UpdatedName1", updateEvent.getName());

        // Verify DELETE event
        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(3, deleteEvent.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(resultDelete.getValue().booleanValue(), true);
        assertEquals(resultCreate2.getValue().getId(), deleteEvent.getRecordId());
        assertEquals("CODE2", deleteEvent.getCode());
        assertEquals("Name2", deleteEvent.getName());
    }
}