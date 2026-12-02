import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[]{});

        // Reset System.out to normal
        System.setOut(System.out);

        // Verify output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNull(result1.getError());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Update name of first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk());
        Main.Record updatedRecord1 = resultUpdate.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        // Read updated record by ID
        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        assertEquals("UpdatedName1", resultReadById.getValue().getName());

        // Read deleted record by ID
        Main.Result<Main.Record> resultReadByIdDeleted = store.readById(record2.getId());
        assertFalse(resultReadByIdDeleted.isOk());
        assertEquals("not_found", resultReadByIdDeleted.getError());

        // Read updated record by code
        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE1");
        assertTrue(resultReadByCode.isOk());
        assertEquals("UpdatedName1", resultReadByCode.getValue().getName());

        // List all records with empty query
        Main.Page<Main.Record> page = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, page.getTotal());
        assertEquals(1, page.getItems().size());
        assertEquals("UpdatedName1", page.getItems().get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        Main.AuditEvent auditCreate1 = audits.get(0);
        assertEquals(1, auditCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(record1.getId(), auditCreate1.getRecordId());
        assertEquals("CODE1", auditCreate1.getCode());
        assertEquals("Name1", auditCreate1.getName());

        Main.AuditEvent auditCreate2 = audits.get(1);
        assertEquals(2, auditCreate2.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate2.getType());
        assertEquals(record2.getId(), auditCreate2.getRecordId());
        assertEquals("CODE2", auditCreate2.getCode());
        assertEquals("Name2", auditCreate2.getName());

        Main.AuditEvent auditUpdate = audits.get(2);
        assertEquals(3, auditUpdate.getSeq());
        assertEquals(Main.EventType.UPDATE, auditUpdate.getType());
        assertEquals(record1.getId(), auditUpdate.getRecordId());
        assertEquals("CODE1", auditUpdate.getCode());
        assertEquals("UpdatedName1", auditUpdate.getName());
    }
}