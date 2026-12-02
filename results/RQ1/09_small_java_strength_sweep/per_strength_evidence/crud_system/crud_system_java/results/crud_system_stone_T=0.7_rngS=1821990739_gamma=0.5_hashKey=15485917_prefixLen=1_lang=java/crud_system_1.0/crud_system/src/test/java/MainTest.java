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
        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());
        assertNotNull(firstCreateResult.getValue());

        // Attempt to create duplicate record with different case
        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertNull(secondCreateResult.getValue());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "Name1");
        assertTrue(firstCreateResult.isOk());
        Main.Record record1 = firstCreateResult.getValue();

        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Name2");
        assertTrue(secondCreateResult.isOk());
        Main.Record record2 = secondCreateResult.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Verify reads reflect state
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("UpdatedName1", readByIdResult.getValue().getName());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals("UpdatedName1", readByCodeResult.getValue().getName());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("CODE1", items.get(0).getCode());
        assertEquals("UpdatedName1", items.get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent firstAuditEvent = auditEvents.get(0);
        assertEquals(1, firstAuditEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstAuditEvent.getType());
        assertEquals(record1.getId(), firstAuditEvent.getRecordId());
        assertEquals("CODE1", firstAuditEvent.getCode());
        assertEquals("Name1", firstAuditEvent.getName());

        Main.AuditEvent secondAuditEvent = auditEvents.get(1);
        assertEquals(2, secondAuditEvent.getSeq());
        assertEquals(Main.EventType.CREATE, secondAuditEvent.getType());
        assertEquals(record2.getId(), secondAuditEvent.getRecordId());
        assertEquals("CODE2", secondAuditEvent.getCode());
        assertEquals("Name2", secondAuditEvent.getName());

        Main.AuditEvent thirdAuditEvent = auditEvents.get(2);
        assertEquals(3, thirdAuditEvent.getSeq());
        assertEquals(Main.EventType.DELETE, thirdAuditEvent.getType());
        assertEquals(record2.getId(), thirdAuditEvent.getRecordId());
        assertEquals("CODE2", thirdAuditEvent.getCode());
        assertEquals("Name2", thirdAuditEvent.getName());
    }
}