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
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Example1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();
        assertNotNull(record1);
        assertEquals(1L, record1.getId());
        assertEquals("XYZ", record1.getCode());
        assertEquals("Example1", record1.getName());

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("DEF", "Example2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();
        assertNotNull(record2);
        assertEquals(2L, record2.getId());
        assertEquals("DEF", record2.getCode());
        assertEquals("Example2", record2.getName());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(1L, "UpdatedExample1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertNotNull(updatedRecord1);
        assertEquals(1L, updatedRecord1.getId());
        assertEquals("XYZ", updatedRecord1.getCode());
        assertEquals("UpdatedExample1", updatedRecord1.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(2L);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(1L);
        assertTrue(readByIdResult1.isOk());
        Main.Record readRecord1 = readByIdResult1.getValue();
        assertNotNull(readRecord1);
        assertEquals(1L, readRecord1.getId());
        assertEquals("XYZ", readRecord1.getCode());
        assertEquals("UpdatedExample1", readRecord1.getName());

        Main.Result<Main.Record> readByIdResult2 = store.readById(2L);
        assertFalse(readByIdResult2.isOk());
        assertNull(readByIdResult2.getValue());
        assertEquals("not_found", readByIdResult2.getError());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("XYZ");
        assertTrue(readByCodeResult1.isOk());
        Main.Record readRecordByCode1 = readByCodeResult1.getValue();
        assertNotNull(readRecordByCode1);
        assertEquals(1L, readRecordByCode1.getId());
        assertEquals("XYZ", readRecordByCode1.getCode());
        assertEquals("UpdatedExample1", readRecordByCode1.getName());

        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("DEF");
        assertFalse(readByCodeResult2.isOk());
        assertNull(readByCodeResult2.getValue());
        assertEquals("not_found", readByCodeResult2.getError());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        Main.Record listedRecord = items.get(0);
        assertEquals(1L, listedRecord.getId());
        assertEquals("XYZ", listedRecord.getCode());
        assertEquals("UpdatedExample1", listedRecord.getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent auditEvent1 = auditEvents.get(0);
        assertEquals(1L, auditEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent1.getType());
        assertEquals(1L, auditEvent1.getRecordId());
        assertEquals("XYZ", auditEvent1.getCode());
        assertEquals("Example1", auditEvent1.getName());

        Main.AuditEvent auditEvent2 = auditEvents.get(1);
        assertEquals(2L, auditEvent2.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent2.getType());
        assertEquals(2L, auditEvent2.getRecordId());
        assertEquals("DEF", auditEvent2.getCode());
        assertEquals("Example2", auditEvent2.getName());

        Main.AuditEvent auditEvent3 = auditEvents.get(2);
        assertEquals(3L, auditEvent3.getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvent3.getType());
        assertEquals(1L, auditEvent3.getRecordId());
        assertEquals("XYZ", auditEvent3.getCode());
        assertEquals("UpdatedExample1", auditEvent3.getName());

        // Additional delete audit event
        Main.Result<Boolean> deleteResult2 = store.delete(1L);
        assertTrue(deleteResult2.isOk());
        assertTrue(deleteResult2.getValue());

        List<Main.AuditEvent> auditEventsAfterDelete = store.audit();
        assertEquals(4, auditEventsAfterDelete.size());

        Main.AuditEvent auditEvent4 = auditEventsAfterDelete.get(3);
        assertEquals(4L, auditEvent4.getSeq());
        assertEquals(Main.EventType.DELETE, auditEvent4.getType());
        assertEquals(1L, auditEvent4.getRecordId());
        assertEquals("XYZ", auditEvent4.getCode());
        assertEquals("UpdatedExample1", auditEvent4.getName());

        // List records after delete
        Main.Page<Main.Record> listResultAfterDelete = store.list("", 0, 10);
        assertEquals(0, listResultAfterDelete.getTotal());
        List<Main.Record> itemsAfterDelete = listResultAfterDelete.getItems();
        assertEquals(0, itemsAfterDelete.size());
    }
}