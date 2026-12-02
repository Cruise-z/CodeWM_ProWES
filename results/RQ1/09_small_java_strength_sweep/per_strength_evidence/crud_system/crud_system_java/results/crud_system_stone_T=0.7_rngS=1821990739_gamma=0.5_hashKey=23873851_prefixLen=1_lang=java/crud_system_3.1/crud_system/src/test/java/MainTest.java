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
        assertEquals(expectedOutput, outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());

        // Attempt to create a duplicate record with different case
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        long id1 = createResult1.getValue().getId();
        long id2 = createResult2.getValue().getId();

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "UpdatedName1");
        assertTrue(updateResult.isOk());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Check CREATE events
        Main.AuditEvent createEvent1 = auditEvents.get(0);
        Main.AuditEvent createEvent2 = auditEvents.get(1);
        assertEquals(1L, createEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(2L, createEvent2.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent2.getType());

        // Check UPDATE event
        Main.AuditEvent updateEvent = auditEvents.get(2);
        assertEquals(3L, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());

        // Verify list operation
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        List<Main.Record> records = listResult.getItems();
        assertEquals(1, records.size());

        // Verify record details
        Main.Record record = records.get(0);
        assertEquals(id1, record.getId());
        assertEquals("CODE1", record.getCode());
        assertEquals("UpdatedName1", record.getName());
    }
}