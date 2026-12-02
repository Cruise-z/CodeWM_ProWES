import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture stdout
        final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        final PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        // Execute main method
        Main.main(new String[]{});

        // Reset stdout
        System.setOut(originalOut);

        // Verify the output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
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

        // Create records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Example");
        Main.Result<Main.Record> createResult2 = store.create("UVW", "Test");

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "Updated Example");

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());

        // Verify audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify audit event sequences
        Main.AuditEvent event1 = auditEvents.get(0);
        Main.AuditEvent event2 = auditEvents.get(1);
        Main.AuditEvent event3 = auditEvents.get(2);

        assertEquals(1, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(2, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(3, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());

        // Verify list operation
        Main.Page<Main.Record> listPage = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage.getTotal());
        List<Main.Record> listedItems = listPage.getItems();
        assertNotNull(listedItems);
        assertEquals(1, listedItems.size());

        // Verify the content of listed record after update
        Main.Record listedRecord = listedItems.get(0);
        assertEquals(updateResult.getValue().getId(), listedRecord.getId());
        assertEquals(updateResult.getValue().getCode(), listedRecord.getCode());
        assertEquals(updateResult.getValue().getName(), listedRecord.getName());
    }
}