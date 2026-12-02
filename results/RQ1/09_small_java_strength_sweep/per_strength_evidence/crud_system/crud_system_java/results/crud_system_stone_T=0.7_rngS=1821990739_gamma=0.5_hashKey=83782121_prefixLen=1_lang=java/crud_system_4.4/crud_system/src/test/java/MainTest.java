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

        Main.Result<Main.Record> updatedRecord1Result = store.readById(record1.getId());
        assertTrue(updatedRecord1Result.isOk(), "Record1 read after update should succeed");

        Main.Record updatedRecord1 = updatedRecord1Result.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName(), "Record1 name after update should be 'UpdatedName1'");

        Main.Result<Main.Record> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk(), "Record2 deletion should succeed");

        Main.Result<Main.Record> deletedRecord2Result = store.readById(record2.getId());
        assertFalse(deletedRecord2Result.isOk(), "Record2 read after delete should fail");
        assertEquals("not_found", deletedRecord2Result.getError(), "Error should be 'not_found'");

        Main.Page<Main.Record> listAllResult = store.list("", 0, 1000);
        assertEquals(1, listAllResult.getTotal(), "List all should return 1 item");
        assertEquals(1, listAllResult.getItems().size(), "List all should return 1 item");

        Main.Record listedRecord1 = listAllResult.getItems().get(0);
        assertEquals(updatedRecord1.getId(), listedRecord1.getId(), "Listed record ID should match Record1 ID after update");
        assertEquals(updatedRecord1.getCode(), listedRecord1.getCode(), "Listed record code should match Record1 code after update");
        assertEquals(updatedRecord1.getName(), listedRecord1.getName(), "Listed record name should match Record1 name after update");

        Main.Record auditFirstEventRecord = store.audit().get(0).getRecord();
        assertEquals(record1.getId(), auditFirstEventRecord.getId(), "Audit event 1 ID should match Record1 ID after create");
        assertEquals(record1.getCode(), auditFirstEventRecord.getCode(), "Audit event 1 code should match Record1 code after create");
        assertEquals(record1.getName(), auditFirstEventRecord.getName(), "Audit event 1 name should match Record1 name after create");

        Main.Record auditSecondEventRecord = store.audit().get(1).getRecord();
        assertEquals(record2.getId(), auditSecondEventRecord.getId(), "Audit event 2 ID should match Record2 ID after create");
        assertEquals(record2.getCode(), auditSecondEventRecord.getCode(), "Audit event 2 code should match Record2 code after create");
        assertEquals(record2.getName(), auditSecondEventRecord.getName(), "Audit event 2 name should match Record2 name after create");

        Main.Record auditThirdEventRecord = store.audit().get(2).getRecord();
        assertEquals(updatedRecord1.getId(), auditThirdEventRecord.getId(), "Audit event 3 ID should match Record1 ID after update");
        assertEquals(updatedRecord1.getCode(), auditThirdEventRecord.getCode(), "Audit event 3 code should match Record1 code after update");
        assertEquals(updatedRecord1.getName(), auditThirdEventRecord.getName(), "Audit event 3 name should match Record1 name after update");

        Main.Record auditFourthEventRecord = store.audit().get(3).getRecord();
        assertEquals(record2.getId(), auditFourthEventRecord.getId(), "Audit event 4 ID should match Record2 ID after delete");
        assertEquals(record2.getCode(), auditFourthEventRecord.getCode(), "Audit event 4 code should match Record2 code after delete");
        assertEquals(record2.getName(), auditFourthEventRecord.getName(), "Audit event 4 name should match Record2 name after delete");

        assertEquals(4, store.audit().size(), "Audit log should have 4 events");
    }
}