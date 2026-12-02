import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        var outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[]{});

        // Assert that the output is exactly as expected
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
        
        // Reset System.out
        System.setOut(System.out);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());

        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Record");
        assertTrue(firstCreateResult.isOk());
        Main.Record firstRecord = firstCreateResult.getValue();

        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");
        assertTrue(secondCreateResult.isOk());
        Main.Record secondRecord = secondCreateResult.getValue();

        // Read by ID and Code
        Main.Result<Main.Record> readFirstById = store.readById(firstRecord.getId());
        assertTrue(readFirstById.isOk());
        assertEquals(firstRecord.getId(), readFirstById.getValue().getId());

        Main.Result<Main.Record> readFirstByCode = store.readByCode("CODE1");
        assertTrue(readFirstByCode.isOk());
        assertEquals(firstRecord.getId(), readFirstByCode.getValue().getId());

        // Update the first record's name
        Main.Result<Main.Record> updateNameResult = store.updateName(firstRecord.getId(), "Updated First Record");
        assertTrue(updateNameResult.isOk());
        assertEquals("Updated First Record", updateNameResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 100);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("CODE1", items.get(0).getCode());
        assertEquals("Updated First Record", items.get(0).getName());

        // Check audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        Main.AuditEvent firstCreateAudit = auditEvents.get(0);
        assertEquals(1, firstCreateAudit.getSeq());
        assertEquals(Main.EventType.CREATE, firstCreateAudit.getType());
        assertEquals(firstRecord.getId(), firstCreateAudit.getRecordId());
        assertEquals("CODE1", firstCreateAudit.getCode());
        assertEquals("First Record", firstCreateAudit.getName());

        Main.AuditEvent secondCreateAudit = auditEvents.get(1);
        assertEquals(2, secondCreateAudit.getSeq());
        assertEquals(Main.EventType.CREATE, secondCreateAudit.getType());
        assertEquals(secondRecord.getId(), secondCreateAudit.getRecordId());
        assertEquals("CODE2", secondCreateAudit.getCode());
        assertEquals("Second Record", secondCreateAudit.getName());

        Main.AuditEvent updateAudit = auditEvents.get(2);
        assertEquals(3, updateAudit.getSeq());
        assertEquals(Main.EventType.UPDATE, updateAudit.getType());
        assertEquals(firstRecord.getId(), updateAudit.getRecordId());
        assertEquals("CODE1", updateAudit.getCode());
        assertEquals("Updated First Record", updateAudit.getName());

        Main.AuditEvent deleteAudit = auditEvents.get(3);
        assertEquals(4, deleteAudit.getSeq());
        assertEquals(Main.EventType.DELETE, deleteAudit.getType());
        assertEquals(secondRecord.getId(), deleteAudit.getRecordId());
        assertEquals("CODE2", deleteAudit.getCode());
        assertEquals("Second Record", deleteAudit.getName());
    }
}