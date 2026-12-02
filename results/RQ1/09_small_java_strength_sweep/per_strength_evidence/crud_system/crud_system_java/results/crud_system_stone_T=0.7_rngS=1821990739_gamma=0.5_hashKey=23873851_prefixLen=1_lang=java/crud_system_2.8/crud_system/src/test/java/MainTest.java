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
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(outputStream, true, StandardCharsets.UTF_8);
        System.setOut(out);

        // Execute main method
        Main.main(new String[]{});

        // Verify stdout output
        String expectedOutput = "p10_crud_system_java OK\n";
        assertEquals(expectedOutput, outputStream.toString());

        // Reset stdout
        System.setOut(System.out);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        
        // Attempt to create a duplicate record (case-insensitive)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("abc", "First");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();
        
        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("def", "Second");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();
        
        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First");
        assertTrue(updateResult.isOk());
        
        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> records = listResult.getItems();
        assertEquals(1, records.size());
        Main.Record listedRecord = records.get(0);
        assertEquals(record1.getId(), listedRecord.getId());
        assertEquals("abc", listedRecord.getCode());
        assertEquals("Updated First", listedRecord.getName());
        
        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("abc", event1.getCode());
        assertEquals("First", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(record1.getId(), event2.getRecordId());
        assertEquals("abc", event2.getCode());
        assertEquals("Updated First", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals("def", event3.getCode());
        assertEquals("Second", event3.getName());
    }
}