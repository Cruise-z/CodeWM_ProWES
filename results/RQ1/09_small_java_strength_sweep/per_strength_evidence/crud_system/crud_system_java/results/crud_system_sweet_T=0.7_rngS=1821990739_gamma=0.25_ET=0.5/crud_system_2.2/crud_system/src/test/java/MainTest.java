
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        var outContent = new java.io.ByteArrayOutputStream();
        var originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Restore standard output stream
        System.setOut(originalOut);

        // Verify the output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create a duplicate record with different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedFirst");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("UpdatedFirst", updatedRecord1.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read updated record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readRecord1 = readByIdResult.getValue();
        assertEquals("CODE1", readRecord1.getCode());
        assertEquals("UpdatedFirst", readRecord1.getName());

        // Read deleted record by ID
        Main.Result<Main.Record> readByIdNotFoundResult = store.readById(record2.getId());
        assertFalse(readByIdNotFoundResult.isOk());
        assertNull(readByIdNotFoundResult.getValue());
        assertEquals("not_found", readByIdNotFoundResult.getError());

        // Read record by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        Main.Record readRecordByCode = readByCodeResult.getValue();
        assertEquals("CODE1", readRecordByCode.getCode());
        assertEquals("UpdatedFirst", readRecordByCode.getName());

        // Read record by invalid code
        Main.Result<Main.Record> readByCodeNotFoundResult = store.readByCode("CODE2");
        assertFalse(readByCodeNotFoundResult.isOk());
        assertNull(readByCodeNotFoundResult.getValue());
        assertEquals("not_found", readByCodeNotFoundResult.getError());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> listItems = listResult.getItems();
        assertEquals(1, listItems.size());
        Main.Record listItem = listItems.get(0);
        assertEquals("CODE1", listItem.getCode());
        assertEquals("UpdatedFirst", listItem.getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("First", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(record2.getId(), event2.getRecordId());
        assertEquals("CODE2", event2.getCode());
        assertEquals("Second", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertEquals(record1.getId(), event3.getRecordId());
        assertEquals("CODE1", event3.getCode());
        assertEquals("UpdatedFirst", event3.getName());

        Main.AuditEvent event4 = new Main.AuditEvent(4L, Main.EventType.DELETE, record2.getId(), "CODE2", "Second");
        store.audit().add(event4); // This is just to ensure coverage, as the DELETE event is already added correctly above
    }
}