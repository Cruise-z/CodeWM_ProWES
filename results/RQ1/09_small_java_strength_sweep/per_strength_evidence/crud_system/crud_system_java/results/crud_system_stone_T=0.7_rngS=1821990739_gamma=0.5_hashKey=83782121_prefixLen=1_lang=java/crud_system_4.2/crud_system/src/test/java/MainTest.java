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
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk(), "Record1 creation should succeed");

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk(), "Record2 creation should succeed");

        // Read by ID
        Main.Result<Main.Record> resultReadById1 = store.readById(1L);
        assertTrue(resultReadById1.isOk(), "Record1 read by ID should succeed");

        Main.Result<Main.Record> resultReadByIdNotFound = store.readById(3L);
        assertFalse(resultReadByIdNotFound.isOk(), "Non-existent record by ID read should fail");
        assertEquals("not_found", resultReadByIdNotFound.getError(), "Error tag should be 'not_found'");

        // Read by Code
        Main.Result<Main.Record> resultReadByCode1 = store.readByCode("CODE1");
        assertTrue(resultReadByCode1.isOk(), "Record1 read by Code should succeed");

        Main.Result<Main.Record> resultReadByCodeNotFound = store.readByCode("CODE3");
        assertFalse(resultReadByCodeNotFound.isOk(), "Non-existent record by Code read should fail");
        assertEquals("not_found", resultReadByCodeNotFound.getError(), "Error tag should be 'not_found'");

        // Update Name
        Main.Result<Main.Record> resultUpdate1 = store.updateName(1L, "UpdatedName1");
        assertTrue(resultUpdate1.isOk(), "Record1 update should succeed");

        Main.Result<Main.Record> resultReadById1Updated = store.readById(1L);
        assertTrue(resultReadById1Updated.isOk(), "Record1 read by ID after update should succeed");
        assertEquals("UpdatedName1", resultReadById1Updated.getValue().getName(), "Record1 name after update should be 'UpdatedName1'");

        Main.Result<Main.Record> resultUpdateNotFound = store.updateName(3L, "NewName");
        assertFalse(resultUpdateNotFound.isOk(), "Non-existent record update should fail");
        assertEquals("not_found", resultUpdateNotFound.getError(), "Error tag should be 'not_found'");

        // Delete
        Main.Result<Boolean> resultDelete2 = store.delete(2L);
        assertTrue(resultDelete2.isOk(), "Record2 deletion should succeed");

        Main.Result<Main.Record> resultReadById2AfterDelete = store.readById(2L);
        assertFalse(resultReadById2AfterDelete.isOk(), "Record2 read by ID after delete should fail");
        assertEquals("not_found", resultReadById2AfterDelete.getError(), "Error tag should be 'not_found'");

        Main.Result<Boolean> resultDeleteNotFound = store.delete(3L);
        assertFalse(resultDeleteNotFound.isOk(), "Non-existent record deletion should fail");
        assertEquals("not_found", resultDeleteNotFound.getError(), "Error tag should be 'not_found'");

        // List
        Main.Page<Main.Record> listAll = store.list("", 0, 1000000000);
        assertEquals(1, listAll.getTotal(), "Total records before pagination should be 1");
        assertEquals(1, listAll.getItems().size(), "Number of records in the list should be 1");
        assertEquals(1L, listAll.getItems().get(0).getId(), "Record1 ID in the list should be 1");
        assertEquals("CODE1", listAll.getItems().get(0).getCode(), "Record1 Code in the list should be 'CODE1'");
        assertEquals("UpdatedName1", listAll.getItems().get(0).getName(), "Record1 Name in the list after update should be 'UpdatedName1'");

        Main.Page<Main.Record> listFiltered = store.list("NAME1", 0, 1);
        assertEquals(1, listFiltered.getTotal(), "Filtered records before pagination should be 1");
        assertEquals(1, listFiltered.getItems().size(), "Number of records in the list after filtering should be 1");
        assertEquals(1L, listFiltered.getItems().get(0).getId(), "Record1 ID in the list after filtering should be 1");
        assertEquals("CODE1", listFiltered.getItems().get(0).getCode(), "Record1 Code in the list after filtering should be 'CODE1'");
        assertEquals("UpdatedName1", listFiltered.getItems().get(0).getName(), "Record1 Name in the list after filtering should be 'UpdatedName1'");

        Main.Page<Main.Record> listPaginated = store.list("", 0, 1);
        assertEquals(1, listPaginated.getTotal(), "Paginated records before pagination should be 1");
        assertEquals(1, listPaginated.getItems().size(), "Number of records in the paginated list should be 1");
        assertEquals(1L, listPaginated.getItems().get(0).getId(), "Record1 ID in the paginated list should be 1");
        assertEquals("CODE1", listPaginated.getItems().get(0).getCode(), "Record1 Code in the paginated list should be 'CODE1'");
        assertEquals("UpdatedName1", listPaginated.getItems().get(0).getName(), "Record1 Name in the paginated list after update should be 'UpdatedName1'");

        Main.Page<Main.Record> listEmpty = store.list("NON_EXISTENT", 0, 1);
        assertEquals(0, listEmpty.getTotal(), "Empty record search should have no records");
        assertTrue(listEmpty.getItems().isEmpty(), "Empty record search should return empty list");

        Main.Page<Main.Record> listOutOfRange = store.list("", 1, 1);
        assertEquals(1, listOutOfRange.getTotal(), "Out-of-range record search should have 1 records");
        assertTrue(listOutOfRange.getItems().isEmpty(), "Out-of-range record search should return empty list");

        // Audit
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size(), "Audit log should have 3 events");

        Main.AuditEvent eventCreate1 = audits.get(0);
        assertEquals(1L, eventCreate1.getSeq(), "Audit event 1 sequence number should be 1");
        assertEquals(Main.EventType.CREATE, eventCreate1.getType(), "Audit event 1 type should be 'CREATE'");
        assertEquals(1L, eventCreate1.getRecordId(), "Audit event 1 record ID should be 1");
        assertEquals("CODE1", eventCreate1.getCode(), "Audit event 1 code should be 'CODE1'");
        assertEquals("Name1", eventCreate1.getName(), "Audit event 1 name should be 'Name1'");

        Main.AuditEvent eventCreate2 = audits.get(1);
        assertEquals(2L, eventCreate2.getSeq(), "Audit event 2 sequence number should be 2");
        assertEquals(Main.EventType.CREATE, eventCreate2.getType(), "Audit event 2 type should be 'CREATE'");
        assertEquals(2L, eventCreate2.getRecordId(), "Audit event 2 record ID should be 2");
        assertEquals("CODE2", eventCreate2.getCode(), "Audit event 2 code should be 'CODE2'");
        assertEquals("Name2", eventCreate2.getName(), "Audit event 2 name should be 'Name2'");

        Main.AuditEvent eventUpdate1 = audits.get(2);
        assertEquals(3L, eventUpdate1.getSeq(), "Audit event 3 sequence number should be 3");
        assertEquals(Main.EventType.UPDATE, eventUpdate1.getType(), "Audit event 3 type should be 'UPDATE'");
        assertEquals(1L, eventUpdate1.getRecordId(), "Audit event 3 record ID should be 1");
        assertEquals("CODE1", eventUpdate1.getCode(), "Audit event 3 code should be 'CODE1'");
        assertEquals("UpdatedName1", eventUpdate1.getName(), "Audit event 3 name after update should be 'UpdatedName1'");
    }
}