import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Capture stdout content
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    // Setup and teardown methods to capture stdout
    public MainTest() {
        System.setOut(new PrintStream(outContent));
    }

    // Restore stdout after test execution
    public void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    public void test_main_prints_ok() {
        Main.main(new String[]{});
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // First creation should succeed
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Second creation with the same code in lowercase should fail with "duplicate"
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("abc", "First");
        assertTrue(result1.isOk());
        Main.Record record1 = result1.getValue();

        Main.Result<Main.Record> result2 = store.create("xyz", "Second");
        assertTrue(result2.isOk());
        Main.Record record2 = result2.getValue();

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Read records to verify updates and deletions
        Main.Result<Main.Record> readResultById1 = store.readById(record1.getId());
        assertTrue(readResultById1.isOk());
        assertEquals("Updated First", readResultById1.getValue().getName());

        Main.Result<Main.Record> readResultById2 = store.readById(record2.getId());
        assertFalse(readResultById2.isOk());
        assertEquals("not_found", readResultById2.getError());

        Main.Result<Main.Record> readResultByCode1 = store.readByCode("abc");
        assertTrue(readResultByCode1.isOk());
        assertEquals("Updated First", readResultByCode1.getValue().getName());

        Main.Result<Main.Record> readResultByCode2 = store.readByCode("xyz");
        assertFalse(readResultByCode2.isOk());
        assertEquals("not_found", readResultByCode2.getError());

        // List records with pagination
        Main.Page<Main.Record> listPage = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage.getTotal());
        assertEquals("abc", listPage.getItems().get(0).getCode());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());

        restoreStreams();
    }
}