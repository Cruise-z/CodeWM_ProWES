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
        Main.Result<Main.Record> resultCreate1 = store.create("ABC", "First");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("DEF", "Second");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedFirst");
        assertTrue(resultUpdate.isOk());
        assertEquals("UpdatedFirst", resultUpdate.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertEquals(Boolean.TRUE, resultDelete.getValue());

        // Read the updated first record by ID
        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        assertEquals("UpdatedFirst", resultReadById.getValue().getName());

        // Read the deleted second record by ID (should fail)
        Main.Result<Main.Record> resultReadByIdDeleted = store.readById(record2.getId());
        assertFalse(resultReadByIdDeleted.isOk());
        assertNull(resultReadByIdDeleted.getValue());
        assertEquals("not_found", resultReadByIdDeleted.getError());

        // Read the deleted second record by code (should fail)
        Main.Result<Main.Record> resultReadByCodeDeleted = store.readByCode("DEF");
        assertFalse(resultReadByCodeDeleted.isOk());
        assertNull(resultReadByCodeDeleted.getValue());
        assertEquals("not_found", resultReadByCodeDeleted.getError());

        // List all records with no filter
        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal());
        assertEquals(1, page.getItems().size());
        assertEquals("UpdatedFirst", page.getItems().get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());
        assertEquals(Main.EventType.CREATE, audits.get(0).getType());
        assertEquals(1L, audits.get(0).getSeq());
        assertEquals(record1.getId(), audits.get(0).getRecordId());
        assertEquals("ABC", audits.get(0).getCode());
        assertEquals("First", audits.get(0).getName());

        assertEquals(Main.EventType.UPDATE, audits.get(1).getType());
        assertEquals(2L, audits.get(1).getSeq());
        assertEquals(record1.getId(), audits.get(1).getRecordId());
        assertEquals("ABC", audits.get(1).getCode());
        assertEquals("UpdatedFirst", audits.get(1).getName());

        assertEquals(Main.EventType.DELETE, audits.get(2).getType());
        assertEquals(3L, audits.get(2).getSeq());
        assertEquals(record2.getId(), audits.get(2).getRecordId());
        assertEquals("DEF", audits.get(2).getCode());
        assertEquals("Second", audits.get(2).getName());
    }
}