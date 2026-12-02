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
        
        // Attempt to create duplicate record
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();
        
        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();
        
        // Update name of first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk());
        Main.Record updatedRecord1 = resultUpdate.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());
        
        // Delete second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        
        // Read updated record by id
        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        Main.Record readRecordById = resultReadById.getValue();
        assertEquals(record1.getId(), readRecordById.getId());
        assertEquals("UpdatedName1", readRecordById.getName());
        
        // Read by code after deletion
        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE2");
        assertFalse(resultReadByCode.isOk());
        assertEquals("not_found", resultReadByCode.getError());
        
        // List all records
        Main.Page<Main.Record> page = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, page.getTotal());
        assertEquals(1, page.getItems().size());
        Main.Record listedRecord = page.getItems().get(0);
        assertEquals(record1.getId(), listedRecord.getId());
        assertEquals("UpdatedName1", listedRecord.getName());
        
        // Audit events
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());
        
        Main.AuditEvent createAudit = audits.get(0);
        assertEquals(1, createAudit.getSeq());
        assertEquals(Main.EventType.CREATE, createAudit.getType());
        assertEquals(record1.getId(), createAudit.getRecordId());
        assertEquals("CODE1", createAudit.getCode());
        assertEquals("Name1", createAudit.getName());
        
        Main.AuditEvent updateAudit = audits.get(1);
        assertEquals(2, updateAudit.getSeq());
        assertEquals(Main.EventType.UPDATE, updateAudit.getType());
        assertEquals(record1.getId(), updateAudit.getRecordId());
        assertEquals("CODE1", updateAudit.getCode());
        assertEquals("UpdatedName1", updateAudit.getName());
        
        Main.AuditEvent deleteAudit = audits.get(2);
        assertEquals(3, deleteAudit.getSeq());
        assertEquals(Main.EventType.DELETE, deleteAudit.getType());
        assertEquals(record2.getId(), deleteAudit.getRecordId());
        assertEquals("CODE2", deleteAudit.getCode());
        assertEquals("Name2", deleteAudit.getName());
    }
}