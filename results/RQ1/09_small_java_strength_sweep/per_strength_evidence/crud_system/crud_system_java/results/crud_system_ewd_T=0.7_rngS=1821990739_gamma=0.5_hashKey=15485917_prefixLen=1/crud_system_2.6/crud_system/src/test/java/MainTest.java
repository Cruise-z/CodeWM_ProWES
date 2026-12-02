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

        // Act & Assert - Create "abc" (case-insensitive duplicate) should fail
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

        // Read by id should work
        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        assertEquals("CODE1", resultReadById.getValue().getCode());

        // Read by code should work
        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE1");
        assertTrue(resultReadByCode.isOk());
        assertEquals("CODE1", resultReadByCode.getValue().getCode());

        // Update name
        Main.Result<Main.Record> resultUpdateName = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(resultUpdateName.isOk());
        assertEquals("Updated First Record", resultUpdateName.getValue().getName());

        // Delete second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());

        // List should reflect changes
        Main.Page<Main.Record> page = store.list("", 0, 100);
        assertEquals(1, page.getTotal());
        assertEquals(1, page.getItems().size());
        assertEquals("CODE1", page.getItems().get(0).getCode());
        assertEquals("Updated First Record", page.getItems().get(0).getName());

        // Audit should have correct events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals(record1.getId(), auditEvents.get(1).getRecordId());
        assertEquals(record2.getId(), auditEvents.get(2).getRecordId());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("CODE1", auditEvents.get(1).getCode());
        assertEquals("CODE2", auditEvents.get(2).getCode());
        assertEquals("First Record", auditEvents.get(0).getName());
        assertEquals("Updated First Record", auditEvents.get(1).getName());
        assertEquals("Second Record", auditEvents.get(2).getName());
    }
}