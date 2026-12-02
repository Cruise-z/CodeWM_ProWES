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

        // Verify CRUD operations
        assertTrue(createResult1.isOk());
        assertTrue(createResult2.isOk());
        assertTrue(updateResult.isOk());
        assertTrue(deleteResult.isOk());

        // Verify audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent createEvent1 = auditEvents.get(0);
        Main.AuditEvent updateEvent = auditEvents.get(1);
        Main.AuditEvent deleteEvent = auditEvents.get(2);

        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(1L, createEvent1.getSeq());
        assertEquals(1L, createEvent1.getRecordId());
        assertEquals("XYZ", createEvent1.getCode());
        assertEquals("Example", createEvent1.getName());

        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(2L, updateEvent.getSeq());
        assertEquals(1L, updateEvent.getRecordId());
        assertEquals("XYZ", updateEvent.getCode());
        assertEquals("Updated Example", updateEvent.getName());

        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(3L, deleteEvent.getSeq());
        assertEquals(2L, deleteEvent.getRecordId());
        assertEquals("UVW", deleteEvent.getCode());
        assertEquals("Test", deleteEvent.getName());

        // Verify list operation
        Main.Page<Main.Record> listPage = store.list("", 0, 10);
        assertEquals(1, listPage.getTotal());
        List<Main.Record> listedRecords = listPage.getItems();
        assertEquals(1, listedRecords.size());

        Main.Record listedRecord = listedRecords.get(0);
        assertEquals(1L, listedRecord.getId());
        assertEquals("XYZ", listedRecord.getCode());
        assertEquals("Updated Example", listedRecord.getName());
    }
}