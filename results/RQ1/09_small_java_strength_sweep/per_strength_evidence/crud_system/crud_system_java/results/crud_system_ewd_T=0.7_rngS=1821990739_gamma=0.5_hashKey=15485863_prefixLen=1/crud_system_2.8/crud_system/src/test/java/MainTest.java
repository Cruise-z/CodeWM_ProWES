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

    // Test main function prints the correct output
    @Test
    public void test_main_prints_ok() {
        Main.main(new String[]{});
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
        restoreStreams();
    }

    // Test duplicate rejection
    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    // Test CRUD operations, audit, and list functionality
    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("XYZ", "Example1");
        assertTrue(result1.isOk());
        assertEquals("XYZ", result1.getValue().getCode());

        Main.Result<Main.Record> result2 = store.create("LMN", "Example2");
        assertTrue(result2.isOk());
        assertEquals("LMN", result2.getValue().getCode());

        // Read by ID
        Main.Result<Main.Record> readResult1 = store.readById(result1.getValue().getId());
        assertTrue(readResult1.isOk());
        assertEquals("Example1", readResult1.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readResult2 = store.readByCode("LMN");
        assertTrue(readResult2.isOk());
        assertEquals("Example2", readResult2.getValue().getName());

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(result1.getValue().getId(), "UpdatedExample1");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedExample1", updateResult.getValue().getName());

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(result2.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Audit events
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());

        // List with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals("XYZ", listResult.getItems().get(0).getCode());

        // List with query
        Main.Page<Main.Record> filteredListResult = store.list("Updated", 0, Integer.MAX_VALUE);
        assertEquals(1, filteredListResult.getTotal());
        assertEquals("XYZ", filteredListResult.getItems().get(0).getCode());

        // Out of range pagination
        Main.Page<Main.Record> emptyListResult = store.list("", Integer.MAX_VALUE, Integer.MAX_VALUE);
        assertEquals(1, emptyListResult.getTotal());
        assertEquals(0, emptyListResult.getItems().size());
    }
}