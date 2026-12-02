
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        var outContent = new java.io.ByteArrayOutputStream();
        var originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Restore standard output stream
        System.setOut(originalOut);

        // Verify the output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create a duplicate record with different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Item");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();
        assertNotNull(record1);

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Item");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();
        assertNotNull(record2);

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Item");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertNotNull(updatedRecord1);
        assertEquals("Updated First Item", updatedRecord1.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read by ID (should find updated record)
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readRecord1 = readByIdResult.getValue();
        assertNotNull(readRecord1);
        assertEquals(record1.getId(), readRecord1.getId());
        assertEquals("CODE1", readRecord1.getCode());
        assertEquals("Updated First Item", readRecord1.getName());

        // Read by code (should find updated record)
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        Main.Record readRecord2 = readByCodeResult.getValue();
        assertNotNull(readRecord2);
        assertEquals(record1.getId(), readRecord2.getId());
        assertEquals("CODE1", readRecord2.getCode());
        assertEquals("Updated First Item", readRecord2.getName());

        // List with query
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        Main.Record listedRecord = items.get(0);
        assertEquals(record1.getId(), listedRecord.getId());
        assertEquals("CODE1", listedRecord.getCode());
        assertEquals("Updated First Item", listedRecord.getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("First Item", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(record2.getId(), event2.getRecordId());
        assertEquals("CODE2", event2.getCode());
        assertEquals("Second Item", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertEquals(record1.getId(), event3.getRecordId());
        assertEquals("CODE1", event3.getCode());
        assertEquals("Updated First Item", event3.getName());
    }
}