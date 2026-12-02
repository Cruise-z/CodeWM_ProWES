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
        assertEquals("UpdatedName1", resultUpdate.getValue().getName());

        // Delete record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        // List records
        Main.Page<Main.Record> pageResult = store.list("", 0, 10);
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getItems().size());
        assertEquals(record1.getId(), pageResult.getItems().get(0).getId());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("Name1", auditEvents.get(0).getName());

        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(record2.getId(), auditEvents.get(1).getRecordId());
        assertEquals("CODE2", auditEvents.get(1).getCode());
        assertEquals("Name2", auditEvents.get(1).getName());

        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(record1.getId(), auditEvents.get(2).getRecordId());
        assertEquals("CODE1", auditEvents.get(2).getCode());
        assertEquals("Name1", auditEvents.get(2).getName()); // previous name

        assertEquals(3, auditEvents.get(2).getSeq());
    }
}