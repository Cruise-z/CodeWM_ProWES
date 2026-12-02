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

        // Call main method
        Main.main(new String[]{});

        // Reset System.out to original
        System.setOut(originalOut);

        // Assert output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create second record with code "abc" (should be rejected as duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk());
        Main.Record updatedRecord1 = resultUpdate.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        // Read by ID to ensure changes are reflected
        Main.Result<Main.Record> resultReadById1 = store.readById(record1.getId());
        assertTrue(resultReadById1.isOk());
        assertEquals("UpdatedName1", resultReadById1.getValue().getName());

        Main.Result<Main.Record> resultReadById2 = store.readById(record2.getId());
        assertFalse(resultReadById2.isOk());
        assertEquals("not_found", resultReadById2.getError());

        // Read by Code to ensure changes are reflected
        Main.Result<Main.Record> resultReadByCode1 = store.readByCode("CODE1");
        assertTrue(resultReadByCode1.isOk());
        assertEquals("UpdatedName1", resultReadByCode1.getValue().getName());

        Main.Result<Main.Record> resultReadByCode2 = store.readByCode("CODE2");
        assertFalse(resultReadByCode2.isOk());
        assertEquals("not_found", resultReadByCode2.getError());

        // List records with pagination and filtering
        Main.Page<Main.Record> pageResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, pageResult.getTotal());
        List<Main.Record> items = pageResult.getItems();
        assertEquals(1, items.size());
        assertEquals("CODE1", items.get(0).getCode());
        assertEquals("UpdatedName1", items.get(0).getName());

        // Check audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("Name1", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(record1.getId(), event2.getRecordId());
        assertEquals("CODE1", event2.getCode());
        assertEquals("UpdatedName1", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals("CODE2", event3.getCode());
        assertEquals("Name2", event3.getName());
    }
}