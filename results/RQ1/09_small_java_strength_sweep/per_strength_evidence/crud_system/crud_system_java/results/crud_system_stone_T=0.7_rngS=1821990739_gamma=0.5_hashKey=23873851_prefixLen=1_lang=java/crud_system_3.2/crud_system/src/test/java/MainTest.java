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

        // Invoke main
        Main.main(new String[0]);

        // Reset stdout
        System.setOut(originalOut);

        // Verify output
        String expectedOutput = "p10_crud_system_java OK\n";
        assertEquals(expectedOutput, outContent.toString(), "Incorrect stdout output");
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk(), "First create should succeed");

        // Attempt to create duplicate record
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk(), "Second create should fail due to duplication");
        assertEquals("duplicate", result2.getError(), "Duplicate error message mismatch");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createResult1 = store.create("abc", "First");
        Main.Record record1 = createResult1.getValue();
        assertNotNull(record1, "First record should be non-null");

        Main.Result<Main.Record> createResult2 = store.create("def", "Second");
        Main.Record record2 = createResult2.getValue();
        assertNotNull(record2, "Second record should be non-null");

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First");
        Main.Record updatedRecord1 = updateResult.getValue();
        assertNotNull(updatedRecord1, "Updated record should be non-null");
        assertEquals("Updated First", updatedRecord1.getName(), "Updated name mismatch");

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk(), "Delete should succeed");

        // Verify read operations
        Main.Result<Main.Record> readResult1 = store.readById(record1.getId());
        Main.Record readRecord1 = readResult1.getValue();
        assertNotNull(readRecord1, "Read record by id should be non-null");

        Main.Result<Main.Record> readResult2 = store.readByCode("abc");
        Main.Record readRecord2 = readResult2.getValue();
        assertNotNull(readRecord2, "Read record by code should be non-null");

        // Verify list operation
        Main.Page<Main.Record> listPage = store.list("", 0, 10);
        List<Main.Record> listItems = listPage.getItems();
        assertEquals(1, listPage.getTotal(), "Total items in list mismatch");
        assertEquals(1, listItems.size(), "List items size mismatch");
        assertEquals(record1.getId(), listItems.get(0).getId(), "List item id mismatch");

        // Verify audit operations
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size(), "Audit size mismatch");

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, event1.getType(), "Event 1 type mismatch");
        assertEquals(record1.getId(), event1.getRecordId(), "Event 1 record id mismatch");
        assertEquals(record1.getCode(), event1.getCode(), "Event 1 record code mismatch");
        assertEquals(record1.getName(), event1.getName(), "Event 1 record name mismatch");

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(Main.EventType.UPDATE, event2.getType(), "Event 2 type mismatch");
        assertEquals(updatedRecord1.getId(), event2.getRecordId(), "Event 2 record id mismatch");
        assertEquals(updatedRecord1.getCode(), event2.getCode(), "Event 2 record code mismatch");
        assertEquals(updatedRecord1.getName(), event2.getName(), "Event 2 record name mismatch");

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(Main.EventType.DELETE, event3.getType(), "Event 3 type mismatch");
        assertEquals(record2.getId(), event3.getRecordId(), "Event 3 record id mismatch");
        assertEquals(record2.getCode(), event3.getCode(), "Event 3 record code mismatch");
        assertEquals(record2.getName(), event3.getName(), "Event 3 record name mismatch");
    }
}