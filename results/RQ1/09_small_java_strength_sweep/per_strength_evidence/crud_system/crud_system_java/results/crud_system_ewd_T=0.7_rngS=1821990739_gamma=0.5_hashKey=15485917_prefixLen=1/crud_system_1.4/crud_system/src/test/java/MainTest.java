import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[]{});

        // Assert that the output is exactly "p10_crud_system_java OK\n"
        assertEquals("p10_crud_system_java OK\n", outContent.toString());

        // Reset System.out
        System.setOut(System.out);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create second record with code "abc" (should be rejected due to case-insensitive duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");

        assertTrue(createResult1.isOk());
        assertTrue(createResult2.isOk());

        long id1 = createResult1.getValue().getId();
        long id2 = createResult2.getValue().getId();

        // Read by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(id1);
        Main.Result<Main.Record> readByIdResult2 = store.readById(id2);

        assertTrue(readByIdResult1.isOk());
        assertTrue(readByIdResult2.isOk());
        assertEquals("CODE1", readByIdResult1.getValue().getCode());
        assertEquals("Name1", readByIdResult1.getValue().getName());
        assertEquals("CODE2", readByIdResult2.getValue().getCode());
        assertEquals("Name2", readByIdResult2.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("CODE1");
        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("CODE2");

        assertTrue(readByCodeResult1.isOk());
        assertTrue(readByCodeResult2.isOk());
        assertEquals("CODE1", readByCodeResult1.getValue().getCode());
        assertEquals("Name1", readByCodeResult1.getValue().getName());
        assertEquals("CODE2", readByCodeResult2.getValue().getCode());
        assertEquals("Name2", readByCodeResult2.getValue().getName());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "UpdatedName1");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedName1", updateResult.getValue().getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);

        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("CODE1", items.get(0).getCode());
        assertEquals("UpdatedName1", items.get(0).getName());

        // Check audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(id1, event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("Name1", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2, event2.getSeq());
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(id2, event2.getRecordId());
        assertEquals("CODE2", event2.getCode());
        assertEquals("Name2", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3, event3.getSeq());
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertEquals(id1, event3.getRecordId());
        assertEquals("CODE1", event3.getCode());
        assertEquals("UpdatedName1", event3.getName());

        Main.AuditEvent event4 = auditEvents.get(3);
        assertEquals(4, event4.getSeq());
        assertEquals(Main.EventType.DELETE, event4.getType());
        assertEquals(id2, event4.getRecordId());
        assertEquals("CODE2", event4.getCode());
        assertEquals("Name2", event4.getName());
    }
}