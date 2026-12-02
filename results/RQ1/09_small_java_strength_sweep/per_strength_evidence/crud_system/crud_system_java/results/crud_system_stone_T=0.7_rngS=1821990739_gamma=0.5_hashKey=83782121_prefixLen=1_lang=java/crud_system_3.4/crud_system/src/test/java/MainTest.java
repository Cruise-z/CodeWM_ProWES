import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final String expectedOutput = "p10_crud_system_java OK\n";
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[0]);

        assertEquals(expectedOutput, outContent.toString());
        System.setOut(System.out); // Reset to normal
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
        assertNull(result2.getValue());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        assertEquals(record1, resultReadById.getValue());

        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE1");
        assertTrue(resultReadByCode.isOk());
        assertEquals(record1, resultReadByCode.getValue());

        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk());
        assertEquals("UpdatedName1", resultUpdate.getValue().getName());

        Main.Result<Main.Record> resultReadByIdAfterUpdate = store.readById(record1.getId());
        assertTrue(resultReadByIdAfterUpdate.isOk());
        assertEquals("UpdatedName1", resultReadByIdAfterUpdate.getValue().getName());

        Main.Result<Main.Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        Main.Result<Main.Record> resultReadByIdAfterDelete = store.readById(record2.getId());
        assertFalse(resultReadByIdAfterDelete.isOk());
        assertEquals("not_found", resultReadByIdAfterDelete.getError());
        assertNull(resultReadByIdAfterDelete.getValue());

        Main.Page<Main.Record> listAll = store.list("", 0, 100);
        assertEquals(1, listAll.getTotal());
        assertEquals(1, listAll.getItems().size());

        Main.List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        Main.AuditEvent auditCreate1 = audits.get(0);
        assertEquals(1, auditCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(record1.getId(), auditCreate1.getRecordId());
        assertEquals(record1.getCode(), auditCreate1.getCode());
        assertEquals(record1.getName(), auditCreate1.getName());

        Main.AuditEvent auditUpdate1 = audits.get(1);
        assertEquals(2, auditUpdate1.getSeq());
        assertEquals(Main.EventType.UPDATE, auditUpdate1.getType());
        assertEquals(record1.getId(), auditUpdate1.getRecordId());
        assertEquals(record1.getCode(), auditUpdate1.getCode());
        assertEquals("UpdatedName1", auditUpdate1.getName());

        Main.AuditEvent auditDelete2 = audits.get(2);
        assertEquals(3, auditDelete2.getSeq());
        assertEquals(Main.EventType.DELETE, auditDelete2.getType());
        assertEquals(record2.getId(), auditDelete2.getRecordId());
        assertEquals(record2.getCode(), auditDelete2.getCode());
        assertEquals(record2.getName(), auditDelete2.getName());
    }
}