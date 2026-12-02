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
        try (PrintStream newOut = new PrintStream(outContent)) {
            System.setOut(newOut);

            Main.main(new String[]{});

            String expectedOutput = "p10_crud_system_java OK\n";
            assertEquals(expectedOutput, outContent.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        // First create a record with code "ABC"
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());

        // Try to create another record with code "abc" (duplicate in case-insensitive manner)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "First");
        assertTrue(createResult1.isOk());
        long id1 = createResult1.getValue().getId();

        Main.Result<Main.Record> createResult2 = store.create("uvw", "Second");
        assertTrue(createResult2.isOk());
        long id2 = createResult2.getValue().getId();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "UpdatedFirst");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedFirst", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertEquals("XYZ", readByIdResult.getValue().getCode());
        assertEquals("UpdatedFirst", readByIdResult.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("xyz");
        assertTrue(readByCodeResult.isOk());
        assertEquals("XYZ", readByCodeResult.getValue().getCode());
        assertEquals("UpdatedFirst", readByCodeResult.getValue().getName());

        // List all records with query ""
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());

        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("XYZ", items.get(0).getCode());
        assertEquals("UpdatedFirst", items.get(0).getName());

        // Check audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(id1, event1.getRecordId());
        assertEquals("XYZ", event1.getCode());
        assertEquals("First", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(id1, event2.getRecordId());
        assertEquals("XYZ", event2.getCode());
        assertEquals("UpdatedFirst", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(id2, event3.getRecordId());
        assertEquals("uvw", event3.getCode());
        assertEquals("Second", event3.getName());
    }
}