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

        Main.Result<Main.Record> result1 = store.create("CODE1", "RecordOne");
        assertTrue(result1.isOk(), "RecordOne creation should succeed");

        Main.Record firstRecord = result1.getValue();
        assertNotNull(firstRecord, "RecordOne should not be null");

        Main.Result<Main.Record> result2 = store.create("CODE2", "RecordTwo");
        assertTrue(result2.isOk(), "RecordTwo creation should succeed");

        Main.Record secondRecord = result2.getValue();
        assertNotNull(secondRecord, "RecordTwo should not be null");

        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "UpdatedRecordOne");
        assertTrue(updateResult.isOk(), "Update of RecordOne should succeed");

        Main.Record updatedFirstRecord = updateResult.getValue();
        assertNotNull(updatedFirstRecord, "UpdatedRecordOne should not be null");
        assertEquals("UpdatedRecordOne", updatedFirstRecord.getName());

        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk(), "Deletion of RecordTwo should succeed");

        Main.Page<Main.Record> listAll = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listAll.getTotal());
        assertEquals(1, listAll.getItems().size());

        Main.Record retrievedRecord = listAll.getItems().get(0);
        assertEquals(firstRecord.getId(), retrievedRecord.getId());

        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        Main.AuditEvent event1 = audits.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(firstRecord.getId(), event1.getRecordId());
        assertEquals(firstRecord.getCode(), event1.getCode());
        assertEquals(firstRecord.getName(), event1.getName());

        Main.AuditEvent event2 = audits.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(secondRecord.getId(), event2.getRecordId());
        assertEquals(secondRecord.getCode(), event2.getCode());
        assertEquals(secondRecord.getName(), event2.getName());

        Main.AuditEvent event3 = audits.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertEquals(firstRecord.getId(), event3.getRecordId());
        assertEquals(firstRecord.getCode(), event3.getCode());
        assertEquals(updatedFirstRecord.getName(), event3.getName());

        Main.Record nonExisting = store.readById(secondRecord.getId()).getValue();
        assertNull(nonExisting, "Deleted record should not exist");

        Main.Record byCode = store.readByCode("CODE2").getValue();
        assertNull(byCode, "Deleted record by code should not exist");

        Main.Record byValidId = store.readById(firstRecord.getId()).getValue();
        assertNotNull(byValidId, "Non-deleted record by id should exist");

        Main.Record byValidCode = store.readByCode("CODE1").getValue();
        assertNotNull(byValidCode, "Non-deleted record by code should exist");

        Main.Record byInvalidCode = store.readByCode("CODE3").getValue();
        assertNull(byInvalidCode, "Non-existent code should not exist");

        Main.Record byInvalidId = store.readById(123L).getValue();
        assertNull(byInvalidId, "Non-existent id should not exist");

        Main.Page<Main.Record> listEmpty = store.list("NoSuchQuery", 0, Integer.MAX_VALUE);
        assertEquals(0, listEmpty.getTotal());
        assertEquals(0, listEmpty.getItems().size());

        Main.Page<Main.Record> listFiltered = store.list("updatedrecordone", 0, Integer.MAX_VALUE);
        assertEquals(1, listFiltered.getTotal());
        assertEquals(1, listFiltered.getItems().size());

        Main.Record firstMatch = listFiltered.getItems().get(0);
        assertEquals(firstRecord.getId(), firstMatch.getId());

        Main.Page<Main.Record> listPaged = store.list("", 0, 1);
        assertEquals(1, listPaged.getTotal());
        assertEquals(1, listPaged.getItems().size());

        Main.Record firstPage = listPaged.getItems().get(0);
        assertEquals(firstRecord.getId(), firstPage.getId());

        Main.Page<Main.Record> listOutOfRange = store.list("", 10, 1);
        assertEquals(1, listOutOfRange.getTotal());
        assertEquals(0, listOutOfRange.getItems().size());

        Main.Record noPage = null;
        for (Main.Record item : listOutOfRange.getItems()) {
            noPage = item;
            break;
        }
        assertNull(noPage, "Out of range page should not contain items");

        Main.Page<Main.Record> listWithLimit = store.list("", 0, 0);
        assertEquals(1, listWithLimit.getTotal());
        assertEquals(0, listWithLimit.getItems().size());

        Main.Record noLimit = null;
        for (Main.Record item : listWithLimit.getItems()) {
            noLimit = item;
            break;
        }
        assertNull(noLimit, "Page with zero limit should not contain items");

        Main.Record noNegativeOffset = null;
        try {
            Main.Page<Main.Record> negativeOffset = store.list("", -1, 1);
            fail("Method call with negative offset should throw an exception");
        } catch (IllegalArgumentException ignored) {}

        Main.Record noNegativeLimit = null;
        try {
            Main.Page<Main.Record> negativeLimit = store.list("", 0, -1);
            fail("Method call with negative limit should throw an exception");
        } catch (IllegalArgumentException ignored) {}
    }
}