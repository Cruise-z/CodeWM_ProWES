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

        Main.main(new String[]{});

        // Assert output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());

        // Reset System.out
        System.setOut(originalOut);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // First creation should succeed
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Second creation with duplicate code should fail
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Read by id
        Main.Result<Main.Record> readResultById = store.readById(record1.getId());
        assertTrue(readResultById.isOk());
        assertEquals(record1, readResultById.getValue());

        // Read by code
        Main.Result<Main.Record> readResultByCode = store.readByCode("CODE1");
        assertTrue(readResultByCode.isOk());
        assertEquals(record1, readResultByCode.getValue());

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord = updateResult.getValue();
        assertEquals("Updated First Record", updatedRecord.getName());

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List all records
        Main.Page<Main.Record> page = store.list("", 0, 100);
        assertEquals(1, page.getTotal());
        assertEquals(1, page.getItems().size());
        assertEquals(updatedRecord, page.getItems().get(0));

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        Main.AuditEvent auditCreate1 = auditEvents.get(0);
        assertEquals(1, auditCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(record1.getId(), auditCreate1.getRecordId());
        assertEquals("CODE1", auditCreate1.getCode());
        assertEquals("First Record", auditCreate1.getName());

        Main.AuditEvent auditCreate2 = auditEvents.get(1);
        assertEquals(2, auditCreate2.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate2.getType());
        assertEquals(record2.getId(), auditCreate2.getRecordId());
        assertEquals("CODE2", auditCreate2.getCode());
        assertEquals("Second Record", auditCreate2.getName());

        Main.AuditEvent auditUpdate = auditEvents.get(2);
        assertEquals(3, auditUpdate.getSeq());
        assertEquals(Main.EventType.UPDATE, auditUpdate.getType());
        assertEquals(record1.getId(), auditUpdate.getRecordId());
        assertEquals("CODE1", auditUpdate.getCode());
        assertEquals("Updated First Record", auditUpdate.getName());

        Main.AuditEvent auditDelete = auditEvents.get(3);
        assertEquals(4, auditDelete.getSeq());
        assertEquals(Main.EventType.DELETE, auditDelete.getType());
        assertEquals(record2.getId(), auditDelete.getRecordId());
        assertEquals("CODE2", auditDelete.getCode());
        assertEquals("Second Record", auditDelete.getName());
    }
}