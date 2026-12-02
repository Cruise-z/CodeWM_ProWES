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

        // Assert that the output is exactly "p10_crud_system_java OK\n"
        assertEquals("p10_crud_system_java OK\n", outContent.toString());

        // Reset System.out
        System.setOut(System.out);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // First create should succeed
        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());

        // Second create with duplicate code should fail
        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Record");
        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");

        assertTrue(firstCreateResult.isOk());
        assertTrue(secondCreateResult.isOk());

        Main.Record firstRecord = firstCreateResult.getValue();
        Main.Record secondRecord = secondCreateResult.getValue();

        // Read by id should work
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(firstRecord, readByIdResult.getValue());

        // Read by code should work
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(firstRecord, readByCodeResult.getValue());

        // Update the name of the first record
        Main.Result<Main.Record> updateNameResult = store.updateName(firstRecord.getId(), "Updated First Record");
        assertTrue(updateNameResult.isOk());
        Main.Record updatedRecord = updateNameResult.getValue();
        assertEquals("Updated First Record", updatedRecord.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // List all records
        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal());
        List<Main.Record> items = page.getItems();
        assertEquals(1, items.size());
        assertEquals(updatedRecord, items.get(0));

        // Check audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        Main.AuditEvent firstCreateAudit = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, firstCreateAudit.getType());
        assertEquals(1, firstCreateAudit.getSeq());
        assertEquals(firstRecord.getId(), firstCreateAudit.getRecordId());
        assertEquals("CODE1", firstCreateAudit.getCode());
        assertEquals("First Record", firstCreateAudit.getName());

        Main.AuditEvent secondCreateAudit = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, secondCreateAudit.getType());
        assertEquals(2, secondCreateAudit.getSeq());
        assertEquals(secondRecord.getId(), secondCreateAudit.getRecordId());
        assertEquals("CODE2", secondCreateAudit.getCode());
        assertEquals("Second Record", secondCreateAudit.getName());

        Main.AuditEvent updateAudit = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, updateAudit.getType());
        assertEquals(3, updateAudit.getSeq());
        assertEquals(firstRecord.getId(), updateAudit.getRecordId());
        assertEquals("CODE1", updateAudit.getCode());
        assertEquals("Updated First Record", updateAudit.getName());

        Main.AuditEvent deleteAudit = auditEvents.get(3);
        assertEquals(Main.EventType.DELETE, deleteAudit.getType());
        assertEquals(4, deleteAudit.getSeq());
        assertEquals(secondRecord.getId(), deleteAudit.getRecordId());
        assertEquals("CODE2", deleteAudit.getCode());
        assertEquals("Second Record", deleteAudit.getName());
    }
}