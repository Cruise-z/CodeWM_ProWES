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

        // Call Main.main
        Main.main(new String[]{});

        // Reset System.out to original
        System.setOut(originalOut);

        // Assert output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create second record with code "abc" (should be rejected as duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("code2", "Name2");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk());
        Main.Record updatedRecord1 = resultUpdate.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        // Read by ID to verify update
        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        Main.Record readRecordById = resultReadById.getValue();
        assertEquals(updatedRecord1.getId(), readRecordById.getId());
        assertEquals(updatedRecord1.getCode(), readRecordById.getCode());
        assertEquals(updatedRecord1.getName(), readRecordById.getName());

        // Read by Code to verify update
        Main.Result<Main.Record> resultReadByCode = store.readByCode("code1");
        assertTrue(resultReadByCode.isOk());
        Main.Record readRecordByCode = resultReadByCode.getValue();
        assertEquals(updatedRecord1.getId(), readRecordByCode.getId());
        assertEquals(updatedRecord1.getCode(), readRecordByCode.getCode());
        assertEquals(updatedRecord1.getName(), readRecordByCode.getName());

        // List all records to verify update and deletion
        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal());
        List<Main.Record> items = page.getItems();
        assertEquals(1, items.size());
        assertEquals(updatedRecord1.getId(), items.get(0).getId());
        assertEquals(updatedRecord1.getCode(), items.get(0).getCode());
        assertEquals(updatedRecord1.getName(), items.get(0).getName());

        // Verify audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent audit1 = auditEvents.get(0);
        assertEquals(1L, audit1.getSeq());
        assertEquals(Main.EventType.CREATE, audit1.getType());
        assertEquals(record1.getId(), audit1.getRecordId());
        assertEquals(record1.getCode(), audit1.getCode());
        assertEquals(record1.getName(), audit1.getName());

        Main.AuditEvent audit2 = auditEvents.get(1);
        assertEquals(2L, audit2.getSeq());
        assertEquals(Main.EventType.UPDATE, audit2.getType());
        assertEquals(updatedRecord1.getId(), audit2.getRecordId());
        assertEquals(updatedRecord1.getCode(), audit2.getCode());
        assertEquals(updatedRecord1.getName(), audit2.getName());

        Main.AuditEvent audit3 = auditEvents.get(2);
        assertEquals(3L, audit3.getSeq());
        assertEquals(Main.EventType.DELETE, audit3.getType());
        assertEquals(record2.getId(), audit3.getRecordId());
        assertEquals(record2.getCode(), audit3.getCode());
        assertEquals(record2.getName(), audit3.getName());
    }
}