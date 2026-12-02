import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture stdout
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        // Invoke main
        Main.main(new String[]{});

        // Restore stdout and verify output
        System.setOut(originalOut);
        assertEquals("p10_crud_system_java OK\n", outputStream.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create a duplicate record with different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> result1 = store.create("CODE1", "Name1");
        assertTrue(result1.isOk());
        Main.Record record1 = result1.getValue();

        Main.Result<Main.Record> result2 = store.create("CODE2", "Name2");
        assertTrue(result2.isOk());
        Main.Record record2 = result2.getValue();

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedName1", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Read records to verify updates and deletions
        Main.Result<Main.Record> readResult1 = store.readById(record1.getId());
        assertTrue(readResult1.isOk());
        assertEquals("UpdatedName1", readResult1.getValue().getName());

        Main.Result<Main.Record> readResult2 = store.readById(record2.getId());
        assertFalse(readResult2.isOk());
        assertEquals("not_found", readResult2.getError());

        // List all records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals("UpdatedName1", listResult.getItems().get(0).getName());

        // Verify audit events
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
    }
}