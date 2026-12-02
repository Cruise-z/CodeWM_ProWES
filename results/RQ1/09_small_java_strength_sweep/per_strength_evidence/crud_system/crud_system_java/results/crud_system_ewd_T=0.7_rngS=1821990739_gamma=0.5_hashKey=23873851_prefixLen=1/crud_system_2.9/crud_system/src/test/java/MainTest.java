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

        // Verify output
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
        Main.Result<Main.Record> resultCreate1 = store.create("XYZ", "FirstItem");
        Main.Record record1 = resultCreate1.getValue();
        Main.Result<Main.Record> resultCreate2 = store.create("PQR", "SecondItem");
        Main.Record record2 = resultCreate2.getValue();

        // Update name of first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedFirstItem");

        // Delete second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());

        // Verify CRUD operations
        assertTrue(resultUpdate.isOk());
        assertTrue(resultDelete.isOk());

        // List records
        Main.Page<Main.Record> page = store.list("", 0, Integer.MAX_VALUE);

        // Verify list results
        assertEquals(1, page.getTotal());
        assertEquals(1, page.getItems().size());
        Main.Record listedRecord = page.getItems().get(0);
        assertEquals(record1.getId(), listedRecord.getId());
        assertEquals("UpdatedFirstItem", listedRecord.getName());

        // Verify audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent createEvent1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(record1.getId(), createEvent1.getRecordId());
        assertEquals("XYZ", createEvent1.getCode());
        assertEquals("FirstItem", createEvent1.getName());

        Main.AuditEvent updateEvent = auditEvents.get(1);
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(record1.getId(), updateEvent.getRecordId());
        assertEquals("XYZ", updateEvent.getCode());
        assertEquals("UpdatedFirstItem", updateEvent.getName());

        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(record2.getId(), deleteEvent.getRecordId());
        assertEquals("PQR", deleteEvent.getCode());
        assertEquals("SecondItem", deleteEvent.getName());
    }
}