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
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Third");
        assertTrue(createResult1.isOk());
        long id1 = createResult1.getValue().getId();

        Main.Result<Main.Record> createResult2 = store.create("uvw", "Fourth");
        assertTrue(createResult2.isOk());
        long id2 = createResult2.getValue().getId();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated Third");
        assertTrue(updateResult.isOk());
        assertEquals("Updated Third", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Validate reads
        Main.Result<Main.Record> readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertEquals("XYZ", readByIdResult.getValue().getCode());
        assertEquals("Updated Third", readByIdResult.getValue().getName());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("xyz");
        assertTrue(readByCodeResult.isOk());
        assertEquals("XYZ", readByCodeResult.getValue().getCode());
        assertEquals("Updated Third", readByCodeResult.getValue().getName());

        // Validate list with filter
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("XYZ", items.get(0).getCode());
        assertEquals("Updated Third", items.get(0).getName());

        // Validate list with filter "updated"
        listResult = store.list("updated", 0, 10);
        assertEquals(1, listResult.getTotal());
        items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("XYZ", items.get(0).getCode());
        assertEquals("Updated Third", items.get(0).getName());

        // Validate list with filter "uvw" (should be empty)
        listResult = store.list("uvw", 0, 10);
        assertEquals(0, listResult.getTotal());
        assertTrue(listResult.getItems().isEmpty());

        // Validate audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        // First event: CREATE XYZ
        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(1L, event1.getRecordId());
        assertEquals("XYZ", event1.getCode());
        assertEquals("Third", event1.getName());

        // Second event: CREATE uvw
        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2, event2.getSeq());
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(2L, event2.getRecordId());
        assertEquals("uvw", event2.getCode());
        assertEquals("Fourth", event2.getName());

        // Third event: UPDATE XYZ
        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3, event3.getSeq());
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertEquals(1L, event3.getRecordId());
        assertEquals("XYZ", event3.getCode());
        assertEquals("Updated Third", event3.getName());

        // Fourth event: DELETE uvw
        Main.AuditEvent event4 = auditEvents.get(3);
        assertEquals(4, event4.getSeq());
        assertEquals(Main.EventType.DELETE, event4.getType());
        assertEquals(2L, event4.getRecordId());
        assertEquals("uvw", event4.getCode());
        assertEquals("Fourth", event4.getName());
    }
}