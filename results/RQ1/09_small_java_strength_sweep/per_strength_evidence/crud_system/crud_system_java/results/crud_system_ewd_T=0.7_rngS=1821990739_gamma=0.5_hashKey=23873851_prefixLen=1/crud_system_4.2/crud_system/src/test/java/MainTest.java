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
        
        // First creation should be successful
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Second creation with duplicate code (case-insensitive)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> createResult1 = store.create("abc1", "FirstRecord");
        Main.Record record1 = createResult1.getValue();
        Main.Result<Main.Record> createResult2 = store.create("abc2", "SecondRecord");
        Main.Record record2 = createResult2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedFirstRecord");

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());

        // Verify audit log
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        Main.AuditEvent event2 = auditEvents.get(1);
        Main.AuditEvent event3 = auditEvents.get(2);

        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals(record1.getCode(), event1.getCode());
        assertEquals(record1.getName(), event1.getName());

        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(record1.getId(), event2.getRecordId());
        assertEquals(record1.getCode(), event2.getCode());
        assertEquals(updateResult.getValue().getName(), event2.getName());

        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals(record2.getCode(), event3.getCode());
        assertEquals(record2.getName(), event3.getName());

        // Verify list method
        Main.Page<Main.Record> pageResultAll = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, pageResultAll.getTotal());
        List<Main.Record> records = pageResultAll.getItems();
        assertEquals(1, records.size());

        Main.Page<Main.Record> pageResultFiltered = store.list("firstrecord", 0, Integer.MAX_VALUE);
        assertEquals(1, pageResultFiltered.getTotal());
        List<Main.Record> filteredRecords = pageResultFiltered.getItems();
        assertEquals(1, filteredRecords.size());

        Main.Page<Main.Record> pageResultEmpty = store.list("nonexistent", 0, Integer.MAX_VALUE);
        assertEquals(0, pageResultEmpty.getTotal());
        List<Main.Record> emptyRecords = pageResultEmpty.getItems();
        assertEquals(0, emptyRecords.size());

        // Verify records
        Main.Record finalRecord1 = records.get(0);
        Main.Record finalRecordFiltered1 = filteredRecords.get(0);

        assertEquals(record1.getId(), finalRecord1.getId());
        assertEquals(record1.getCode(), finalRecord1.getCode());
        assertEquals(updateResult.getValue().getName(), finalRecord1.getName());

        assertEquals(record1.getId(), finalRecordFiltered1.getId());
        assertEquals(record1.getCode(), finalRecordFiltered1.getCode());
        assertEquals(updateResult.getValue().getName(), finalRecordFiltered1.getName());
    }
}