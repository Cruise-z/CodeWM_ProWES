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

        // Reset stdout
        System.setOut(originalOut);

        // Assert output
        assertEquals("p10_crud_system_java OK\n", outputStream.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create duplicate record with different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> resultCreate1 = store.create("ABC", "First");
        Main.Result<Main.Record> resultCreate2 = store.create("DEF", "Second");
        
        // Update name of first record
        Main.Result<Main.Record> resultUpdate = store.updateName(resultCreate1.getValue().getId(), "Updated First");
        
        // Delete second record
        Main.Result<Boolean> resultDelete = store.delete(resultCreate2.getValue().getId());
        
        // Verify CRUD operations
        assertTrue(resultCreate1.isOk());
        assertTrue(resultCreate2.isOk());
        assertTrue(resultUpdate.isOk());
        assertTrue(resultDelete.isOk());

        // Verify audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        
        Main.AuditEvent create1 = auditEvents.get(0);
        Main.AuditEvent update1 = auditEvents.get(1);
        Main.AuditEvent delete1 = auditEvents.get(2);

        assertEquals(1, create1.getSeq());
        assertEquals(Main.EventType.CREATE, create1.getType());
        assertEquals(1, create1.getRecordId());
        assertEquals("ABC", create1.getCode());
        assertEquals("First", create1.getName());

        assertEquals(2, update1.getSeq());
        assertEquals(Main.EventType.UPDATE, update1.getType());
        assertEquals(1, update1.getRecordId());
        assertEquals("ABC", update1.getCode());
        assertEquals("Updated First", update1.getName());

        assertEquals(3, delete1.getSeq());
        assertEquals(Main.EventType.DELETE, delete1.getType());
        assertEquals(2, delete1.getRecordId());
        assertEquals("DEF", delete1.getCode());
        assertEquals("Second", delete1.getName());

        // Verify list operation
        Main.Page<Main.Record> page = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, page.getTotal());
        List<Main.Record> records = page.getItems();
        assertEquals(1, records.size());

        Main.Record updatedRecord = records.get(0);
        assertEquals(1, updatedRecord.getId());
        assertEquals("ABC", updatedRecord.getCode());
        assertEquals("Updated First", updatedRecord.getName());
    }
}