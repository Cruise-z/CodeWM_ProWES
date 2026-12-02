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
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(outputStream, true, StandardCharsets.UTF_8);
        System.setOut(out);

        // Execute main method
        Main.main(new String[]{});

        // Verify output
        String expectedOutput = "p10_crud_system_java OK\n";
        assertEquals(expectedOutput, outputStream.toString());

        // Reset stdout
        System.setOut(System.out);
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
        
        // Create records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        Main.Record record1 = createResult1.getValue();
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        Main.Record record2 = createResult2.getValue();
        
        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated Name1");
        Main.Record updatedRecord1 = updateResult.getValue();
        
        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());

        // Verify CRUD operations
        assertTrue(createResult1.isOk());
        assertNotNull(record1);
        assertTrue(createResult2.isOk());
        assertNotNull(record2);
        assertTrue(updateResult.isOk());
        assertNotNull(updatedRecord1);
        assertTrue(deleteResult.isOk());
        
        // Verify audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());

        // Verify list with pagination
        Main.Page<Main.Record> listPage = store.list("", 0, 10);
        List<Main.Record> records = listPage.getItems();
        int totalCount = listPage.getTotal();
        assertEquals(1, totalCount); // One record after deletion
        assertNotNull(records);
        assertEquals(1, records.size()); // Paginated result
        assertEquals(record1.getId(), records.get(0).getId());
    }
}