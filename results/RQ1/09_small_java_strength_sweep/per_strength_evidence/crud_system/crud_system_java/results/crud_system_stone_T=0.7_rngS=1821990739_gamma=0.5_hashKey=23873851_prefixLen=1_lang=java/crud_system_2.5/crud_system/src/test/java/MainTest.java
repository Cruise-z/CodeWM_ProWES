import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture System.out
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        PrintStream old = System.out;
        System.setOut(ps);

        // Execute Main.main
        Main.main(new String[0]);

        // Reset System.out
        System.setOut(old);

        // Verify the printed output
        assertEquals("p10_crud_system_java OK\n", os.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // First create should be successful
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        
        // Second create with duplicate code (case-insensitive) should fail
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        Main.Result<Main.Record> createResult2 = store.create("DEF", "Second");
        
        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "Updated First");
        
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

        Main.AuditEvent event1 = auditEvents.get(0);
        Main.AuditEvent event2 = auditEvents.get(1);
        Main.AuditEvent event3 = auditEvents.get(2);

        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals("ABC", event1.getCode());
        assertEquals("First", event1.getName());

        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals("ABC", event2.getCode());
        assertEquals("Updated First", event2.getName());

        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals("DEF", event3.getCode());
        assertEquals("Second", event3.getName());

        // Verify list function
        Main.Page<Main.Record> pageResult = store.list("", 0, 10);
        assertEquals(1, pageResult.getTotal());
        List<Main.Record> records = pageResult.getItems();
        assertEquals(1, records.size());

        Main.Record record = records.get(0);
        assertEquals(1, record.getId());
        assertEquals("ABC", record.getCode());
        assertEquals("Updated First", record.getName());
    }
}