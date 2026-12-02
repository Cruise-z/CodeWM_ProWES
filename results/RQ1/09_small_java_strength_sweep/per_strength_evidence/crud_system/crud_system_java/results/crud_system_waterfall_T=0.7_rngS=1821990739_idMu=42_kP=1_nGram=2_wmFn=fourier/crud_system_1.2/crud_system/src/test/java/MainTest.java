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

        // Attempt to create second record with code "abc" (duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "First");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("UVW", "Second");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First", updateResult.getValue().getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read updated first record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("Updated First", readByIdResult.getValue().getName());

        // Read deleted second record by ID
        Main.Result<Main.Record> readDeletedByIdResult = store.readById(record2.getId());
        assertFalse(readDeletedByIdResult.isOk());
        assertEquals("not_found", readDeletedByIdResult.getError());

        // Read deleted second record by code
        Main.Result<Main.Record> readDeletedByCodeResult = store.readByCode("UVW");
        assertFalse(readDeletedByCodeResult.isOk());
        assertEquals("not_found", readDeletedByCodeResult.getError());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("XYZ", items.get(0).getCode());
        assertEquals("Updated First", items.get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        // Verify audit event for first creation
        Main.AuditEvent auditEvent1 = auditEvents.get(0);
        assertEquals(1, auditEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent1.getType());
        assertEquals(record1.getId(), auditEvent1.getRecordId());
        assertEquals("XYZ", auditEvent1.getCode());
        assertEquals("First", auditEvent1.getName());

        // Verify audit event for second creation
        Main.AuditEvent auditEvent2 = auditEvents.get(1);
        assertEquals(2, auditEvent2.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent2.getType());
        assertEquals(record2.getId(), auditEvent2.getRecordId());
        assertEquals("UVW", auditEvent2.getCode());
        assertEquals("Second", auditEvent2.getName());

        // Verify audit event for update
        Main.AuditEvent auditEvent3 = auditEvents.get(2);
        assertEquals(3, auditEvent3.getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvent3.getType());
        assertEquals(record1.getId(), auditEvent3.getRecordId());
        assertEquals("XYZ", auditEvent3.getCode());
        assertEquals("Updated First", auditEvent3.getName());

        // Verify audit event for deletion
        Main.AuditEvent auditEvent4 = auditEvents.get(3);
        assertEquals(4, auditEvent4.getSeq());
        assertEquals(Main.EventType.DELETE, auditEvent4.getType());
        assertEquals(record2.getId(), auditEvent4.getRecordId());
        assertEquals("UVW", auditEvent4.getCode());
        assertEquals("Second", auditEvent4.getName());
    }
}