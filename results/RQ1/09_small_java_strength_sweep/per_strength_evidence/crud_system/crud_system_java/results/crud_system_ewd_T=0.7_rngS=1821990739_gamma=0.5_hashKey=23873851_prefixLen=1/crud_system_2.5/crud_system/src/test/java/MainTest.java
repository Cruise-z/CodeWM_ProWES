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
        Main.Result<Main.Record> resultCreate1 = store.create("XYZ", "First");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("uvw", "Second");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Update name of first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "Updated First");
        assertTrue(resultUpdate.isOk());

        // Delete second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());

        // Verify audit log
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        Main.AuditEvent event1 = audits.get(0);
        assertEquals(1, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("XYZ", event1.getCode());
        assertEquals("First", event1.getName());

        Main.AuditEvent event2 = audits.get(1);
        assertEquals(2, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(record1.getId(), event2.getRecordId());
        assertEquals("XYZ", event2.getCode());
        assertEquals("Updated First", event2.getName());

        Main.AuditEvent event3 = audits.get(2);
        assertEquals(3, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals("uvw", event3.getCode());
        assertEquals("Second", event3.getName());

        // List all records
        Main.Page<Main.Record> page = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, page.getTotal());
        assertEquals(1, page.getItems().size());

        Main.Record listedRecord = page.getItems().get(0);
        assertEquals(record1.getId(), listedRecord.getId());
        assertEquals("XYZ", listedRecord.getCode());
        assertEquals("Updated First", listedRecord.getName());

        // Filtered list by code
        Main.Page<Main.Record> filteredPageByCode = store.list("xyz", 0, Integer.MAX_VALUE);
        assertEquals(1, filteredPageByCode.getTotal());
        assertEquals(1, filteredPageByCode.getItems().size());

        // Filtered list by name
        Main.Page<Main.Record> filteredPageByName = store.list("updated", 0, Integer.MAX_VALUE);
        assertEquals(1, filteredPageByName.getTotal());
        assertEquals(1, filteredPageByName.getItems().size());

        // Paginated list
        Main.Page<Main.Record> paginatedPage = store.list("", 0, 1);
        assertEquals(1, paginatedPage.getTotal());
        assertEquals(1, paginatedPage.getItems().size());

        // Out-of-range pagination
        Main.Page<Main.Record> outOfRangePage = store.list("", 1, Integer.MAX_VALUE);
        assertEquals(1, outOfRangePage.getTotal());
        assertEquals(0, outOfRangePage.getItems().size());

        // Invalid pagination
        Main.Page<Main.Record> invalidPagination = store.list("", -1, -1);
        assertEquals(0, invalidPagination.getTotal());
        assertEquals(0, invalidPagination.getItems().size());

        // Verify read by ID
        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        Main.Record readRecordById = resultReadById.getValue();
        assertNotNull(readRecordById);
        assertEquals(record1.getId(), readRecordById.getId());
        assertEquals("XYZ", readRecordById.getCode());
        assertEquals("Updated First", readRecordById.getName());

        // Verify read by Code
        Main.Result<Main.Record> resultReadByCode = store.readByCode("xyz");
        assertTrue(resultReadByCode.isOk());
        Main.Record readRecordByCode = resultReadByCode.getValue();
        assertNotNull(readRecordByCode);
        assertEquals(record1.getId(), readRecordByCode.getId());
        assertEquals("XYZ", readRecordByCode.getCode());
        assertEquals("Updated First", readRecordByCode.getName());
    }
}