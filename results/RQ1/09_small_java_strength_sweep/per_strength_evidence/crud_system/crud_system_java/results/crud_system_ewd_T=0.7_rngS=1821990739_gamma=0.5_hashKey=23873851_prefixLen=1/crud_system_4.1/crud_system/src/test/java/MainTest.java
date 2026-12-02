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

        // Verify captured output
        String expectedOutput = "p10_crud_system_java OK\n";
        assertEquals(expectedOutput, outContent.toString(StandardCharsets.UTF_8));
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create a duplicate (case-insensitive)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> createResult1 = store.create("REC01", "FirstRecord");
        Main.Record record1 = createResult1.getValue();
        assertNotNull(record1);
        assertEquals(1L, record1.getId());

        Main.Result<Main.Record> createResult2 = store.create("REC02", "SecondRecord");
        Main.Record record2 = createResult2.getValue();
        assertNotNull(record2);
        assertEquals(2L, record2.getId());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedRecord1");
        Main.Record updatedRecord1 = updateResult.getValue();
        assertNotNull(updatedRecord1);
        assertEquals("UpdatedRecord1", updatedRecord1.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.getValue());

        // Verify audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(1L, event1.getRecordId());
        assertEquals("REC01", event1.getCode());
        assertEquals("FirstRecord", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(2L, event2.getRecordId());
        assertEquals("REC02", event2.getCode());
        assertEquals("SecondRecord", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(2L, event3.getRecordId());
        assertEquals("REC02", event3.getCode());
        assertEquals("SecondRecord", event3.getName());

        // Verify list operation
        Main.Page<Main.Record> listPage = store.list("", 0, Integer.MAX_VALUE);
        List<Main.Record> records = listPage.getItems();
        assertEquals(1, records.size());

        Main.Record listedRecord1 = records.get(0);
        assertNotNull(listedRecord1);
        assertEquals(1L, listedRecord1.getId());
        assertEquals("REC01", listedRecord1.getCode());
        assertEquals("UpdatedRecord1", listedRecord1.getName());

        int totalCount = listPage.getTotal();
        assertEquals(1, totalCount);

        // Verify detailed search
        Main.Page<Main.Record> searchByNamePage = store.list("UpdatedRecord1", 0, Integer.MAX_VALUE);
        List<Main.Record> searchedByName = searchByNamePage.getItems();
        assertEquals(1, searchedByName.size());

        Main.Page<Main.Record> searchByCodePage = store.list("REC01", 0, Integer.MAX_VALUE);
        List<Main.Record> searchedByCode = searchByCodePage.getItems();
        assertEquals(1, searchedByCode.size());

        // Verify offset and limit functionality
        Main.Page<Main.Record> limitedList = store.list("", 0, 0);
        List<Main.Record> limitedListItems = limitedList.getItems();
        assertEquals(0, limitedListItems.size());

        Main.Page<Main.Record> outOfRangeList = store.list("", 2, Integer.MAX_VALUE);
        List<Main.Record> outOfRangeListItems = outOfRangeList.getItems();
        assertEquals(0, outOfRangeListItems.size());

        Main.Page<Main.Record> invalidOffsetList = store.list("", -1, Integer.MAX_VALUE);
        List<Main.Record> invalidOffsetListItems = invalidOffsetList.getItems();
        assertEquals(0, invalidOffsetListItems.size());

        Main.Page<Main.Record> invalidLimitList = store.list("", 0, -1);
        List<Main.Record> invalidLimitListItems = invalidLimitList.getItems();
        assertEquals(0, invalidLimitListItems.size());
    }
}