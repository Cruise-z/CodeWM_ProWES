import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call main method
        Main.main(new String[]{});

        // Reset System.out to original
        System.setOut(originalOut);

        // Assert output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Try to create duplicate record with different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read first record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("Updated First Record", readByIdResult.getValue().getName());

        // Read first record by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals("Updated First Record", readByCodeResult.getValue().getName());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Audit log check
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Check first audit event
        Main.AuditEvent auditEvent1 = auditEvents.get(0);
        assertEquals(1, auditEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent1.getType());
        assertEquals(record1.getId(), auditEvent1.getRecordId());
        assertEquals("CODE1", auditEvent1.getCode());
        assertEquals("First Record", auditEvent1.getName());

        // Check second audit event
        Main.AuditEvent auditEvent2 = auditEvents.get(1);
        assertEquals(2, auditEvent2.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent2.getType());
        assertEquals(record2.getId(), auditEvent2.getRecordId());
        assertEquals("CODE2", auditEvent2.getCode());
        assertEquals("Second Record", auditEvent2.getName());

        // Check third audit event
        Main.AuditEvent auditEvent3 = auditEvents.get(2);
        assertEquals(3, auditEvent3.getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvent3.getType());
        assertEquals(record1.getId(), auditEvent3.getRecordId());
        assertEquals("CODE1", auditEvent3.getCode());
        assertEquals("Updated First Record", auditEvent3.getName());

        // Check fourth audit event (delete)
        Main.Result<Main.Record> createResult3 = store.create("CODE3", "Third Record");
        assertTrue(createResult3.isOk());
        Main.Record record3 = createResult3.getValue();

        Main.Result<Boolean> deleteResult2 = store.delete(record3.getId());
        assertTrue(deleteResult2.isOk());
        assertTrue(deleteResult2.getValue());

        List<Main.AuditEvent> auditEventsAfterDelete = store.audit();
        assertEquals(4, auditEventsAfterDelete.size());

        Main.AuditEvent auditEvent4 = auditEventsAfterDelete.get(3);
        assertEquals(4, auditEvent4.getSeq());
        assertEquals(Main.EventType.DELETE, auditEvent4.getType());
        assertEquals(record3.getId(), auditEvent4.getRecordId());
        assertEquals("CODE3", auditEvent4.getCode());
        assertEquals("Third Record", auditEvent4.getName());
    }
}