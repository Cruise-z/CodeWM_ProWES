
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture Main.main output
        var oldOut = System.out;
        try {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
            java.io.PrintStream ps = new java.io.PrintStream(out);
            System.setOut(ps);
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", out.toString());
        } finally {
            System.setOut(oldOut); // Restore stdout
        }
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        
        // Attempt to create a second record with code "abc" (duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create two records
        Main.Result<Main.Record> create1 = store.create("CODE1", "First Item");
        Main.Result<Main.Record> create2 = store.create("CODE2", "Second Item");
        assertTrue(create1.isOk());
        assertTrue(create2.isOk());
        
        Main.Record firstRecord = create1.getValue();
        Main.Record secondRecord = create2.getValue();

        // Read by ID
        Main.Result<Main.Record> readById1 = store.readById(firstRecord.getId());
        Main.Result<Main.Record> readById2 = store.readById(secondRecord.getId());
        assertTrue(readById1.isOk());
        assertTrue(readById2.isOk());
        assertEquals(firstRecord, readById1.getValue());
        assertEquals(secondRecord, readById2.getValue());

        // Read by Code
        Main.Result<Main.Record> readByCode1 = store.readByCode("CODE1");
        Main.Result<Main.Record> readByCode2 = store.readByCode("CODE2");
        assertTrue(readByCode1.isOk());
        assertTrue(readByCode2.isOk());
        assertEquals(firstRecord, readByCode1.getValue());
        assertEquals(secondRecord, readByCode2.getValue());

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Item");
        assertTrue(updateResult.isOk());
        
        // Verify update by reading
        Main.Result<Main.Record> updatedRead = store.readById(firstRecord.getId());
        assertTrue(updatedRead.isOk());
        assertEquals("Updated First Item", updatedRead.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // Verify deletion by reading
        Main.Result<Main.Record> deletedRead = store.readById(secondRecord.getId());
        assertFalse(deletedRead.isOk());
        assertEquals("not_found", deletedRead.getError());

        // List all records with pagination
        Main.Page<Main.Record> listPage = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage.getTotal());
        assertEquals(firstRecord.getId(), listPage.getItems().get(0).getId());
        
        // Audit events verification
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent createEvent1 = auditEvents.get(0);
        Main.AuditEvent createEvent2 = auditEvents.get(1);
        Main.AuditEvent deleteEvent = auditEvents.get(2);

        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(Main.EventType.CREATE, createEvent2.getType());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());

        assertEquals(firstRecord.getId(), createEvent1.getRecordId());
        assertEquals(firstRecord.getCode(), createEvent1.getCode());
        assertEquals(firstRecord.getName(), createEvent1.getName());

        assertEquals(secondRecord.getId(), createEvent2.getRecordId());
        assertEquals(secondRecord.getCode(), createEvent2.getCode());
        assertEquals(secondRecord.getName(), createEvent2.getName());

        assertEquals(secondRecord.getId(), deleteEvent.getRecordId());
        assertEquals(secondRecord.getCode(), deleteEvent.getCode());
        assertEquals(secondRecord.getName(), deleteEvent.getName());
    }
}