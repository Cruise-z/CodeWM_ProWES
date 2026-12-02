import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect stdout to capture print output
        var outContent = new java.io.ByteArrayOutputStream();
        var originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Restore standard out stream
        System.setOut(originalOut);

        // Verify the expected output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create the first record
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());

        // Attempt to create a duplicate record (case-insensitive)
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create the first record
        Main.Result<Main.Record> firstResult = store.create("CODE1", "First Item");
        assertTrue(firstResult.isOk());
        Main.Record firstRecord = firstResult.getValue();

        // Create the second record
        Main.Result<Main.Record> secondResult = store.create("CODE2", "Second Item");
        assertTrue(secondResult.isOk());
        Main.Record secondRecord = secondResult.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Item");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // Read by ID after update and delete
        Main.Result<Main.Record> readByIdAfterUpdateAndDelete = store.readById(firstRecord.getId());
        assertTrue(readByIdAfterUpdateAndDelete.isOk());
        assertEquals(updatedFirstRecord.getCode(), readByIdAfterUpdateAndDelete.getValue().getCode());
        assertEquals(updatedFirstRecord.getName(), readByIdAfterUpdateAndDelete.getValue().getName());

        // Read by code after update and delete
        Main.Result<Main.Record> readByCodeAfterUpdateAndDelete = store.readByCode(firstRecord.getCode());
        assertTrue(readByCodeAfterUpdateAndDelete.isOk());
        assertEquals(updatedFirstRecord.getCode(), readByCodeAfterUpdateAndDelete.getValue().getCode());
        assertEquals(updatedFirstRecord.getName(), readByCodeAfterUpdateAndDelete.getValue().getName());

        // Read by invalid ID after update and delete
        Main.Result<Main.Record> readByIdInvalid = store.readById(secondRecord.getId());
        assertFalse(readByIdInvalid.isOk());
        assertEquals("not_found", readByIdInvalid.getError());

        // Read by invalid code after update and delete
        Main.Result<Main.Record> readByCodeInvalid = store.readByCode(secondRecord.getCode());
        assertFalse(readByCodeInvalid.isOk());
        assertEquals("not_found", readByCodeInvalid.getError());

        // List with empty query
        Main.Page<Main.Record> listPageEmptyQuery = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPageEmptyQuery.getTotal());
        assertEquals(updatedFirstRecord.getCode(), listPageEmptyQuery.getItems().get(0).getCode());
        assertEquals(updatedFirstRecord.getName(), listPageEmptyQuery.getItems().get(0).getName());

        // List with valid query
        Main.Page<Main.Record> listPageValidQuery = store.list("updated", 0, Integer.MAX_VALUE);
        assertEquals(1, listPageValidQuery.getTotal());
        assertEquals(updatedFirstRecord.getCode(), listPageValidQuery.getItems().get(0).getCode());
        assertEquals(updatedFirstRecord.getName(), listPageValidQuery.getItems().get(0).getName());

        // List with pagination
        Main.Page<Main.Record> listPagePagination = store.list("", 0, 1);
        assertEquals(1, listPagePagination.getTotal());
        assertEquals(updatedFirstRecord.getCode(), listPagePagination.getItems().get(0).getCode());
        assertEquals(updatedFirstRecord.getName(), listPagePagination.getItems().get(0).getName());

        // Audit events verification
        var auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify create audit event
        Main.AuditEvent createAudit = auditEvents.get(0);
        assertEquals(1L, createAudit.getSeq());
        assertEquals(Main.EventType.CREATE, createAudit.getType());
        assertEquals(firstRecord.getId(), createAudit.getRecordId());
        assertEquals(firstRecord.getCode(), createAudit.getCode());
        assertEquals(firstRecord.getName(), createAudit.getName());

        // Verify update audit event
        Main.AuditEvent updateAudit = auditEvents.get(1);
        assertEquals(2L, updateAudit.getSeq());
        assertEquals(Main.EventType.UPDATE, updateAudit.getType());
        assertEquals(updatedFirstRecord.getId(), updateAudit.getRecordId());
        assertEquals(updatedFirstRecord.getCode(), updateAudit.getCode());
        assertEquals(updatedFirstRecord.getName(), updateAudit.getName());

        // Verify delete audit event
        Main.AuditEvent deleteAudit = auditEvents.get(2);
        assertEquals(3L, deleteAudit.getSeq());
        assertEquals(Main.EventType.DELETE, deleteAudit.getType());
        assertEquals(secondRecord.getId(), deleteAudit.getRecordId());
        assertEquals(secondRecord.getCode(), deleteAudit.getCode());
        assertEquals(secondRecord.getName(), deleteAudit.getName());
    }
}