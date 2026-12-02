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
        assertNotNull(result1.getValue());

        // Attempt to create a duplicate record (case-insensitive)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        
        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "UpdatedName1");

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());

        // Verify read operations
        Main.Result<Main.Record> readResult1 = store.readById(createResult1.getValue().getId());
        Main.Result<Main.Record> readResult2 = store.readById(createResult2.getValue().getId());
        Main.Result<Main.Record> readResultByCode = store.readByCode("CODE1");
        
        assertTrue(readResult1.isOk());
        assertEquals("UpdatedName1", readResult1.getValue().getName());
        
        assertFalse(readResult2.isOk());
        assertEquals("not_found", readResult2.getError());

        assertTrue(readResultByCode.isOk());
        assertEquals("UpdatedName1", readResultByCode.getValue().getName());

        // Verify list operation
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("UpdatedName1", listResult.getItems().get(0).getName());

        // Verify audit log
        List<Main.AuditEvent> auditLog = store.audit();
        assertEquals(3, auditLog.size());

        Main.AuditEvent event1 = auditLog.get(0);
        Main.AuditEvent event2 = auditLog.get(1);
        Main.AuditEvent event3 = auditLog.get(2);

        assertEquals(1, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(createResult1.getValue().getId(), event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("Name1", event1.getName());

        assertEquals(2, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(updateResult.getValue().getId(), event2.getRecordId());
        assertEquals("CODE1", event2.getCode());
        assertEquals("UpdatedName1", event2.getName());

        assertEquals(3, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(deleteResult.getValue(), Boolean.TRUE);
        assertEquals(createResult2.getValue().getId(), event3.getRecordId());
        assertEquals("CODE2", event3.getCode());
        assertEquals("Name2", event3.getName());
    }
}