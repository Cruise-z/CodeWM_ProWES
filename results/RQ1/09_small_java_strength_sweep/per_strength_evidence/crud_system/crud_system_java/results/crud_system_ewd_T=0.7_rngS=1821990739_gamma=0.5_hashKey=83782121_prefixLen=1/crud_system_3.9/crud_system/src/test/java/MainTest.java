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
        }
    }

    @Test
    public void test_duplicate_rejection() {
        final Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk(), "Failed to create first record");

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk(), "Did not reject duplicate code (ABC vs abc)");
        assertEquals("duplicate", result2.getError(), "Error tag for duplicate code mismatched");
    }

    @Test
    public void test_crud_audit_list() {
        final Main.Store store = new Main.Store();

        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk(), "Failed to create first record");

        Main.Record firstRecord = resultCreate1.getValue();
        assertNotNull(firstRecord, "Value missing for created record");

        Main.Record updatedRecord = null;

        Main.Result<Main.Record> resultUpdate1 = store.updateName(firstRecord.getId(), "UpdatedName1");
        assertTrue(resultUpdate1.isOk(), "Failed to update first record name");

        Main.Record resultReadById1 = store.readById(firstRecord.getId()).getValue();
        assertNotNull(resultReadById1, "Failed to read by ID after update");
        assertEquals("UpdatedName1", resultReadById1.getName(), "Name did not update correctly");

        Main.Record resultReadByCode1 = store.readByCode("CODE1").getValue();
        assertNotNull(resultReadByCode1, "Failed to read by CODE after update");
        assertEquals("CODE1", resultReadByCode1.getCode(), "CODE mismatch after update");
        assertEquals("UpdatedName1", resultReadByCode1.getName(), "Name did not update correctly");

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk(), "Failed to create second record");

        Main.Record secondRecord = resultCreate2.getValue();
        assertNotNull(secondRecord, "Value missing for created record");

        Main.Result<Main.Record> resultReadById2 = store.readById(secondRecord.getId()).getValue();
        assertNotNull(resultReadById2, "Failed to read by ID second record");

        Main.Record resultReadByCode2 = store.readByCode("CODE2").getValue();
        assertNotNull(resultReadByCode2, "Failed to read by CODE second record");

        Main.Result<Boolean> resultDelete = store.delete(secondRecord.getId());
        assertTrue(resultDelete.isOk(), "Failed to delete second record");

        Main.Record resultReadById3 = store.readById(secondRecord.getId()).getValue();
        assertNull(resultReadById3, "Deleted record found by ID");

        Main.Record resultReadByCode3 = store.readByCode("CODE2").getValue();
        assertNull(resultReadByCode3, "Deleted record found by CODE");

        Main.Page<Main.Record> resultPaginate = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, resultPaginate.getTotal(), "Paginated result total incorrect");
        assertEquals(1, resultPaginate.getItems().size(), "Paginated result size incorrect");
        assertEquals(firstRecord.getId(), resultPaginate.getItems().get(0).getId(), "Paginated result item mismatch");

        Main.Page<Main.Record> resultPaginateFiltered1 = store.list("Name", 0, Integer.MAX_VALUE);
        assertEquals(1, resultPaginateFiltered1.getTotal(), "Filtered paginated result total incorrect");
        assertEquals(1, resultPaginateFiltered1.getItems().size(), "Filtered paginated result size incorrect");
        assertEquals(firstRecord.getId(), resultPaginateFiltered1.getItems().get(0).getId(), "Filtered paginated result item mismatch");

        Main.Page<Main.Record> resultPaginateFiltered2 = store.list("Name1", 0, Integer.MAX_VALUE);
        assertEquals(1, resultPaginateFiltered2.getTotal(), "Filtered paginated result total incorrect");
        assertEquals(1, resultPaginateFiltered2.getItems().size(), "Filtered paginated result size incorrect");
        assertEquals(firstRecord.getId(), resultPaginateFiltered2.getItems().get(0).getId(), "Filtered paginated result item mismatch");

        Main.Page<Main.Record> resultPaginateFiltered3 = store.list("NonExistent", 0, Integer.MAX_VALUE);
        assertEquals(0, resultPaginateFiltered3.getTotal(), "Filtered paginated result total incorrect");
        assertEquals(0, resultPaginateFiltered3.getItems().size(), "Filtered paginated result size incorrect");

        Main.Page<Main.Record> resultPaginateFilteredOffsetLimit = store.list("Name", 0, 1);
        assertEquals(1, resultPaginateFilteredOffsetLimit.getTotal(), "Filtered paginated result total incorrect");
        assertEquals(1, resultPaginateFilteredOffsetLimit.getItems().size(), "Filtered paginated result size incorrect");
        assertEquals(firstRecord.getId(), resultPaginateFilteredOffsetLimit.getItems().get(0).getId(), "Filtered paginated result item mismatch");

        Main.List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size(), "Audit event size mismatch");

        Main.AuditEvent event1 = audits.get(0);
        assertEquals(1L, event1.getSeq(), "Audit event 1 sequence number incorrect");
        assertEquals(Main.EventType.CREATE, event1.getType(), "Audit event 1 type mismatch");
        assertEquals(firstRecord.getId(), event1.getRecordId(), "Audit event 1 record ID mismatch");
        assertEquals(firstRecord.getCode(), event1.getCode(), "Audit event 1 code mismatch");
        assertEquals(firstRecord.getName(), event1.getName(), "Audit event 1 name mismatch");

        Main.AuditEvent event2 = audits.get(1);
        assertEquals(2L, event2.getSeq(), "Audit event 2 sequence number incorrect");
        assertEquals(Main.EventType.UPDATE, event2.getType(), "Audit event 2 type mismatch");
        assertEquals(firstRecord.getId(), event2.getRecordId(), "Audit event 2 record ID mismatch");
        assertEquals(firstRecord.getCode(), event2.getCode(), "Audit event 2 code mismatch");
        assertEquals(updatedRecord != null ? updatedRecord.getName() : "UpdatedName1", event2.getName(), "Audit event 2 name mismatch");

        Main.AuditEvent event3 = audits.get(2);
        assertEquals(3L, event3.getSeq(), "Audit event 3 sequence number incorrect");
        assertEquals(Main.EventType.DELETE, event3.getType(), "Audit event 3 type mismatch");
        assertEquals(secondRecord.getId(), event3.getRecordId(), "Audit event 3 record ID mismatch");
        assertEquals(secondRecord.getCode(), event3.getCode(), "Audit event 3 code mismatch");
        assertEquals(secondRecord.getName(), event3.getName(), "Audit event 3 name mismatch");
    }
}