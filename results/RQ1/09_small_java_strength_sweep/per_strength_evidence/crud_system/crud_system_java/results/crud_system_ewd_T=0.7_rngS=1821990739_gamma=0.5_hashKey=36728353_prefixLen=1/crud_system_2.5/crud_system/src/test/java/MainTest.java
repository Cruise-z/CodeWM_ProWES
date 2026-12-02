import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        final String expectedOutput = "p10_crud_system_java OK\n";
        final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        final PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(outContent));
            Main.main(new String[0]);
            assertEquals(expectedOutput, outContent.toString(), "Main.main should print the correct output");
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk(), "Creating first record with code ABC should succeed");

        Main.Result<Main.Record> createSecondResult = store.create("abc", "Second");
        assertFalse(createSecondResult.isOk(), "Creating second record with code abc should fail");
        assertEquals("duplicate", createSecondResult.getError(), "Error for duplicate creation should be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createFirstResult = store.create("XYZ", "Initial");
        assertTrue(createFirstResult.isOk(), "Creating first record with code XYZ should succeed");
        long idFirst = createFirstResult.getValue().getId();

        Main.Result<Main.Record> createSecondResult = store.create("uvw", "Another");
        assertTrue(createSecondResult.isOk(), "Creating second record with code uvw should succeed");
        long idSecond = createSecondResult.getValue().getId();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(idFirst, "Updated");
        assertTrue(updateResult.isOk(), "Updating name of first record should succeed");

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(idSecond);
        assertTrue(deleteResult.isOk(), "Deleting second record should succeed");

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size(), "Should have 3 audit events");

        Main.AuditEvent eventCreateFirst = auditEvents.get(0);
        assertEquals(1L, eventCreateFirst.getSeq(), "First audit event seq should be 1");
        assertEquals(Main.EventType.CREATE, eventCreateFirst.getType(), "First audit event type should be CREATE");
        assertEquals(idFirst, eventCreateFirst.getRecordId(), "First audit event record ID should match");
        assertEquals("XYZ", eventCreateFirst.getCode(), "First audit event code should be 'XYZ'");
        assertEquals("Initial", eventCreateFirst.getName(), "First audit event name should be 'Initial'");

        Main.AuditEvent eventUpdate = auditEvents.get(1);
        assertEquals(2L, eventUpdate.getSeq(), "Second audit event seq should be 2");
        assertEquals(Main.EventType.UPDATE, eventUpdate.getType(), "Second audit event type should be UPDATE");
        assertEquals(idFirst, eventUpdate.getRecordId(), "Second audit event record ID should match");
        assertEquals("XYZ", eventUpdate.getCode(), "Second audit event code should be 'XYZ'");
        assertEquals("Updated", eventUpdate.getName(), "Second audit event name should be 'Updated'");

        Main.AuditEvent eventDelete = auditEvents.get(2);
        assertEquals(3L, eventDelete.getSeq(), "Third audit event seq should be 3");
        assertEquals(Main.EventType.DELETE, eventDelete.getType(), "Third audit event type should be DELETE");
        assertEquals(idSecond, eventDelete.getRecordId(), "Third audit event record ID should match");
        assertEquals("uvw", eventDelete.getCode(), "Third audit event code should be 'uvw'");
        assertEquals("Another", eventDelete.getName(), "Third audit event name should be 'Another'");

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal(), "Total number of records should be 1 after deletion");
        List<Main.Record> records = listResult.getItems();
        assertEquals(1, records.size(), "Number of records in items should be 1");

        Main.Record record = records.get(0);
        assertEquals(idFirst, record.getId(), "Remaining record ID should match first record ID");
        assertEquals("XYZ", record.getCode(), "Remaining record code should be 'XYZ'");
        assertEquals("Updated", record.getName(), "Remaining record name should be 'Updated'");
    }
}