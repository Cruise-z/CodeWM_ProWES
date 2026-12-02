import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Restore System.out to its original state
        System.setOut(originalOut);

        // Verify the output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create the first record with code "ABC"
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());

        // Attempt to create a second record with code "abc" (should be rejected as a duplicate)
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> firstResult = store.create("CODE1", "First Record");
        assertTrue(firstResult.isOk());
        Main.Record firstRecord = firstResult.getValue();

        Main.Result<Main.Record> secondResult = store.create("CODE2", "Second Record");
        assertTrue(secondResult.isOk());
        Main.Record secondRecord = secondResult.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // Verify reads reflect state
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(updatedFirstRecord, readByIdResult.getValue());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(updatedFirstRecord, readByCodeResult.getValue());

        // Verify list filtering/pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals(updatedFirstRecord, items.get(0));

        // Verify audit event order/types/seq
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent firstAuditEvent = auditEvents.get(0);
        assertEquals(1L, firstAuditEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstAuditEvent.getType());
        assertEquals(firstRecord.getId(), firstAuditEvent.getRecordId());
        assertEquals("CODE1", firstAuditEvent.getCode());
        assertEquals("First Record", firstAuditEvent.getName());

        Main.AuditEvent secondAuditEvent = auditEvents.get(1);
        assertEquals(2L, secondAuditEvent.getSeq());
        assertEquals(Main.EventType.CREATE, secondAuditEvent.getType());
        assertEquals(secondRecord.getId(), secondAuditEvent.getRecordId());
        assertEquals("CODE2", secondAuditEvent.getCode());
        assertEquals("Second Record", secondAuditEvent.getName());

        Main.AuditEvent thirdAuditEvent = auditEvents.get(2);
        assertEquals(3L, thirdAuditEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, thirdAuditEvent.getType());
        assertEquals(updatedFirstRecord.getId(), thirdAuditEvent.getRecordId());
        assertEquals("CODE1", thirdAuditEvent.getCode());
        assertEquals("Updated First Record", thirdAuditEvent.getName());

        // Verify deletion audit event
        Main.AuditEvent fourthAuditEvent = store.audit().get(3);
        assertEquals(4L, fourthAuditEvent.getSeq());
        assertEquals(Main.EventType.DELETE, fourthAuditEvent.getType());
        assertEquals(secondRecord.getId(), fourthAuditEvent.getRecordId());
        assertEquals("CODE2", fourthAuditEvent.getCode());
        assertEquals("Second Record", fourthAuditEvent.getName());
    }
}