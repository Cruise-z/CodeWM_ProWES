import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final StringBuilder outContent = new StringBuilder();
        final java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) {
                outContent.append((char) b);
            }
        }));

        // Call the main method
        Main.main(new String[]{});

        // Reset the standard output stream
        System.setOut(originalOut);

        // Assert that the correct message is printed
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Try to create a duplicate record with different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> result1 = store.create("CODE1", "Name1");
        assertTrue(result1.isOk());
        Main.Record record1 = result1.getValue();

        Main.Result<Main.Record> result2 = store.create("CODE2", "Name2");
        assertTrue(result2.isOk());
        Main.Record record2 = result2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read the first record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(updatedRecord1, readByIdResult.getValue());

        // Read the first record by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(updatedRecord1, readByCodeResult.getValue());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedRecord1, listResult.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("Name1", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(record2.getId(), event2.getRecordId());
        assertEquals("CODE2", event2.getCode());
        assertEquals("Name2", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertEquals(record1.getId(), event3.getRecordId());
        assertEquals("CODE1", event3.getCode());
        assertEquals("UpdatedName1", event3.getName());

        // Delete event should not be present in audit since we deleted the second record after update
        assertFalse(auditEvents.stream().anyMatch(event -> event.getType() == Main.EventType.DELETE && event.getRecordId() == record2.getId()));
    }
}