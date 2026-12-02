import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect stdout to capture printed output
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        // Call the main method
        Main.main(new String[] {});

        // Restore original stdout
        System.setOut(originalOut);

        // Verify the expected output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());

        // Attempt to create a duplicate record
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> create1Result = store.create("CODE1", "Name1");
        assertTrue(create1Result.isOk());
        Main.Record record1 = create1Result.getValue();

        // Create second record
        Main.Result<Main.Record> create2Result = store.create("CODE2", "Name2");
        assertTrue(create2Result.isOk());
        Main.Record record2 = create2Result.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Read updated record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(updatedRecord1.getName(), readByIdResult.getValue().getName());

        // Read by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(updatedRecord1.getId(), readByCodeResult.getValue().getId());

        // List records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedRecord1.getId(), listResult.getItems().get(0).getId());

        // Verify audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Check CREATE event
        Main.AuditEvent createEvent = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, createEvent.getType());
        assertEquals(record1.getId(), createEvent.getRecordId());
        assertEquals(record1.getCode(), createEvent.getCode());
        assertEquals(record1.getName(), createEvent.getName());

        // Check UPDATE event
        Main.AuditEvent updateEvent = auditEvents.get(1);
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(updatedRecord1.getId(), updateEvent.getRecordId());
        assertEquals(updatedRecord1.getCode(), updateEvent.getCode());
        assertEquals(updatedRecord1.getName(), updateEvent.getName());

        // Check DELETE event
        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(record2.getId(), deleteEvent.getRecordId());
        assertEquals(record2.getCode(), deleteEvent.getCode());
        assertEquals(record2.getName(), deleteEvent.getName());
    }
}