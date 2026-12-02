import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[]{});

        // Assert that the output is exactly "p10_crud_system_java OK\n"
        assertEquals("p10_crud_system_java OK\n", outContent.toString());

        // Reset System.out
        System.setOut(System.out);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create second record with code "abc" (should be rejected due to case-insensitive duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Read the updated record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readRecord1 = readByIdResult.getValue();
        assertEquals("UpdatedName1", readRecord1.getName());

        // Read the deleted record by ID (should fail)
        Main.Result<Main.Record> readDeletedByIdResult = store.readById(record2.getId());
        assertFalse(readDeletedByIdResult.isOk());
        assertEquals("not_found", readDeletedByIdResult.getError());

        // Read the updated record by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        Main.Record readRecordByCode = readByCodeResult.getValue();
        assertEquals("UpdatedName1", readRecordByCode.getName());

        // List all records with no filter
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("CODE1", items.get(0).getCode());
        assertEquals("UpdatedName1", items.get(0).getName());

        // List all audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify the first audit event (CREATE)
        Main.AuditEvent auditEvent1 = auditEvents.get(0);
        assertEquals(1, auditEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent1.getType());
        assertEquals(record1.getId(), auditEvent1.getRecordId());
        assertEquals("CODE1", auditEvent1.getCode());
        assertEquals("Name1", auditEvent1.getName());

        // Verify the second audit event (UPDATE)
        Main.AuditEvent auditEvent2 = auditEvents.get(1);
        assertEquals(2, auditEvent2.getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvent2.getType());
        assertEquals(record1.getId(), auditEvent2.getRecordId());
        assertEquals("CODE1", auditEvent2.getCode());
        assertEquals("UpdatedName1", auditEvent2.getName());

        // Verify the third audit event (DELETE)
        Main.AuditEvent auditEvent3 = auditEvents.get(2);
        assertEquals(3, auditEvent3.getSeq());
        assertEquals(Main.EventType.DELETE, auditEvent3.getType());
        assertEquals(record2.getId(), auditEvent3.getRecordId());
        assertEquals("CODE2", auditEvent3.getCode());
        assertEquals("Name2", auditEvent3.getName());
    }
}