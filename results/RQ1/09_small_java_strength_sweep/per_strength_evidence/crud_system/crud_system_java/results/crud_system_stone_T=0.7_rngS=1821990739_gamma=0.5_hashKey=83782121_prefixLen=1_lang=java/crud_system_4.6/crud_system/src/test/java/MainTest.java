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
        assertTrue(result1.isOk(), "Expected first create to be successful");

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk(), "Expected second create with same code to be a duplicate rejection");
        assertEquals("duplicate", result2.getError(), "Expected error message to be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        final Main.Store store = new Main.Store();

        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk(), "Expected first create to be successful");

        Main.Result<Main.Record> resultReadById = store.readById(1L);
        assertTrue(resultReadById.isOk(), "Expected read by ID to be successful");

        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE1");
        assertTrue(resultReadByCode.isOk(), "Expected read by code to be successful");

        Main.Result<Main.Record> resultUpdate = store.updateName(1L, "UpdatedName1");
        assertTrue(resultUpdate.isOk(), "Expected update name to be successful");

        Main.Result<Main.Record> resultReadByIdAgain = store.readById(1L);
        assertTrue(resultReadByIdAgain.isOk(), "Expected updated record to be retrieved successfully");
        assertEquals("UpdatedName1", resultReadByIdAgain.getValue().getName());

        Main.Result<Main.Record> resultReadByCodeAgain = store.readByCode("CODE1");
        assertTrue(resultReadByCodeAgain.isOk(), "Expected updated record to be retrieved successfully");
        assertEquals("UpdatedName1", resultReadByCodeAgain.getValue().getName());

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk(), "Expected second create to be successful");

        Main.Result<Main.Record> resultReadByIdNonExisting = store.readById(3L);
        assertFalse(resultReadByIdNonExisting.isOk(), "Expected non-existent id read to be a not_found error");
        assertEquals("not_found", resultReadByIdNonExisting.getError());

        Main.Result<Main.Record> resultReadByCodeNonExisting = store.readByCode("CODE3");
        assertFalse(resultReadByCodeNonExisting.isOk(), "Expected non-existent code read to be a not_found error");
        assertEquals("not_found", resultReadByCodeNonExisting.getError());

        Main.Result<Main.Record> resultDelete = store.delete(2L);
        assertTrue(resultDelete.isOk(), "Expected successful deletion of second item");

        Main.Result<Main.Record> resultReadByIdAfterDelete = store.readById(2L);
        assertFalse(resultReadByIdAfterDelete.isOk(), "Expected deleted item read to be a not_found error");
        assertEquals("not_found", resultReadByIdAfterDelete.getError());

        Main.Result<Main.Record> resultReadByCodeAfterDelete = store.readByCode("CODE2");
        assertFalse(resultReadByCodeAfterDelete.isOk(), "Expected deleted item read to be a not_found error");
        assertEquals("not_found", resultReadByCodeAfterDelete.getError());

        Main.Page<Main.Record> listAll = store.list("", 0, 1000000000);
        assertEquals(1, listAll.getTotal());
        assertEquals(1L, listAll.getItems().get(0).getId());

        Main.Page<Main.Record> listByName = store.list("updated", 0, 1);
        assertEquals(1, listByName.getTotal());
        assertEquals(1L, listByName.getItems().get(0).getId());

        Main.Page<Main.Record> listByCode = store.list("code1", 0, 1);
        assertEquals(1, listByCode.getTotal());
        assertEquals(1L, listByCode.getItems().get(0).getId());

        Main.Page<Main.Record> listEmpty = store.list("non_existent_query", 0, 1);
        assertEquals(0, listEmpty.getTotal());

        Main.List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        Main.AuditEvent event1 = audits.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(1L, event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("Name1", event1.getName());

        Main.AuditEvent event2 = audits.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(1L, event2.getRecordId());
        assertEquals("CODE1", event2.getCode());
        assertEquals("UpdatedName1", event2.getName());

        Main.AuditEvent event3 = audits.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(2L, event3.getRecordId());
        assertEquals("CODE2", event3.getCode());
        assertEquals("Name2", event3.getName());
    }
}