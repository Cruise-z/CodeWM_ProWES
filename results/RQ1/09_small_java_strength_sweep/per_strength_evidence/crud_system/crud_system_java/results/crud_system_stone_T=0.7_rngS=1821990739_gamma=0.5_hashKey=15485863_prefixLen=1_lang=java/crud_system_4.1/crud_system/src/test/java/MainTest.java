import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @Test
    public void test_main_prints_ok() {
        Main.main(new String[]{});
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertEquals(null, result1.getError());
        assertNotNull(result1.getValue());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
        assertNull(result2.getValue());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("CODE1", "First Record");
        assertTrue(result1.isOk());
        assertEquals(null, result1.getError());
        Main.Record record1 = result1.getValue();

        Main.Result<Main.Record> result2 = store.create("Code2", "Second Record");
        assertTrue(result2.isOk());
        assertEquals(null, result2.getError());
        Main.Record record2 = result2.getValue();

        // Read records by ID
        Main.Result<Main.Record> readResultById1 = store.readById(record1.getId());
        assertTrue(readResultById1.isOk());
        assertEquals(record1, readResultById1.getValue());

        Main.Result<Main.Record> readResultById2 = store.readById(record2.getId());
        assertTrue(readResultById2.isOk());
        assertEquals(record2, readResultById2.getValue());

        // Read records by Code
        Main.Result<Main.Record> readResultByCode1 = store.readByCode("CODE1");
        assertTrue(readResultByCode1.isOk());
        assertEquals(record1, readResultByCode1.getValue());

        Main.Result<Main.Record> readResultByCode2 = store.readByCode("Code2");
        assertTrue(readResultByCode2.isOk());
        assertEquals(record2, readResultByCode2.getValue());

        // Update record name
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals(null, updateResult.getError());
        assertEquals("Updated First Record", updateResult.getValue().getName());
        
        assertEquals("Updated First Record", record1.getName());  // Update reflected in record1 object

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // Read deleted record
        Main.Result<Main.Record> readResultByIdDeleted = store.readById(record2.getId());
        assertFalse(readResultByIdDeleted.isOk());
        assertEquals("not_found", readResultByIdDeleted.getError());
        
        Main.Result<Main.Record> readResultByCodeDeleted = store.readByCode("Code2");
        assertFalse(readResultByCodeDeleted.isOk());
        assertEquals("not_found", readResultByCodeDeleted.getError());
        
        // Pagination and Listing
        Main.Page<Main.Record> listPage = store.list("", 0, 10);
        assertEquals(1, listPage.getTotal());
        assertEquals(1, listPage.getItems().size());
        
        assertEquals("CODE1", listPage.getItems().get(0).getCode());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        
        assertEquals(4, auditEvents.size());
        
        assertEquals(1L, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("First Record", auditEvents.get(0).getName());
        
        assertEquals(2L, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(record2.getId(), auditEvents.get(1).getRecordId());
        assertEquals("Code2", auditEvents.get(1).getCode());
        assertEquals("Second Record", auditEvents.get(1).getName());
        
        assertEquals(3L, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(record1.getId(), auditEvents.get(2).getRecordId());
        assertEquals("CODE1", auditEvents.get(2).getCode());
        assertEquals("Updated First Record", auditEvents.get(2).getName());
        
        assertEquals(4L, auditEvents.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(record2.getId(), auditEvents.get(3).getRecordId());
        assertEquals("Code2", auditEvents.get(3).getCode());
        assertEquals("Second Record", auditEvents.get(3).getName());
    }
}