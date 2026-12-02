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
        assertTrue(createFirstResult.isOk(), "Creating the first record with code ABC should succeed");

        Main.Result<Main.Record> createSecondResult = store.create("abc", "Second");
        assertFalse(createSecondResult.isOk(), "Creating the second record with code abc should fail due to duplicate");
        assertEquals("duplicate", createSecondResult.getError(), "Error message for duplicate should be \"duplicate\"");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createFirstResult = store.create("XYZ", "Initial");
        assertTrue(createFirstResult.isOk(), "Creating the first record with code XYZ should succeed");

        Main.Result<Main.Record> createSecondResult = store.create("uvw", "Other");
        assertTrue(createSecondResult.isOk(), "Creating the second record with code uvw should succeed");

        long idFirst = createFirstResult.getValue().getId();
        long idSecond = createSecondResult.getValue().getId();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(idFirst, "Updated");
        assertTrue(updateResult.isOk(), "Updating the name of the first record should succeed");

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(idSecond);
        assertTrue(deleteResult.isOk(), "Deleting the second record should succeed");

        // Validate reads reflect state
        Main.Result<Main.Record> readFirstResult = store.readById(idFirst);
        assertTrue(readFirstResult.isOk(), "Reading the first record by ID should succeed");
        assertEquals("Updated", readFirstResult.getValue().getName(), "Name should be updated");

        Main.Result<Main.Record> readByCodeResult = store.readByCode("xyz");
        assertTrue(readByCodeResult.isOk(), "Reading the first record by code should succeed");
        assertEquals("XYZ", readByCodeResult.getValue().getCode(), "Code should be preserved");

        Main.Result<Main.Record> readSecondResult = store.readById(idSecond);
        assertFalse(readSecondResult.isOk(), "Reading the deleted second record by ID should fail");
        assertEquals("not_found", readSecondResult.getError(), "Error message should be \"not_found\"");

        // Validate list
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal(), "Total should be 1 after deletion");
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size(), "Items size should be 1 after deletion");
        assertEquals("XYZ", items.get(0).getCode(), "Remaining item should be XYZ");

        // Validate audit
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size(), "Three audit events should be recorded");

        Main.AuditEvent createFirstAudit = auditEvents.get(0);
        assertEquals(1L, createFirstAudit.getSeq(), "First audit seq should be 1");
        assertEquals(Main.EventType.CREATE, createFirstAudit.getType(), "First audit type should be CREATE");
        assertEquals(idFirst, createFirstAudit.getRecordId(), "First audit record ID should match");
        assertEquals("XYZ", createFirstAudit.getCode(), "First audit code should be XYZ");

        Main.AuditEvent updateAudit = auditEvents.get(1);
        assertEquals(2L, updateAudit.getSeq(), "Second audit seq should be 2");
        assertEquals(Main.EventType.UPDATE, updateAudit.getType(), "Second audit type should be UPDATE");
        assertEquals(idFirst, updateAudit.getRecordId(), "Second audit record ID should match");
        assertEquals("XYZ", updateAudit.getCode(), "Second audit code should be XYZ");

        Main.AuditEvent deleteAudit = auditEvents.get(2);
        assertEquals(3L, deleteAudit.getSeq(), "Third audit seq should be 3");
        assertEquals(Main.EventType.DELETE, deleteAudit.getType(), "Third audit type should be DELETE");
        assertEquals(idSecond, deleteAudit.getRecordId(), "Third audit record ID should match");
        assertEquals("uvw", deleteAudit.getCode(), "Third audit code should be uvw");
    }
}