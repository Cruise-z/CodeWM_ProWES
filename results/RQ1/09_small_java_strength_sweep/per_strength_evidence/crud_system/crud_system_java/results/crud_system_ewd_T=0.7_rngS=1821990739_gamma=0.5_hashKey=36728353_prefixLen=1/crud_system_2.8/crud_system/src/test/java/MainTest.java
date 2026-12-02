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
            final String actualOutput = outContent.toString();
            assertEquals(expectedOutput, actualOutput, "Main.main should print the correct output");
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        final Main.Store store = new Main.Store();
        final Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk(), "Creating the first record with code ABC should succeed");

        final Main.Result<Main.Record> createSecondResult = store.create("abc", "Second");
        assertFalse(createSecondResult.isOk(), "Creating the second record with code abc should fail due to duplicate normalization");
        assertEquals("duplicate", createSecondResult.getError(), "Error message should be 'duplicate' for the second record creation");
    }

    @Test
    public void test_crud_audit_list() {
        final Main.Store store = new Main.Store();

        // Create two records
        final Main.Result<Main.Record> createFirstResult = store.create("XYZ", "Initial");
        assertTrue(createFirstResult.isOk(), "Creating the first record with code XYZ should succeed");

        final Main.Result<Main.Record> createSecondResult = store.create("uvw", "Another");
        assertTrue(createSecondResult.isOk(), "Creating the second record with code uvw should succeed");

        // Update the name of the first record
        final Main.Result<Main.Record> updateResult = store.updateName(1L, "Updated");
        assertTrue(updateResult.isOk(), "Updating the name of the first record should succeed");

        // Delete the second record
        final Main.Result<Boolean> deleteResult = store.delete(2L);
        assertTrue(deleteResult.isOk(), "Deleting the second record should succeed");

        // Validate reads reflect state
        final Main.Result<Main.Record> readFirstResult = store.readById(1L);
        assertTrue(readFirstResult.isOk(), "Reading the first record by ID should succeed");
        assertEquals("Updated", readFirstResult.getValue().getName(), "Name of the first record after update should be 'Updated'");

        final Main.Result<Main.Record> readSecondResult = store.readById(2L);
        assertFalse(readSecondResult.isOk(), "Reading the second record by ID should fail after deletion");

        final Main.Result<Main.Record> readByCodeResult = store.readByCode("xyz");
        assertTrue(readByCodeResult.isOk(), "Reading the first record by code should succeed");
        assertEquals("Updated", readByCodeResult.getValue().getName(), "Name of the record after update should be 'Updated'");

        final Main.Result<Main.Record> readByInvalidCodeResult = store.readByCode("uvw");
        assertFalse(readByInvalidCodeResult.isOk(), "Reading the second record by code should fail after deletion");

        // Validate list behavior
        final Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal(), "Total count of records before pagination should be 1");
        assertEquals(1L, listResult.getItems().get(0).getId(), "ID of the record in the list should be 1");

        // Validate audit order
        final List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size(), "Number of audit events should be 3");

        final Main.AuditEvent createEvent = auditEvents.get(0);
        assertEquals(1L, createEvent.getSeq(), "Sequence number of the CREATE event should be 1");
        assertEquals(Main.EventType.CREATE, createEvent.getType(), "Type of the CREATE event should be CREATE");

        final Main.AuditEvent updateEvent = auditEvents.get(1);
        assertEquals(2L, updateEvent.getSeq(), "Sequence number of the UPDATE event should be 2");
        assertEquals(Main.EventType.UPDATE, updateEvent.getType(), "Type of the UPDATE event should be UPDATE");

        final Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(3L, deleteEvent.getSeq(), "Sequence number of the DELETE event should be 3");
        assertEquals(Main.EventType.DELETE, deleteEvent.getType(), "Type of the DELETE event should be DELETE");
    }
}