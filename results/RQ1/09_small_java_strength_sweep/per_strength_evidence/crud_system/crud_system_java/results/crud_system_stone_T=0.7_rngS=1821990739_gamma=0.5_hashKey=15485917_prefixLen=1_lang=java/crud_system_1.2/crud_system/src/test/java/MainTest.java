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

        // Reset System.out to original
        System.setOut(originalOut);

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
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

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();
        assertEquals("Updated First Record", updatedFirstRecord.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // Read the updated first record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readByIdRecord = readByIdResult.getValue();
        assertEquals("Updated First Record", readByIdRecord.getName());

        // Read the deleted second record by ID
        Main.Result<Main.Record> readDeletedByIdResult = store.readById(secondRecord.getId());
        assertFalse(readDeletedByIdResult.isOk());
        assertEquals("not_found", readDeletedByIdResult.getError());

        // Read the deleted second record by code
        Main.Result<Main.Record> readDeletedByCodeResult = store.readByCode("CODE2");
        assertFalse(readDeletedByCodeResult.isOk());
        assertEquals("not_found", readDeletedByCodeResult.getError());

        // List all records
        Main.Page<Main.Record> listAllResult = store.list("", 0, 10);
        assertEquals(1, listAllResult.getTotal());
        List<Main.Record> listAllItems = listAllResult.getItems();
        assertEquals(1, listAllItems.size());
        assertEquals("CODE1", listAllItems.get(0).getCode());
        assertEquals("Updated First Record", listAllItems.get(0).getName());

        // List records with query "first"
        Main.Page<Main.Record> listQueryResult = store.list("first", 0, 10);
        assertEquals(1, listQueryResult.getTotal());
        List<Main.Record> listQueryItems = listQueryResult.getItems();
        assertEquals(1, listQueryItems.size());
        assertEquals("CODE1", listQueryItems.get(0).getCode());
        assertEquals("Updated First Record", listQueryItems.get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent firstAuditEvent = auditEvents.get(0);
        assertEquals(1, firstAuditEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstAuditEvent.getType());
        assertEquals(firstRecord.getId(), firstAuditEvent.getRecordId());
        assertEquals("CODE1", firstAuditEvent.getCode());
        assertEquals("First Record", firstAuditEvent.getName());

        Main.AuditEvent secondAuditEvent = auditEvents.get(1);
        assertEquals(2, secondAuditEvent.getSeq());
        assertEquals(Main.EventType.CREATE, secondAuditEvent.getType());
        assertEquals(secondRecord.getId(), secondAuditEvent.getRecordId());
        assertEquals("CODE2", secondAuditEvent.getCode());
        assertEquals("Second Record", secondAuditEvent.getName());

        Main.AuditEvent thirdAuditEvent = auditEvents.get(2);
        assertEquals(3, thirdAuditEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, thirdAuditEvent.getType());
        assertEquals(firstRecord.getId(), thirdAuditEvent.getRecordId());
        assertEquals("CODE1", thirdAuditEvent.getCode());
        assertEquals("Updated First Record", thirdAuditEvent.getName());

        // Additional test: Delete audit event
        Main.Result<Boolean> deleteSecondRecordResult = store.delete(firstRecord.getId());
        assertTrue(deleteSecondRecordResult.isOk());

        List<Main.AuditEvent> auditEventsAfterDelete = store.audit();
        assertEquals(4, auditEventsAfterDelete.size());

        Main.AuditEvent fourthAuditEvent = auditEventsAfterDelete.get(3);
        assertEquals(4, fourthAuditEvent.getSeq());
        assertEquals(Main.EventType.DELETE, fourthAuditEvent.getType());
        assertEquals(firstRecord.getId(), fourthAuditEvent.getRecordId());
        assertEquals("CODE1", fourthAuditEvent.getCode());
        assertEquals("Updated First Record", fourthAuditEvent.getName());
    }
}