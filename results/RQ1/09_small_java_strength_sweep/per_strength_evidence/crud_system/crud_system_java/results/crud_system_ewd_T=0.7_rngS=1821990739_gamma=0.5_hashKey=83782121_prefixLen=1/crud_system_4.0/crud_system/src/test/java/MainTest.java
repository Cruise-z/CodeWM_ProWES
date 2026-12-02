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
        assertNotNull(resultReadById1, "Failed to retrieve first record by ID after update");
        assertEquals("UpdatedName1", resultReadById1.getName(), "Name update for first record name did not persist");

        Main.Record resultReadByCode1 = store.readByCode("CODE1").getValue();
        assertNotNull(resultReadByCode1, "Failed to retrieve first record by CODE after update");
        assertEquals("UpdatedName1", resultReadByCode1.getName(), "Name update for first record name did not reflect in CODE lookup");

        Main.Record resultReadByIdNotFound = store.readById(firstRecord.getId() + 1).getValue();
        assertNull(resultReadByIdNotFound, "Retrieved non-existent record by ID");

        Main.Record resultReadByCodeNotFound = store.readByCode("NONEXISTENTCODE").getValue();
        assertNull(resultReadByCodeNotFound, "Retrieved non-existent record by CODE");

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk(), "Failed to create second record");

        Main.Record secondRecord = resultCreate2.getValue();
        assertNotNull(secondRecord, "Value missing for second created record");

        Main.Result<Main.Record> resultReadById2 = store.readById(secondRecord.getId()).getValue();
        assertNotNull(resultReadById2, "Failed to retrieve second record by ID after create");

        Main.Record resultReadByCode2 = store.readByCode("CODE2").getValue();
        assertNotNull(resultReadByCode2, "Failed to retrieve second record by CODE after create");

        Main.Result<Main.Record> resultDelete = store.delete(secondRecord.getId());
        assertTrue(resultDelete.isOk(), "Failed to delete second record");

        Main.Record resultReadById3 = store.readById(secondRecord.getId()).getValue();
        assertNull(resultReadById3, "Deleted record still retrievable by ID");

        Main.Record resultReadByCode3 = store.readByCode("CODE2").getValue();
        assertNull(resultReadByCode3, "Deleted record still retrievable by CODE");

        Main.Record resultReadById4 = store.readById(firstRecord.getId()).getValue();
        assertNotNull(resultReadById4, "Deleted wrong record");

        Main.Record resultReadByCode4 = store.readByCode("CODE1").getValue();
        assertNotNull(resultReadByCode4, "Deleted wrong record");

        Main.Page<Main.Record> resultPage = store.list("", 0, 1000000000);
        assertNotNull(resultPage, "Failed to retrieve page");

        assertEquals(1, resultPage.getTotal(), "Unexpected total record count in page");

        assertEquals(1, resultPage.getItems().size(), "Unexpected record count in page item list");

        assertEquals(firstRecord.getId(), resultPage.getItems().get(0).getId(), "Unexpected record ID in page item list");

        assertEquals(firstRecord.getCode(), resultPage.getItems().get(0).getCode(), "Unexpected record code in page item list");

        assertEquals(firstRecord.getName(), resultPage.getItems().get(0).getName(), "Unexpected record name in page item list");

        Main.Page<Main.Record> resultEmptyPage = store.list("NONEXISTENT", 0, 1);
        assertNotNull(resultEmptyPage, "Failed to retrieve empty page");

        assertEquals(0, resultEmptyPage.getTotal(), "Unexpected total record count in empty page");

        assertEquals(0, resultEmptyPage.getItems().size(), "Unexpected record count in empty page item list");

        Main.Page<Main.Record> resultFilteredPage = store.list("updatedname1", 0, 1);
        assertNotNull(resultFilteredPage, "Failed to retrieve filtered page");

        assertEquals(1, resultFilteredPage.getTotal(), "Unexpected total record count in filtered page");

        assertEquals(1, resultFilteredPage.getItems().size(), "Unexpected record count in filtered page item list");

        assertEquals(firstRecord.getId(), resultFilteredPage.getItems().get(0).getId(), "Unexpected record ID in filtered page item list");

        assertEquals(firstRecord.getCode(), resultFilteredPage.getItems().get(0).getCode(), "Unexpected record code in filtered page item list");

        assertEquals(firstRecord.getName(), resultFilteredPage.getItems().get(0).getName(), "Unexpected record name in filtered page item list");

        Main.List<Main.AuditEvent> resultAuditList = store.audit();
        assertNotNull(resultAuditList, "Failed to retrieve audit events");

        assertEquals(3, resultAuditList.size(), "Unexpected total number of audit events");

        Main.AuditEvent event1 = resultAuditList.get(0);

        assertEquals(1L, event1.getSeq(), "Unexpected sequence number in audit event 1");

        assertEquals(Main.EventType.CREATE, event1.getType().type, "Unexpected type in audit event 1");

        assertEquals(firstRecord.getId(), event1.getRecordId(), "Unexpected record ID in audit event 1");

        assertEquals(firstRecord.getCode(), event1.getCode(), "Unexpected record code in audit event 1");

        assertEquals(firstRecord.getName(), event1.getName(), "Unexpected record name in audit event 1");

        Main.AuditEvent event2 = resultAuditList.get(1);

        assertEquals(2L, event2.getSeq(), "Unexpected sequence number in audit event 2");

        assertEquals(Main.EventType.UPDATE, event2.getType().type, "Unexpected type in audit event 2");

        assertEquals(firstRecord.getId(), event2.getRecordId(), "Unexpected record ID in audit event 2");

        assertEquals(firstRecord.getCode(), event2.getCode(), "Unexpected record code in audit event 2");

        assertEquals(updatedRecord.getName(), event2.getName(), "Unexpected record name in audit event 2");

        Main.AuditEvent event3 = resultAuditList.get(2);

        assertEquals(3L, event3.getSeq(), "Unexpected sequence number in audit event 3");

        assertEquals(Main.EventType.DELETE, event3.getType().type, "Unexpected type in audit event 3");

        assertEquals(secondRecord.getId(), event3.getRecordId(), "Unexpected record ID in audit event 3");

        assertEquals(secondRecord.getCode(), event3.getCode(), "Unexpected record code in audit event 3");

        assertEquals(secondRecord.getName(), event3.getName(), "Unexpected record name in audit event 3");

        Main.Result<Main.Record> resultDeleteNotFound = store.delete(secondRecord.getId());
        assertFalse(resultDeleteNotFound.isOk(), "Did not fail on deleting non-existent record");

        assertEquals("not_found", resultDeleteNotFound.getError(), "Error tag for non-existent delete mismatched");
    }
}

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;