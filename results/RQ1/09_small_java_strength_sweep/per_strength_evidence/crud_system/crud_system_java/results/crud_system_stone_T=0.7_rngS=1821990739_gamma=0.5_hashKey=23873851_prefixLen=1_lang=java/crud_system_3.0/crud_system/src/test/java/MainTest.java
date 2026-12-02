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

        // Execute Main.main
        Main.main(new String[]{});

        // Verify stdout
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

        // Attempt to create duplicate code with different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Example1");
        Main.Record record1 = createResult1.getValue();
        Main.Result<Main.Record> createResult2 = store.create("uvw", "Example2");
        Main.Record record2 = createResult2.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated Example1");
        Main.Record updatedRecord1 = updateResult.getValue();

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());

        // Verify reads
        Main.Result<Main.Record> readResult1 = store.readById(record1.getId());
        Main.Record readRecord1 = readResult1.getValue();
        Main.Result<Main.Record> readResult2 = store.readById(record2.getId());
        assertFalse(readResult2.isOk());

        // Verify list
        Main.Page<Main.Record> listPage = store.list("", 0, 10);
        List<Main.Record> listItems = listPage.getItems();
        assertEquals(1, listItems.size());
        assertEquals(updatedRecord1, listItems.get(0));

        // Verify audit
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("XYZ", event1.getCode());
        assertEquals("Example1", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(record1.getId(), event2.getRecordId());
        assertEquals("XYZ", event2.getCode());
        assertEquals("Updated Example1", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals("uvw", event3.getCode());
        assertEquals("Example2", event3.getName());
    }
}