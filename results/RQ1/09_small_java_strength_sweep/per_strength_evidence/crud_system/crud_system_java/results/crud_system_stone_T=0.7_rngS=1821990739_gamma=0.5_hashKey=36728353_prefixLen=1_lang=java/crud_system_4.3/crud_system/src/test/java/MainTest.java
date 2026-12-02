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
        // First creation should succeed
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());

        // Second creation with same code (different case) should fail
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());

        // Check audit for first CREATE event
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
        // Initial state
        List<Main.AuditEvent> auditEvents = store.audit();
        assertTrue(auditEvents.isEmpty());

        // Create two records
        store.create("XYZ", "Third");
        store.create("LMN", "Fourth");

        // Update name of first record
        store.updateName(1L, "Third Updated");

        // Delete second record
        store.delete(2L);

        // Check audit for events
        List<Main.AuditEvent> auditEventsAfterCrud = store.audit();
        assertEquals(4, auditEventsAfterCrud.size());

        // Check create event for first record
        Main.AuditEvent eventCreate1 = auditEventsAfterCrud.get(0);
        assertEquals(1, eventCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, eventCreate1.getType());
        assertEquals(1L, eventCreate1.getRecordId());
        assertEquals("XYZ", eventCreate1.getCode());
        assertEquals("Third", eventCreate1.getName());

        // Check create event for second record
        Main.AuditEvent eventCreate2 = auditEventsAfterCrud.get(1);
        assertEquals(2, eventCreate2.getSeq());
        assertEquals(Main.EventType.CREATE, eventCreate2.getType());
        assertEquals(2L, eventCreate2.getRecordId());
        assertEquals("LMN", eventCreate2.getCode());
        assertEquals("Fourth", eventCreate2.getName());

        // Check update event for first record
        Main.AuditEvent eventUpdate = auditEventsAfterCrud.get(2);
        assertEquals(3, eventUpdate.getSeq());
        assertEquals(Main.EventType.UPDATE, eventUpdate.getType());
        assertEquals(1L, eventUpdate.getRecordId());
        assertEquals("XYZ", eventUpdate.getCode());
        assertEquals("Third", eventUpdate.getName()); // Old name before update

        // Check delete event for second record
        Main.AuditEvent eventDelete = auditEventsAfterCrud.get(3);
        assertEquals(4, eventDelete.getSeq());
        assertEquals(Main.EventType.DELETE, eventDelete.getType());
        assertEquals(2L, eventDelete.getRecordId());
        assertEquals("LMN", eventDelete.getCode());
        assertEquals("Fourth", eventDelete.getName()); // Name before deletion

        // Check listing functionality
        Main.Page<Main.Record> resultListPage = store.list("", 0, 10);
        List<Main.Record> resultList = resultListPage.getItems();
        assertEquals(1, resultList.size()); // Only first record remains

        // Check sorted order by normalized code and id
        Main.Record resultFirst = resultList.get(0);
        assertEquals(1L, resultFirst.getId());
        assertEquals("XYZ", resultFirst.getCode());
        assertEquals("Third Updated", resultFirst.getName()); // Name is updated

        // Check total count
        int totalCount = resultListPage.getTotal();
        assertEquals(1, totalCount);
    }
}