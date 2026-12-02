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
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertEquals("ABC", createResult1.getValue().getCode());

        // Attempt to create a second record with code "abc" (should be rejected)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "One");
        assertTrue(createResult1.isOk());
        Long id1 = createResult1.getValue().getId();

        Main.Result<Main.Record> createResult2 = store.create("uvw", "Two");
        assertTrue(createResult2.isOk());
        Long id2 = createResult2.getValue().getId();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Uno");
        assertTrue(updateResult.isOk());
        assertEquals("Uno", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read records to verify changes
        Main.Result<Main.Record> readResult1 = store.readById(id1);
        assertTrue(readResult1.isOk());
        assertEquals("Uno", readResult1.getValue().getName());

        Main.Result<Main.Record> readResult2 = store.readById(id2);
        assertFalse(readResult2.isOk());
        assertEquals("not_found", readResult2.getError());

        // List all records to verify pagination and sorting
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, listResult.getTotal());
        assertEquals("XYZ", items.get(0).getCode());
        assertEquals("Uno", items.get(0).getName());

        // Check audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // First event: CREATE with id1, code XYZ, name One
        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(id1, event1.getRecordId());
        assertEquals("XYZ", event1.getCode());
        assertEquals("One", event1.getName());

        // Second event: UPDATE with id1, code XYZ, name changed to Uno
        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(id1, event2.getRecordId());
        assertEquals("XYZ", event2.getCode());
        assertEquals("One", event2.getName()); // Name before update

        // Third event: DELETE with id2, code uvw, name Two
        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(id2, event3.getRecordId());
        assertEquals("uvw", event3.getCode());
        assertEquals("Two", event3.getName());
    }
}