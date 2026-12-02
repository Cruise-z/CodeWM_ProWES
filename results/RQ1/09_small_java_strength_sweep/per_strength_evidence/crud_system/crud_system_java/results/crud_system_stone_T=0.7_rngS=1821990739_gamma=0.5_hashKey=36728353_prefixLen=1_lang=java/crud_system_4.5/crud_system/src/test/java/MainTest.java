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
            String expectedOutput = "p10_crud_system_java OK\n";
            assertEquals(expectedOutput, outContent.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        // First creation should succeed
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk(), "Creation should be successful");
        assertNotNull(createResult1.getValue(), "Value should be present");

        // Second creation with same code should fail
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk(), "Creation should fail due to duplicate");
        assertNull(createResult2.getValue(), "Value should be null");
        assertEquals("duplicate", createResult2.getError(), "Error message should be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        store.create("XYZ", "Third");
        store.create("LMN", "Fourth");

        // Update name of the first record
        Main.Result<Main.Record> readResult1 = store.readByCode("XYZ");
        assertTrue(readResult1.isOk(), "Read should be successful");
        long idToUpdate = readResult1.getValue().getId();
        store.updateName(idToUpdate, "Third Updated");

        // Delete second record
        Main.Result<Main.Record> readResult2 = store.readByCode("LMN");
        assertTrue(readResult2.isOk(), "Read should be successful");
        long idToDelete = readResult2.getValue().getId();
        store.delete(idToDelete);

        // Validate reads reflect changes
        readResult1 = store.readById(idToUpdate);
        assertTrue(readResult1.isOk(), "Read should be successful");
        assertEquals("Third Updated", readResult1.getValue().getName());

        readResult2 = store.readById(idToDelete);
        assertFalse(readResult2.isOk(), "Read should fail after deletion");

        // Validate list with query, offset, and limit
        Main.Page<Main.Record> resultList = store.list("", 0, 5);
        assertEquals(2, resultList.getTotal(), "Total should be 2");
        List<Main.Record> items = resultList.getItems();
        assertEquals(2, items.size());

        // Sort by normalized code then id
        assertTrue(items.get(0).getId() == idToUpdate, "Item 0 id should be correct");
        assertTrue(items.get(1).getId() == 0, "Item 1 should be a placeholder for deleted item");

        // Validate audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // First event should be CREATE for "Third"
        Main.AuditEvent eventCreate1 = auditEvents.get(0);
        assertEquals(1L, eventCreate1.getSeq(), "Create event seq");
        assertEquals(Main.EventType.CREATE, eventCreate1.getType(), "Create event type");
        assertEquals("XYZ", eventCreate1.getCode(), "Create event code");

        // Second event should be CREATE for "Fourth"
        Main.AuditEvent eventCreate2 = auditEvents.get(1);
        assertEquals(2L, eventCreate2.getSeq(), "Create event seq");
        assertEquals(Main.EventType.CREATE, eventCreate2.getType(), "Create event type");
        assertEquals("LMN", eventCreate2.getCode(), "Create event code");

        // Third event should be DELETE for "Fourth"
        Main.AuditEvent eventDelete = auditEvents.get(2);
        assertEquals(3L, eventDelete.getSeq(), "Delete event seq");
        assertEquals(Main.EventType.DELETE, eventDelete.getType(), "Delete event type");
        assertEquals("LMN", eventDelete.getCode(), "Delete event code");

        // Fourth event should be UPDATE for "Third Updated"
        store.create("XYZ", "Third");  // Re-insert "Third" to trigger update
        store.updateName(idToUpdate, "Third Updated");
        List<Main.AuditEvent> newAuditEvents = store.audit();
        assertEquals(4, newAuditEvents.size());

        Main.AuditEvent eventUpdate = newAuditEvents.get(3);
        assertEquals(4L, eventUpdate.getSeq(), "Update event seq");
        assertEquals(Main.EventType.UPDATE, eventUpdate.getType(), "Update event type");
        assertEquals("XYZ", eventUpdate.getCode(), "Update event code");
        assertEquals("Third Updated", eventUpdate.getName(), "Update event name");
    }

    private void assertNotNull(Object value) {
        if (value == null) {
            throw new AssertionError("Value cannot be null");
        }
    }

    private void assertNull(Object value) {
        if (value != null) {
            throw new AssertionError("Value should be null");
        }
    }
}