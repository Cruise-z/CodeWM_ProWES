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

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create second record with code "abc" (case-insensitive duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "InitialName");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("PQR", "AnotherName");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName");
        assertTrue(updateResult.isOk());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // First audit event: CREATE for record1
        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("XYZ", event1.getCode());
        assertEquals("InitialName", event1.getName());

        // Second audit event: UPDATE for record1
        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(record1.getId(), event2.getRecordId());
        assertEquals("XYZ", event2.getCode());
        assertEquals("UpdatedName", event2.getName());

        // Third audit event: DELETE for record2
        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals("PQR", event3.getCode());
        assertEquals("AnotherName", event3.getName());

        // List records with no query
        Main.Page<Main.Record> page = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, page.getTotal()); // Only one record remains after deletion
        assertEquals(1, page.getItems().size());
        assertEquals("XYZ", page.getItems().get(0).getCode());
        assertEquals("UpdatedName", page.getItems().get(0).getName());

        // List records with query matching updated name
        Main.Page<Main.Record> filteredPage = store.list("updated", 0, Integer.MAX_VALUE);
        assertEquals(1, filteredPage.getTotal());
        assertEquals(1, filteredPage.getItems().size());
        assertEquals("XYZ", filteredPage.getItems().get(0).getCode());
        assertEquals("UpdatedName", filteredPage.getItems().get(0).getName());

        // List records with query not matching any record
        Main.Page<Main.Record> nonMatchingPage = store.list("nonexistent", 0, Integer.MAX_VALUE);
        assertEquals(0, nonMatchingPage.getTotal());
        assertTrue(nonMatchingPage.getItems().isEmpty());
    }
}