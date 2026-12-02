
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final PrintStream standardOut = System.out;
        try {
            ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
            System.setOut(new PrintStream(outputStreamCaptor));

            // Call the main method
            Main.main(new String[]{});

            // Verify the output
            assertEquals("p10_crud_system_java OK\n", outputStreamCaptor.toString());
        } finally {
            // Reset the standard output
            System.setOut(standardOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());
        assertNotNull(firstResult.getValue());

        // Attempt to create a second record with code "abc" (same as "ABC" but case-insensitive)
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Item");
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Item");

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(createResult1.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("CODE1", readByIdResult.getValue().getCode());
        assertEquals("First Item", readByIdResult.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("code1");
        assertTrue(readByCodeResult.isOk());
        assertEquals("CODE1", readByCodeResult.getValue().getCode());
        assertEquals("First Item", readByCodeResult.getValue().getName());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "Updated First Item");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Item", updateResult.getValue().getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // Verify list operation
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Item", listResult.getItems().get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        // Check the first audit event
        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(createResult1.getValue().getId(), event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("First Item", event1.getName());

        // Check the second audit event
        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2, event2.getSeq());
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(createResult2.getValue().getId(), event2.getRecordId());
        assertEquals("CODE2", event2.getCode());
        assertEquals("Second Item", event2.getName());

        // Check the third audit event
        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3, event3.getSeq());
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertEquals(createResult1.getValue().getId(), event3.getRecordId());
        assertEquals("CODE1", event3.getCode());
        assertEquals("Updated First Item", event3.getName());

        // Check the fourth audit event
        Main.AuditEvent event4 = auditEvents.get(3);
        assertEquals(4, event4.getSeq());
        assertEquals(Main.EventType.DELETE, event4.getType());
        assertEquals(createResult2.getValue().getId(), event4.getRecordId());
        assertEquals("CODE2", event4.getCode());
        assertEquals("Second Item", event4.getName());
    }
}