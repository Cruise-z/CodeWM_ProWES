import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Reset System.out
        System.setOut(System.out);

        // Assert the output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create second record with duplicate code "abc"
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();
        assertNotNull(record1);
        assertEquals(1L, record1.getId());
        assertEquals("CODE1", record1.getCode());
        assertEquals("Name1", record1.getName());

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();
        assertNotNull(record2);
        assertEquals(2L, record2.getId());
        assertEquals("CODE2", record2.getCode());
        assertEquals("Name2", record2.getName());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(1L, "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertNotNull(updatedRecord1);
        assertEquals(1L, updatedRecord1.getId());
        assertEquals("CODE1", updatedRecord1.getCode());
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(2L);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read by ID should return not_found for deleted record
        Main.Result<Main.Record> readByIdResult = store.readById(2L);
        assertFalse(readByIdResult.isOk());
        assertNull(readByIdResult.getValue());
        assertEquals("not_found", readByIdResult.getError());

        // Read by Code should return not_found for deleted record
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE2");
        assertFalse(readByCodeResult.isOk());
        assertNull(readByCodeResult.getValue());
        assertEquals("not_found", readByCodeResult.getError());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals(1L, items.get(0).getId());
        assertEquals("CODE1", items.get(0).getCode());
        assertEquals("UpdatedName1", items.get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        // Verify audit event for first create
        Main.AuditEvent createEvent1 = auditEvents.get(0);
        assertEquals(1L, createEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(1L, createEvent1.getRecordId());
        assertEquals("CODE1", createEvent1.getCode());
        assertEquals("Name1", createEvent1.getName());

        // Verify audit event for second create
        Main.AuditEvent createEvent2 = auditEvents.get(1);
        assertEquals(2L, createEvent2.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent2.getType());
        assertEquals(2L, createEvent2.getRecordId());
        assertEquals("CODE2", createEvent2.getCode());
        assertEquals("Name2", createEvent2.getName());

        // Verify audit event for update
        Main.AuditEvent updateEvent = auditEvents.get(2);
        assertEquals(3L, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(1L, updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("UpdatedName1", updateEvent.getName());

        // Verify audit event for delete
        Main.AuditEvent deleteEvent = auditEvents.get(3);
        assertEquals(4L, deleteEvent.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(2L, deleteEvent.getRecordId());
        assertEquals("CODE2", deleteEvent.getCode());
        assertEquals("Name2", deleteEvent.getName());
    }
}