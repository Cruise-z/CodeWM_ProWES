import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture stdout
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        // Call main
        Main.main(new String[0]);

        // Reset stdout
        System.setOut(originalOut);

        // Verify output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());
        assertNull(result1.getError());

        // Try to create duplicate record with different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update first record name
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read first record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(updatedRecord1, readByIdResult.getValue());

        // Read first record by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(updatedRecord1, readByCodeResult.getValue());

        // Read non-existent record by ID
        Main.Result<Main.Record> readByIdNotFoundResult = store.readById(record2.getId());
        assertFalse(readByIdNotFoundResult.isOk());
        assertNull(readByIdNotFoundResult.getValue());
        assertEquals("not_found", readByIdNotFoundResult.getError());

        // Read non-existent record by code
        Main.Result<Main.Record> readByCodeNotFoundResult = store.readByCode("CODE2");
        assertFalse(readByCodeNotFoundResult.isOk());
        assertNull(readByCodeNotFoundResult.getValue());
        assertEquals("not_found", readByCodeNotFoundResult.getError());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(updatedRecord1, listResult.getItems().get(0));

        // List records with query
        Main.Page<Main.Record> listQueryResult = store.list("updatedname1", 0, 10);
        assertEquals(1, listQueryResult.getTotal());
        assertEquals(1, listQueryResult.getItems().size());
        assertEquals(updatedRecord1, listQueryResult.getItems().get(0));

        // List records with invalid query
        Main.Page<Main.Record> listInvalidQueryResult = store.list("nonexistent", 0, 10);
        assertEquals(0, listInvalidQueryResult.getTotal());
        assertEquals(0, listInvalidQueryResult.getItems().size());

        // Check audit events
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent auditEvent1 = auditEvents.get(0);
        assertEquals(1, auditEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent1.getType());
        assertEquals(record1.getId(), auditEvent1.getRecordId());
        assertEquals("CODE1", auditEvent1.getCode());
        assertEquals("Name1", auditEvent1.getName());

        Main.AuditEvent auditEvent2 = auditEvents.get(1);
        assertEquals(2, auditEvent2.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent2.getType());
        assertEquals(record2.getId(), auditEvent2.getRecordId());
        assertEquals("CODE2", auditEvent2.getCode());
        assertEquals("Name2", auditEvent2.getName());

        Main.AuditEvent auditEvent3 = auditEvents.get(2);
        assertEquals(3, auditEvent3.getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvent3.getType());
        assertEquals(record1.getId(), auditEvent3.getRecordId());
        assertEquals("CODE1", auditEvent3.getCode());
        assertEquals("UpdatedName1", auditEvent3.getName());

        // Check audit events after delete
        Main.AuditEvent auditEvent4 = store.audit().get(3);
        assertEquals(4, auditEvent4.getSeq());
        assertEquals(Main.EventType.DELETE, auditEvent4.getType());
        assertEquals(record2.getId(), auditEvent4.getRecordId());
        assertEquals("CODE2", auditEvent4.getCode());
        assertEquals("Name2", auditEvent4.getName());
    }
}