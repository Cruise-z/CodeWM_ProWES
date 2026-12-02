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
        assertFalse(result2.isOk(), "Second record creation with same code (case insensitive) should fail");
        assertEquals("duplicate", result2.getError(), "Error should be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        final Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("CODE1", "Name1");
        assertTrue(result1.isOk(), "Record1 creation should succeed");

        Main.Result<Main.Record> result2 = store.create("CODE2", "Name2");
        assertTrue(result2.isOk(), "Record2 creation should succeed");

        Main.Record record1 = result1.getValue();
        Main.Record record2 = result2.getValue();

        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk(), "Record1 update should succeed");

        Main.Result<Main.Record> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk(), "Record2 deletion should succeed");

        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk(), "Record1 read by ID should succeed");

        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk(), "Record1 read by code should succeed");

        Main.Page<Main.Record> listResult = store.list("", 0, 1000);
        assertEquals(1, listResult.getTotal(), "List result total should be 1");
        assertEquals(1, listResult.getItems().size(), "List items should have 1 record");

        Main.Record listedRecord = listResult.getItems().get(0);
        assertEquals(record1.getId(), listedRecord.getId(), "Listed record ID should match Record1 ID");
        assertEquals(record1.getCode(), listedRecord.getCode(), "Listed record code should match Record1 code");

        Main.Record updatedRecord = updateResult.getValue();
        assertEquals(updatedRecord.getId(), listedRecord.getId(), "Listed record ID should match Updated Record ID");
        assertEquals(updatedRecord.getName(), listedRecord.getName(), "Listed record name should match Updated Record Name");

        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size(), "Audit log should have 3 events");

        Main.AuditEvent event1 = audits.get(0);
        assertEquals(1L, event1.getSeq(), "Audit event 1 seq should be 1");
        assertEquals(Main.EventType.CREATE, event1.getType(), "Audit event 1 type should be CREATE");
        assertEquals(record1.getId(), event1.getRecordId(), "Audit event 1 record ID should match Record1 ID");
        assertEquals(record1.getCode(), event1.getCode(), "Audit event 1 code should match Record1 code");

        Main.AuditEvent event2 = audits.get(1);
        assertEquals(2L, event2.getSeq(), "Audit event 2 seq should be 2");
        assertEquals(Main.EventType.UPDATE, event2.getType(), "Audit event 2 type should be UPDATE");
        assertEquals(record1.getId(), event2.getRecordId(), "Audit event 2 record ID should match Record1 ID");
        assertEquals(updatedRecord.getCode(), event2.getCode(), "Audit event 2 code should match Updated Record code");

        Main.AuditEvent event3 = audits.get(2);
        assertEquals(3L, event3.getSeq(), "Audit event 3 seq should be 3");
        assertEquals(Main.EventType.DELETE, event3.getType(), "Audit event 3 type should be DELETE");
        assertEquals(record2.getId(), event3.getRecordId(), "Audit event 3 record ID should match Record2 ID");
        assertEquals(record2.getCode(), event3.getCode(), "Audit event 3 code should match Record2 code");
    }
}