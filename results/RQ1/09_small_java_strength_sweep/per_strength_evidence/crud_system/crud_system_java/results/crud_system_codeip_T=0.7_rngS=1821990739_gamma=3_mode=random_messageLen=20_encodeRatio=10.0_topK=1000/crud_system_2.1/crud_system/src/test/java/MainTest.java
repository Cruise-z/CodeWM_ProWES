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

        // Reset System.out to its original value
        System.setOut(originalOut);

        // Assert that the output is as expected
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());
        assertNotNull(firstResult.getValue());

        // Attempt to create second record with code "abc" (case-insensitive duplicate)
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());
        Main.Record firstRecord = firstCreateResult.getValue();

        Main.Result<Main.Record> secondCreateResult = store.create("DEF", "Second");
        assertTrue(secondCreateResult.isOk());
        Main.Record secondRecord = secondCreateResult.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "UpdatedFirst");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedFirst", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // Read the first record by id to verify update
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("UpdatedFirst", readByIdResult.getValue().getName());

        // Read the second record by id to verify deletion
        Main.Result<Main.Record> deletedReadByIdResult = store.readById(secondRecord.getId());
        assertFalse(deletedReadByIdResult.isOk());
        assertEquals("not_found", deletedReadByIdResult.getError());

        // Read the second record by code to verify deletion
        Main.Result<Main.Record> deletedReadByCodeResult = store.readByCode("DEF");
        assertFalse(deletedReadByCodeResult.isOk());
        assertEquals("not_found", deletedReadByCodeResult.getError());

        // List all records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(firstRecord.getId(), listResult.getItems().get(0).getId());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());

        // Check audit event details for the first record creation
        Main.AuditEvent firstAuditEvent = auditEvents.get(0);
        assertEquals(1L, firstAuditEvent.getSeq());
        assertEquals(firstRecord.getId(), firstAuditEvent.getRecordId());
        assertEquals("ABC", firstAuditEvent.getCode());
        assertEquals("First", firstAuditEvent.getName());

        // Check audit event details for the first record update
        Main.AuditEvent updateAuditEvent = auditEvents.get(1);
        assertEquals(2L, updateAuditEvent.getSeq());
        assertEquals(firstRecord.getId(), updateAuditEvent.getRecordId());
        assertEquals("ABC", updateAuditEvent.getCode());
        assertEquals("UpdatedFirst", updateAuditEvent.getName());

        // Check audit event details for the second record deletion
        Main.AuditEvent deleteAuditEvent = auditEvents.get(2);
        assertEquals(3L, deleteAuditEvent.getSeq());
        assertEquals(secondRecord.getId(), deleteAuditEvent.getRecordId());
        assertEquals("DEF", deleteAuditEvent.getCode());
        assertEquals("Second", deleteAuditEvent.getName());
    }
}