import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Arrange & Act & Assert
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        Main.main(new String[]{});

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
        System.setOut(System.out); // Reset to standard output
    }

    @Test
    public void test_duplicate_rejection() {
        // Arrange
        Main.Store store = new Main.Store();

        // Act & Assert - Create "ABC" should succeed
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Act & Assert - Create "abc" (duplicate of "ABC") should fail
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Arrange
        Main.Store store = new Main.Store();

        // Act & Assert - Create records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "First Record");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();
        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Second Record");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Act & Assert - Read by Id and Code
        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        assertEquals(record1, resultReadById.getValue());
        
        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE1");
        assertTrue(resultReadByCode.isOk());
        assertEquals(record1, resultReadByCode.getValue());

        // Act & Assert - Update name
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(resultUpdate.isOk());
        Main.Record updatedRecord1 = resultUpdate.getValue();
        assertEquals("Updated First Record", updatedRecord1.getName());
        
        // Act & Assert - Delete record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());

        // Act & Assert - List all records
        Main.Page<Main.Record> page = store.list("", 0, 100);
        assertEquals(1, page.getTotal());
        assertEquals(1, page.getItems().size());
        assertEquals(updatedRecord1, page.getItems().get(0));

        // Act & Assert - Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        
        Main.AuditEvent auditCreate1 = auditEvents.get(0);
        Main.AuditEvent auditCreate2 = auditEvents.get(1);
        Main.AuditEvent auditUpdate = auditEvents.get(2);
        Main.AuditEvent auditDelete = auditEvents.get(3);

        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(1, auditCreate1.getSeq());
        assertEquals(record1.getId(), auditCreate1.getRecordId());
        assertEquals("CODE1", auditCreate1.getCode());
        assertEquals("First Record", auditCreate1.getName());
        
        assertEquals(Main.EventType.CREATE, auditCreate2.getType());
        assertEquals(2, auditCreate2.getSeq());
        assertEquals(record2.getId(), auditCreate2.getRecordId());
        assertEquals("CODE2", auditCreate2.getCode());
        assertEquals("Second Record", auditCreate2.getName());
        
        assertEquals(Main.EventType.UPDATE, auditUpdate.getType());
        assertEquals(3, auditUpdate.getSeq());
        assertEquals(updatedRecord1.getId(), auditUpdate.getRecordId());
        assertEquals("CODE1", auditUpdate.getCode());
        assertEquals("Updated First Record", auditUpdate.getName());
        
        assertEquals(Main.EventType.DELETE, auditDelete.getType());
        assertEquals(4, auditDelete.getSeq());
        assertEquals(record2.getId(), auditDelete.getRecordId());
        assertEquals("CODE2", auditDelete.getCode());
        assertEquals("Second Record", auditDelete.getName());
    }
}