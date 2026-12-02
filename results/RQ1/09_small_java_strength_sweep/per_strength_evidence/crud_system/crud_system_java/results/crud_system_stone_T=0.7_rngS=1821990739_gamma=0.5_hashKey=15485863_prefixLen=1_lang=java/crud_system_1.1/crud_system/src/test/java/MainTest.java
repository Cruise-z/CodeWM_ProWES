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
        assertNotNull(result1.getValue());

        // Attempt to create duplicate record
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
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

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read updated record by id
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(updatedRecord1, readByIdResult.getValue());

        // Read deleted record by id
        Main.Result<Main.Record> readDeletedByIdResult = store.readById(record2.getId());
        assertFalse(readDeletedByIdResult.isOk());
        assertEquals("not_found", readDeletedByIdResult.getError());

        // Read deleted record by code
        Main.Result<Main.Record> readDeletedByCodeResult = store.readByCode("CODE2");
        assertFalse(readDeletedByCodeResult.isOk());
        assertEquals("not_found", readDeletedByCodeResult.getError());

        // List all records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(updatedRecord1, listResult.getItems().get(0));

        // Audit log verification
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent audit1 = auditEvents.get(0);
        assertEquals(1, audit1.getSeq());
        assertEquals(Main.EventType.CREATE, audit1.getType());
        assertEquals(record1.getId(), audit1.getRecordId());
        assertEquals("CODE1", audit1.getCode());
        assertEquals("Name1", audit1.getName());

        Main.AuditEvent audit2 = auditEvents.get(1);
        assertEquals(2, audit2.getSeq());
        assertEquals(Main.EventType.CREATE, audit2.getType());
        assertEquals(record2.getId(), audit2.getRecordId());
        assertEquals("CODE2", audit2.getCode());
        assertEquals("Name2", audit2.getName());

        Main.AuditEvent audit3 = auditEvents.get(2);
        assertEquals(3, audit3.getSeq());
        assertEquals(Main.EventType.UPDATE, audit3.getType());
        assertEquals(updatedRecord1.getId(), audit3.getRecordId());
        assertEquals("CODE1", audit3.getCode());
        assertEquals("UpdatedName1", audit3.getName());

        // Additional delete event check
        Main.AuditEvent audit4 = new Main.AuditEvent(4, Main.EventType.DELETE, record2.getId(), "CODE2", "Name2");
        Main.Result<Boolean> deleteResult2 = store.delete(record2.getId());
        assertTrue(deleteResult2.isOk());
        assertTrue(deleteResult2.getValue());

        List<Main.AuditEvent> auditEvents2 = store.audit();
        assertEquals(4, auditEvents2.size());
        assertEquals(audit4, auditEvents2.get(3));
    }
}