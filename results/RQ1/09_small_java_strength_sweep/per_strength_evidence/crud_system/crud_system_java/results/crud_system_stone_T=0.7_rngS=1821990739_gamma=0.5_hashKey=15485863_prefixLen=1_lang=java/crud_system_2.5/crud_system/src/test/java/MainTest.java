import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        final StringBuilder output = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) {
                output.append((char) b);
            }
        }));

        Main.main(new String[]{});
        assertEquals("p10_crud_system_java OK\n", output.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("CODE1", "First Record");
        assertTrue(result1.isOk());
        Main.Record record1 = result1.getValue();

        Main.Result<Main.Record> result2 = store.create("CODE2", "Second Record");
        assertTrue(result2.isOk());
        Main.Record record2 = result2.getValue();

        // Read records by ID
        Main.Result<Main.Record> readResult1 = store.readById(record1.getId());
        assertTrue(readResult1.isOk());
        assertEquals(record1, readResult1.getValue());

        Main.Result<Main.Record> readResult2 = store.readById(record2.getId());
        assertTrue(readResult2.isOk());
        assertEquals(record2, readResult2.getValue());

        // Read records by Code
        Main.Result<Main.Record> readResultByCode1 = store.readByCode("CODE1");
        assertTrue(readResultByCode1.isOk());
        assertEquals(record1, readResultByCode1.getValue());

        Main.Result<Main.Record> readResultByCode2 = store.readByCode("CODE2");
        assertTrue(readResultByCode2.isOk());
        assertEquals(record2, readResultByCode2.getValue());

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read deleted record
        Main.Result<Main.Record> readDeletedResult = store.readById(record2.getId());
        assertFalse(readDeletedResult.isOk());
        assertEquals("not_found", readDeletedResult.getError());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("First Record", auditEvents.get(0).getName());
        
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(record2.getId(), auditEvents.get(1).getRecordId());
        assertEquals("CODE2", auditEvents.get(1).getCode());
        assertEquals("Second Record", auditEvents.get(1).getName());
        
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(record1.getId(), auditEvents.get(2).getRecordId());
        assertEquals("CODE1", auditEvents.get(2).getCode());
        assertEquals("Updated First Record", auditEvents.get(2).getName());
    }
}