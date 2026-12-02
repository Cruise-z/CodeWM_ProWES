import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture stdout
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent, true, StandardCharsets.UTF_8));

        // Execute main
        Main.main(new String[0]);

        // Reset stdout
        System.setOut(originalOut);

        // Verify output
        String expectedOutput = "p10_crud_system_java OK\n";
        assertEquals(expectedOutput, outContent.toString(), "Output mismatch");
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk(), "First create should be successful");

        // Attempt to create duplicate record
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk(), "Duplicate create should fail");
        assertEquals("duplicate", result2.getError(), "Duplicate error message mismatch");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> resultCreate1 = store.create("RECORD1", "FirstRecord");
        Main.Result<Main.Record> resultCreate2 = store.create("RECORD2", "SecondRecord");

        // Verify creation
        assertTrue(resultCreate1.isOk(), "First create should be successful");
        assertTrue(resultCreate2.isOk(), "Second create should be successful");

        // Update name of first record
        Main.Result<Main.Record> resultUpdate = store.updateName(resultCreate1.getValue().getId(), "UpdatedRecord1");
        assertTrue(resultUpdate.isOk(), "Update should be successful");

        // Delete second record
        Main.Result<Boolean> resultDelete = store.delete(resultCreate2.getValue().getId());
        assertTrue(resultDelete.isOk(), "Delete should be successful");

        // Read updated and deleted records
        Main.Result<Main.Record> resultRead1 = store.readById(resultCreate1.getValue().getId());
        Main.Result<Main.Record> resultRead2 = store.readById(resultCreate2.getValue().getId());

        // Verify read operations
        assertTrue(resultRead1.isOk(), "Read updated record should be successful");
        assertFalse(resultRead2.isOk(), "Read deleted record should fail");

        // List records
        Main.Page<Main.Record> page = store.list("", 0, 10);
        List<Main.Record> records = page.getItems();
        int totalRecords = page.getTotal();

        // Verify list operation
        assertEquals(1, totalRecords, "Total records should be 1");
        assertEquals(1, records.size(), "Page items should contain 1 record");
        assertEquals("UpdatedRecord1", records.get(0).getName(), "Updated record name mismatch");

        // Verify audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size(), "There should be 3 audit events");

        // Verify event details
        Main.AuditEvent event1 = auditEvents.get(0);
        Main.AuditEvent event2 = auditEvents.get(1);
        Main.AuditEvent event3 = auditEvents.get(2);

        assertEquals(Main.EventType.CREATE, event1.getType(), "Event 1 type mismatch");
        assertEquals(Main.EventType.UPDATE, event2.getType(), "Event 2 type mismatch");
        assertEquals(Main.EventType.DELETE, event3.getType(), "Event 3 type mismatch");

        assertEquals(resultCreate1.getValue().getId(), event1.getRecordId(), "Event 1 record ID mismatch");
        assertEquals(resultCreate1.getValue().getCode(), event1.getCode(), "Event 1 record code mismatch");
        assertEquals("FirstRecord", event1.getName(), "Event 1 record name mismatch");

        assertEquals(resultUpdate.getValue().getId(), event2.getRecordId(), "Event 2 record ID mismatch");
        assertEquals(resultUpdate.getValue().getCode(), event2.getCode(), "Event 2 record code mismatch");
        assertEquals("UpdatedRecord1", event2.getName(), "Event 2 record name mismatch");

        assertEquals(resultDelete.getValue().longValue(), event3.getRecordId(), "Event 3 record ID mismatch");
        assertEquals(resultCreate2.getValue().getCode(), event3.getCode(), "Event 3 record code mismatch");
        assertEquals("SecondRecord", event3.getName(), "Event 3 record name mismatch");
    }
}