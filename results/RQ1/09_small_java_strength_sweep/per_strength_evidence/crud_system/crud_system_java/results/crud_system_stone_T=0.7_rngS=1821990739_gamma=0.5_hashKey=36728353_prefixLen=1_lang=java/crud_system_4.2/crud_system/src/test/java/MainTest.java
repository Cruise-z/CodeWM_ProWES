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
        // Create two records
        store.create("code1", "name1");
        store.create("code2", "name2");

        // Update name of the first record
        store.updateName(1L, "newName1");

        // Delete second record
        store.delete(2L);

        // Check audit for events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Check audit for first CREATE event
        Main.AuditEvent eventCreate1 = auditEvents.get(0);
        assertEquals(1, eventCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, eventCreate1.getType());
        assertEquals(1L, eventCreate1.getRecordId());
        assertEquals("code1", eventCreate1.getCode());
        assertEquals("name1", eventCreate1.getName());

        // Check audit for first UPDATE event
        Main.AuditEvent eventUpdate = auditEvents.get(1);
        assertEquals(2, eventUpdate.getSeq());
        assertEquals(Main.EventType.UPDATE, eventUpdate.getType());
        assertEquals(1L, eventUpdate.getRecordId());
        assertEquals("code1", eventUpdate.getCode());
        assertEquals("name1", eventUpdate.getName()); // Old name before update

        // Check audit for first DELETE event
        Main.AuditEvent eventDelete = auditEvents.get(2);
        assertEquals(3, eventDelete.getSeq());
        assertEquals(Main.EventType.DELETE, eventDelete.getType());
        assertEquals(2L, eventDelete.getRecordId());
        assertEquals("code2", eventDelete.getCode());
        assertEquals("name2", eventDelete.getName());

        // Check if records reflect state
        Main.Result<Main.Record> readRecord1 = store.readById(1L);
        assertTrue(readRecord1.isOk());
        assertEquals("code1", readRecord1.getValue().getCode());
        assertEquals("newName1", readRecord1.getValue().getName());

        Main.Result<Main.Record> readRecord2 = store.readById(2L);
        assertFalse(readRecord2.isOk());
        assertEquals("not_found", readRecord2.getError());

        // Check if readByCode reflects updated record
        Main.Result<Main.Record> readRecord1ByCode = store.readByCode("code1");
        assertTrue(readRecord1ByCode.isOk());
        assertEquals("code1", readRecord1ByCode.getValue().getCode());
        assertEquals("newName1", readRecord1ByCode.getValue().getName());

        // Check list behavior with filtering and pagination
        Main.Page<Main.Record> resultList = store.list("", 0, 5);
        assertEquals(1, resultList.getTotal());

        List<Main.Record> itemList = resultList.getItems();
        assertEquals(1, itemList.size());

        Main.Record item = itemList.get(0);
        assertEquals(1L, item.getId());
        assertEquals("code1", item.getCode());
        assertEquals("newName1", item.getName());

        // Check case-insensitive search
        Main.Page<Main.Record> resultListCaseInsensitive = store.list("name", 0, 5);
        assertEquals(1, resultListCaseInsensitive.getTotal());

        List<Main.Record> itemListCaseInsensitive = resultListCaseInsensitive.getItems();
        assertEquals(1, itemListCaseInsensitive.size());

        Main.Record itemCaseInsensitive = itemListCaseInsensitive.get(0);
        assertEquals(1L, itemCaseInsensitive.getId());
        assertEquals("code1", itemCaseInsensitive.getCode());
        assertEquals("newName1", itemCaseInsensitive.getName());
    }
}