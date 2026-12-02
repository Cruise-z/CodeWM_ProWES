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

        // Reset the standard output
        System.setOut(System.out);

        assertEquals(expectedOutput, outContent.toString());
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
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Read by ID
        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        assertEquals(record1, resultReadById.getValue());

        // Read by Code
        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE1");
        assertTrue(resultReadByCode.isOk());
        assertEquals(record1, resultReadByCode.getValue());

        // Update name
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk());
        Main.Record updatedRecord1 = resultUpdate.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        // List records
        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal());
        assertEquals(updatedRecord1, page.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        Main.AuditEvent auditCreate1 = audits.get(0);
        assertEquals(1L, auditCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(record1.getId(), auditCreate1.getRecordId());
        assertEquals("CODE1", auditCreate1.getCode());
        assertEquals("Name1", auditCreate1.getName());

        Main.AuditEvent auditUpdate1 = audits.get(1);
        assertEquals(2L, auditUpdate1.getSeq());
        assertEquals(Main.EventType.UPDATE, auditUpdate1.getType());
        assertEquals(record1.getId(), auditUpdate1.getRecordId());
        assertEquals("CODE1", auditUpdate1.getCode());
        assertEquals("UpdatedName1", auditUpdate1.getName());

        Main.AuditEvent auditDelete2 = audits.get(2);
        assertEquals(3L, auditDelete2.getSeq());
        assertEquals(Main.EventType.DELETE, auditDelete2.getType());
        assertEquals(record2.getId(), auditDelete2.getRecordId());
        assertEquals("CODE2", auditDelete2.getCode());
        assertEquals("Name2", auditDelete2.getName());
    }
}