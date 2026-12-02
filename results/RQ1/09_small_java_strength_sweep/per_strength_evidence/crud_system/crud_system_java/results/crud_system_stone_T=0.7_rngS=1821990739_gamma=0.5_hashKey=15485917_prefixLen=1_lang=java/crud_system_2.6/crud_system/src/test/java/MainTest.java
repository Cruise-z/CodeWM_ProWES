import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Arrange
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        // Act
        Main.main(new String[]{});

        // Assert
        assertEquals("p10_crud_system_java OK\n", outputStream.toString());

        // Cleanup
        System.setOut(originalOut);
    }

    @Test
    public void test_duplicate_rejection() {
        // Arrange
        Main.Store store = new Main.Store();

        // Act & Assert
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Arrange
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "First Record");
        assertTrue(resultCreate1.isOk());

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Second Record");
        assertTrue(resultCreate2.isOk());

        Main.Record record1 = resultCreate1.getValue();
        Main.Record record2 = resultCreate2.getValue();

        // Read by Id
        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        assertEquals(record1, resultReadById.getValue());

        // Read by Code
        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE1");
        assertTrue(resultReadByCode.isOk());
        assertEquals(record1, resultReadByCode.getValue());

        // Update name
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(resultUpdate.isOk());
        Main.Record updatedRecord = resultUpdate.getValue();
        assertEquals("Updated First Record", updatedRecord.getName());

        // Delete record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());

        // List all records
        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal());
        assertEquals(updatedRecord, page.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        Main.AuditEvent auditCreate1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(record1.getId(), auditCreate1.getRecordId());
        assertEquals("CODE1", auditCreate1.getCode());

        Main.AuditEvent auditCreate2 = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, auditCreate2.getType());
        assertEquals(record2.getId(), auditCreate2.getRecordId());
        assertEquals("CODE2", auditCreate2.getCode());

        Main.AuditEvent auditUpdate = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, auditUpdate.getType());
        assertEquals(record1.getId(), auditUpdate.getRecordId());
        assertEquals("CODE1", auditUpdate.getCode());

        Main.AuditEvent auditDelete = auditEvents.get(3);
        assertEquals(Main.EventType.DELETE, auditDelete.getType());
        assertEquals(record2.getId(), auditDelete.getRecordId());
        assertEquals("CODE2", auditDelete.getCode());
    }
}