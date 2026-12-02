import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Locale;

class MainTest {

    @Test
    void test_main_prints_ok() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        Main.main(new String[]{});
        assertEquals("p10_crud_system_java OK\n", outputStream.toString());
        System.setOut(System.out); // Reset to standard output
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());
        assertEquals(1L, result1.getValue().getId());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Read by ID
        Main.Result<Main.Record> resultReadById1 = store.readById(record1.getId());
        assertTrue(resultReadById1.isOk());
        assertEquals(record1, resultReadById1.getValue());

        Main.Result<Main.Record> resultReadByIdFail = store.readById(record2.getId() + 1);
        assertFalse(resultReadByIdFail.isOk());
        assertEquals("not_found", resultReadByIdFail.getError());

        // Read by Code
        Main.Result<Main.Record> resultReadByCode1 = store.readByCode("CODE1");
        assertTrue(resultReadByCode1.isOk());
        assertEquals(record1, resultReadByCode1.getValue());

        Main.Result<Main.Record> resultReadByCodeFail = store.readByCode("CODE3");
        assertFalse(resultReadByCodeFail.isOk());
        assertEquals("not_found", resultReadByCodeFail.getError());

        // Update
        Main.Result<Main.Record> resultUpdate1 = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(resultUpdate1.isOk());
        Main.Record updatedRecord1 = resultUpdate1.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete
        Main.Result<Boolean> resultDelete2 = store.delete(record2.getId());
        assertTrue(resultDelete2.isOk());
        assertTrue(resultDelete2.getValue());

        Main.Result<Main.Record> resultReadByIdPostDelete = store.readById(record2.getId());
        assertFalse(resultReadByIdPostDelete.isOk());
        assertEquals("not_found", resultReadByIdPostDelete.getError());

        // List
        Main.Page<Main.Record> pageResultAll = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, pageResultAll.getTotal());
        assertEquals(1, pageResultAll.getItems().size());
        assertEquals(record1.getId(), pageResultAll.getItems().get(0).getId());

        Main.Page<Main.Record> pageResultQueryCode = store.list("CODE1", 0, Integer.MAX_VALUE);
        assertEquals(1, pageResultQueryCode.getTotal());
        assertEquals(1, pageResultQueryCode.getItems().size());

        Main.Page<Main.Record> pageResultQueryName = store.list("UpdatedName1", 0, Integer.MAX_VALUE);
        assertEquals(1, pageResultQueryName.getTotal());
        assertEquals(1, pageResultQueryName.getItems().size());

        Main.Page<Main.Record> pageResultPagination = store.list("", 0, 1);
        assertEquals(1, pageResultPagination.getTotal());
        assertEquals(1, pageResultPagination.getItems().size());

        Main.Page<Main.Record> pageResultOutRange = store.list("", Integer.MAX_VALUE, Integer.MAX_VALUE);
        assertEquals(1, pageResultOutRange.getTotal());
        assertEquals(0, pageResultOutRange.getItems().size());

        // Audit
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        Main.AuditEvent auditCreate1 = audits.get(0);
        assertEquals(1L, auditCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(record1.getId(), auditCreate1.getRecordId());
        assertEquals(record1.getCode(), auditCreate1.getCode());
        assertEquals(record1.getName(), auditCreate1.getName());

        Main.AuditEvent auditUpdate1 = audits.get(1);
        assertEquals(2L, auditUpdate1.getSeq());
        assertEquals(Main.EventType.UPDATE, auditUpdate1.getType());
        assertEquals(record1.getId(), auditUpdate1.getRecordId());
        assertEquals(record1.getCode(), auditUpdate1.getCode());
        assertEquals(record1.getName().toUpperCase(Locale.ROOT), "NAME1"); // Name before update

        Main.AuditEvent auditDelete2 = audits.get(2);
        assertEquals(3L, auditDelete2.getSeq());
        assertEquals(Main.EventType.DELETE, auditDelete2.getType());
        assertEquals(record2.getId(), auditDelete2.getRecordId());
        assertEquals(record2.getCode(), auditDelete2.getCode());
        assertEquals(record2.getName().toUpperCase(Locale.ROOT), "NAME2"); // Name before delete
    }
}