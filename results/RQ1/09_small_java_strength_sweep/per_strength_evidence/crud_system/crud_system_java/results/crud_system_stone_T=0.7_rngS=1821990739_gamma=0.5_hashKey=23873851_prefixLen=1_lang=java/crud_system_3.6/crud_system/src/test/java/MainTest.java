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
        assertTrue(result1.isOk(), "First create should be successful");

        // Attempt to create a duplicate
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk(), "Duplicate create should fail");
        assertNotNull(result2.getError(), "Duplicate create should return an error");
        assertEquals("duplicate", result2.getError(), "Duplicate error tag should be \"duplicate\"");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        long id1 = createResult1.getValue().getId();
        long id2 = createResult2.getValue().getId();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated Name1");
        Main.Record updatedRecord = updateResult.getValue();

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(id2);

        // Verify CRUD operations
        assertTrue(createResult1.isOk(), "First create should be successful");
        assertTrue(createResult2.isOk(), "Second create should be successful");
        assertTrue(updateResult.isOk(), "Update should be successful");
        assertNotNull(updatedRecord, "Updated record should not be null");
        assertEquals("Updated Name1", updatedRecord.getName(), "Updated name should match");
        assertTrue(deleteResult.isOk(), "Delete should be successful");

        // Verify list operation
        Main.Page<Main.Record> listPage = store.list("", 0, 20);
        List<Main.Record> listItems = listPage.getItems();
        int listTotal = listPage.getTotal();

        assertEquals(1, listItems.size(), "List should contain one item");
        assertEquals(1, listTotal, "List total should be 1");
        Main.Record listedRecord = listItems.get(0);
        assertEquals(updatedRecord.getId(), listedRecord.getId(), "Listed record ID should match updated record ID");

        // Verify audit log
        List<Main.AuditEvent> auditLog = store.audit();
        assertEquals(3, auditLog.size(), "Audit log should contain 3 events");

        Main.AuditEvent event1 = auditLog.get(0);
        Main.AuditEvent event2 = auditLog.get(1);
        Main.AuditEvent event3 = auditLog.get(2);

        // Verify CREATE event
        assertEquals(1, event1.getSeq(), "First audit event sequence should be 1");
        assertEquals(Main.EventType.CREATE, event1.getType(), "First audit event type should be CREATE");
        assertEquals(id1, event1.getRecordId(), "First audit event ID should match first record ID");
        assertEquals("CODE1", event1.getCode(), "First audit event code should match first record code");
        assertEquals("Name1", event1.getName(), "First audit event name should match first record name");

        // Verify UPDATE event
        assertEquals(2, event2.getSeq(), "Second audit event sequence should be 2");
        assertEquals(Main.EventType.UPDATE, event2.getType(), "Second audit event type should be UPDATE");
        assertEquals(updatedRecord.getId(), event2.getRecordId(), "Second audit event ID should match updated record ID");
        assertEquals(updatedRecord.getCode(), event2.getCode(), "Second audit event code should match updated record code");
        assertEquals(updatedRecord.getName(), event2.getName(), "Second audit event name should match updated record name");

        // Verify DELETE event
        assertEquals(3, event3.getSeq(), "Third audit event sequence should be 3");
        assertEquals(Main.EventType.DELETE, event3.getType(), "Third audit event type should be DELETE");
        assertEquals(id2, event3.getRecordId(), "Third audit event ID should match second record ID");
        assertEquals("CODE2", event3.getCode(), "Third audit event code should match second record code");
        assertEquals("Name2", event3.getName(), "Third audit event name should match second record name");
    }
}