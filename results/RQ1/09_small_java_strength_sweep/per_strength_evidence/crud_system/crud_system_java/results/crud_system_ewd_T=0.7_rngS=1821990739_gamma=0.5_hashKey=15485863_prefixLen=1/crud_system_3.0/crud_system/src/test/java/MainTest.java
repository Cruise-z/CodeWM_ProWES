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
        assertEquals("First", result1.getValue().getName());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    // Test CRUD operations, audit, and list functionality
    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("Code1", "Name1");
        assertTrue(result1.isOk());
        assertEquals("Name1", result1.getValue().getName());
        long id1 = result1.getValue().getId();

        Main.Result<Main.Record> result2 = store.create("Code2", "Name2");
        assertTrue(result2.isOk());
        assertEquals("Name2", result2.getValue().getName());
        long id2 = result2.getValue().getId();

        // Read by ID
        Main.Result<Main.Record> readResult1 = store.readById(id1);
        assertTrue(readResult1.isOk());
        assertEquals("Name1", readResult1.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readResultByCode1 = store.readByCode("Code1");
        assertTrue(readResultByCode1.isOk());
        assertEquals("Name1", readResultByCode1.getValue().getName());

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(id1, "UpdatedName1");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedName1", updateResult.getValue().getName());

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List with query
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(2, listResult.getTotal());
        assertEquals(2, listResult.getItems().size());
        assertEquals("Code1", listResult.getItems().get(0).getCode());
        assertEquals("Code1", listResult.getItems().get(0).getCode());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());

        assertEquals(id1, auditEvents.get(2).getRecordId());
        assertEquals(id2, auditEvents.get(3).getRecordId());

        assertEquals("Code1", auditEvents.get(2).getCode());
        assertEquals("Code1", auditEvents.get(3).getCode());

        assertEquals("Name1", auditEvents.get(2).getName());
        assertEquals("Name2", auditEvents.get(3).getName());
    }
}