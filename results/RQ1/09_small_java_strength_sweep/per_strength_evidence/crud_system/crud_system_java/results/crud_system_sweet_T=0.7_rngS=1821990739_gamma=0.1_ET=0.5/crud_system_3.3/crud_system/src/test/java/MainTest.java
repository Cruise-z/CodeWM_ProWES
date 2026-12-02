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

        // Restore standard output stream
        System.setOut(originalOut);

        // Verify output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        // Attempt to create second record with code "abc" (should be rejected)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertNull(createResult2.getValue());
        assertEquals("duplicate", createResult2.getError());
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

        // Read by id of first record and verify update
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readRecord1 = readByIdResult.getValue();
        assertEquals(updatedRecord1.getId(), readRecord1.getId());
        assertEquals(updatedRecord1.getCode(), readRecord1.getCode());
        assertEquals(updatedRecord1.getName(), readRecord1.getName());

        // Read by code of first record and verify update
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        Main.Record readRecord2 = readByCodeResult.getValue();
        assertEquals(updatedRecord1.getId(), readRecord2.getId());
        assertEquals(updatedRecord1.getCode(), readRecord2.getCode());
        assertEquals(updatedRecord1.getName(), readRecord2.getName());

        // Read by id of second record and verify deletion
        Main.Result<Main.Record> readByIdDeletedResult = store.readById(record2.getId());
        assertFalse(readByIdDeletedResult.isOk());
        assertNull(readByIdDeletedResult.getValue());
        assertEquals("not_found", readByIdDeletedResult.getError());

        // Read by code of second record and verify deletion
        Main.Result<Main.Record> readByCodeDeletedResult = store.readByCode("CODE2");
        assertFalse(readByCodeDeletedResult.isOk());
        assertNull(readByCodeDeletedResult.getValue());
        assertEquals("not_found", readByCodeDeletedResult.getError());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> listItems = listResult.getItems();
        assertEquals(1, listItems.size());
        assertEquals(updatedRecord1.getId(), listItems.get(0).getId());
        assertEquals(updatedRecord1.getCode(), listItems.get(0).getCode());
        assertEquals(updatedRecord1.getName(), listItems.get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent auditEvent1 = auditEvents.get(0);
        assertEquals(1, auditEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent1.getType());
        assertEquals(record1.getId(), auditEvent1.getRecordId());
        assertEquals("CODE1", auditEvent1.getCode());
        assertEquals("First", auditEvent1.getName());

        Main.AuditEvent auditEvent2 = auditEvents.get(1);
        assertEquals(2, auditEvent2.getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvent2.getType());
        assertEquals(record1.getId(), auditEvent2.getRecordId());
        assertEquals("CODE1", auditEvent2.getCode());
        assertEquals("UpdatedFirst", auditEvent2.getName());

        Main.AuditEvent auditEvent3 = auditEvents.get(2);
        assertEquals(3, auditEvent3.getSeq());
        assertEquals(Main.EventType.DELETE, auditEvent3.getType());
        assertEquals(record2.getId(), auditEvent3.getRecordId());
        assertEquals("CODE2", auditEvent3.getCode());
        assertEquals("Second", auditEvent3.getName());
    }
}