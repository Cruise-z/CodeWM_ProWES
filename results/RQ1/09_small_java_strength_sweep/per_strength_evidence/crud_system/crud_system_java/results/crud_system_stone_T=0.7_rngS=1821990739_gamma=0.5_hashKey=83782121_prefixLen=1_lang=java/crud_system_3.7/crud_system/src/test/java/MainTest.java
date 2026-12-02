import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        final String[] args = {};
        final String expectedOutput = "p10_crud_system_java OK\n";
        final Main.Store store = new Main.Store();

        try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
             final PrintStream printStream = new PrintStream(outputStream)) {
            System.setOut(printStream);
            Main.main(args);

            final String printed = outputStream.toString();
            assertEquals(expectedOutput, printed, "Main.main did not print the correct message");
        } finally {
            System.setOut(System.out);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        final Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk(), "First record creation should succeed");

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk(), "Second record creation should fail due to duplicate code");
        assertEquals("duplicate", result2.getError(), "Error tag should be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        final Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("CODE1", "Name1");
        assertTrue(result1.isOk(), "Record creation should succeed");

        Main.Result<Main.Record> result2 = store.create("CODE2", "Name2");
        assertTrue(result2.isOk(), "Record creation should succeed");

        Main.Record record1 = result1.getValue();
        Main.Record record2 = result2.getValue();

        // Read by ID
        Main.Result<Main.Record> readById1 = store.readById(record1.getId());
        assertTrue(readById1.isOk(), "Record should exist");

        Main.Result<Main.Record> readByCode1 = store.readByCode("CODE1");
        assertTrue(readByCode1.isOk(), "Record should exist");

        Main.Record retrievedRecord1 = readById1.getValue();
        assertEquals(record1.getId(), retrievedRecord1.getId(), "ID should match");

        Main.Record retrievedRecord2 = readByCode1.getValue();
        assertEquals(record1.getId(), retrievedRecord2.getId(), "ID should match");

        // Update name
        Main.Result<Main.Record> updateName1 = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateName1.isOk(), "Name update should succeed");

        Main.Record updatedRecord1 = updateName1.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName(), "Name should be updated");

        // Delete record
        Main.Result<Boolean> delete1 = store.delete(record2.getId());
        assertTrue(delete1.isOk(), "Record should be deleted");

        Main.Result<Main.Record> readById2 = store.readById(record2.getId());
        assertFalse(readById2.isOk(), "Record should not exist");

        Main.Result<Main.Record> readByCode2 = store.readByCode("CODE2");
        assertFalse(readByCode2.isOk(), "Record should not exist");

        // List records
        Main.Page<Main.Record> page = store.list("", 0, 100);
        assertEquals(1, page.getTotal(), "One item should remain");
        assertEquals(1, page.getItems().size(), "One item should remain");
        assertEquals(record1.getId(), page.getItems().get(0).getId(), "Item should be correct");

        // Audit trail
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size(), "Three audit events should exist");

        Main.AuditEvent event1 = audits.get(0);
        assertEquals(1, event1.getSeq(), "Sequence should be 1");
        assertEquals(Main.EventType.CREATE, event1.getType(), "Event type should be CREATE");
        assertEquals(record1.getId(), event1.getRecordId(), "Record ID should match");
        assertEquals(record1.getCode(), event1.getCode(), "Record code should match");
        assertEquals(record1.getName(), event1.getName(), "Record name should match");

        Main.AuditEvent event2 = audits.get(1);
        assertEquals(2, event2.getSeq(), "Sequence should be 2");
        assertEquals(Main.EventType.UPDATE, event2.getType(), "Event type should be UPDATE");
        assertEquals(record1.getId(), event2.getRecordId(), "Record ID should match");
        assertEquals(record1.getCode(), event2.getCode(), "Record code should match");
        assertEquals(updatedRecord1.getName(), event2.getName(), "Record name should match");

        Main.AuditEvent event3 = audits.get(2);
        assertEquals(3, event3.getSeq(), "Sequence should be 3");
        assertEquals(Main.EventType.DELETE, event3.getType(), "Event type should be DELETE");
        assertEquals(record2.getId(), event3.getRecordId(), "Record ID should match");
        assertEquals(record2.getCode(), event3.getCode(), "Record code should match");
        assertEquals(record2.getName(), event3.getName(), "Record name should match");
    }
}