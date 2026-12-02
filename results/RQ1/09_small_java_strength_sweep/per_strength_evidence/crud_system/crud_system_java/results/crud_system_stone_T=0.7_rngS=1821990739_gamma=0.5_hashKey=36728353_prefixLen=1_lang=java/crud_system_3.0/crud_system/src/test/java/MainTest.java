import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Store store;

    @BeforeEach
    public void setUp() {
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(outContent));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", outContent.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        // Create the first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Try to create a second record with code "abc" (should be rejected)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());

        // Validate the audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(1, auditEvents.size());
        Main.AuditEvent event = auditEvents.get(0);
        assertEquals(1, event.getSeq());
        assertEquals(Main.EventType.CREATE, event.getType());
        assertEquals(1L, event.getRecordId());
        assertEquals("ABC", event.getCode());
        assertEquals("First", event.getName());
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Initial");
        assertTrue(createResult1.isOk());
        long id1 = createResult1.getValue().getId();

        Main.Result<Main.Record> createResult2 = store.create("uvw", "Another");
        assertTrue(createResult2.isOk());
        long id2 = createResult2.getValue().getId();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated");
        assertTrue(updateResult.isOk());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());

        // Validate reads
        Main.Result<Main.Record> readResult1 = store.readById(id1);
        assertTrue(readResult1.isOk());
        assertEquals("XYZ", readResult1.getValue().getCode());
        assertEquals("Updated", readResult1.getValue().getName());

        Main.Result<Main.Record> readResult2 = store.readById(id2);
        assertFalse(readResult2.isOk());
        assertEquals("not_found", readResult2.getError());

        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("XYZ");
        assertTrue(readByCodeResult1.isOk());
        assertEquals("XYZ", readByCodeResult1.getValue().getCode());
        assertEquals("Updated", readByCodeResult1.getValue().getName());

        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("uvw");
        assertFalse(readByCodeResult2.isOk());
        assertEquals("not_found", readByCodeResult2.getError());

        // Validate list
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("XYZ", items.get(0).getCode());
        assertEquals("Updated", items.get(0).getName());

        // Validate audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(1L, event1.getRecordId());
        assertEquals("XYZ", event1.getCode());
        assertEquals("Initial", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2, event2.getSeq());
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(2L, event2.getRecordId());
        assertEquals("uvw", event2.getCode());
        assertEquals("Another", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3, event3.getSeq());
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertEquals(1L, event3.getRecordId());
        assertEquals("XYZ", event3.getCode());
        assertEquals("Updated", event3.getName());

        Main.AuditEvent event4 = auditEvents.get(2);
        assertEquals(4, event4.getSeq());
        assertEquals(Main.EventType.DELETE, event4.getType());
        assertEquals(2L, event4.getRecordId());
        assertEquals("uvw", event4.getCode());
        assertEquals("Another", event4.getName());
    }
}