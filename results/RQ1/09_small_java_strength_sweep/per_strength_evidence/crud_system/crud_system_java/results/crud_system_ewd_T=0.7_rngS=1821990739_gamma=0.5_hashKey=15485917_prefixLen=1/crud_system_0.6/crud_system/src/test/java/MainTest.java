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

        // Assert that the correct message is printed
        assertEquals("p10_crud_system_java OK\n", outContent.toString());

        // Reset System.out
        System.setOut(System.out);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create second record with code "abc" (duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "First Record");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();
        assertNotNull(record1);

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Second Record");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();
        assertNotNull(record2);

        // Update the name of the first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(resultUpdate.isOk());
        Main.Record updatedRecord1 = resultUpdate.getValue();
        assertNotNull(updatedRecord1);
        assertEquals("Updated First Record", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertEquals(Boolean.TRUE, resultDelete.getValue());

        // Read the updated first record by ID
        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        Main.Record readRecordById = resultReadById.getValue();
        assertNotNull(readRecordById);
        assertEquals("Updated First Record", readRecordById.getName());

        // Read the deleted second record by ID
        Main.Result<Main.Record> resultReadDeletedById = store.readById(record2.getId());
        assertFalse(resultReadDeletedById.isOk());
        assertEquals("not_found", resultReadDeletedById.getError());

        // Read the first record by code
        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE1");
        assertTrue(resultReadByCode.isOk());
        Main.Record readRecordByCode = resultReadByCode.getValue();
        assertNotNull(readRecordByCode);
        assertEquals("Updated First Record", readRecordByCode.getName());

        // List all records with pagination
        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal());
        assertEquals(1, page.getItems().size());
        assertEquals("CODE1", page.getItems().get(0).getCode());
        assertEquals("Updated First Record", page.getItems().get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify CREATE event for the first record
        Main.AuditEvent auditCreate1 = auditEvents.get(0);
        assertEquals(1, auditCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(record1.getId(), auditCreate1.getRecordId());
        assertEquals("CODE1", auditCreate1.getCode());
        assertEquals("First Record", auditCreate1.getName());

        // Verify CREATE event for the second record
        Main.AuditEvent auditCreate2 = auditEvents.get(1);
        assertEquals(2, auditCreate2.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate2.getType());
        assertEquals(record2.getId(), auditCreate2.getRecordId());
        assertEquals("CODE2", auditCreate2.getCode());
        assertEquals("Second Record", auditCreate2.getName());

        // Verify DELETE event for the second record
        Main.AuditEvent auditDelete = auditEvents.get(2);
        assertEquals(3, auditDelete.getSeq());
        assertEquals(Main.EventType.DELETE, auditDelete.getType());
        assertEquals(record2.getId(), auditDelete.getRecordId());
        assertEquals("CODE2", auditDelete.getCode());
        assertEquals("Second Record", auditDelete.getName());
    }
}