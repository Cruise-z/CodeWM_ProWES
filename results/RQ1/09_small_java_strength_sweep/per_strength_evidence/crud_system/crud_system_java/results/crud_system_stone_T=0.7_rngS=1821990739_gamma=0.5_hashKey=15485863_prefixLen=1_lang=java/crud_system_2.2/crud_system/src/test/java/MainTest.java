import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        final StringBuilder output = new StringBuilder();
        final PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(new OutputStream() {
                @Override
                public void write(int b) {
                    output.append((char) b);
                }
            }));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", output.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        
        // Attempt to create second record with code "abc" (should be rejected as duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertTrue(!result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Update name of the first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk());

        // Delete the second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());

        // Read records to verify updates
        Main.Result<Main.Record> resultReadById1 = store.readById(record1.getId());
        assertTrue(resultReadById1.isOk());
        assertEquals("UpdatedName1", resultReadById1.getValue().getName());

        Main.Result<Main.Record> resultReadById2 = store.readById(record2.getId());
        assertTrue(!resultReadById2.isOk());
        assertEquals("not_found", resultReadById2.getError());

        // Read records by code
        Main.Result<Main.Record> resultReadByCode1 = store.readByCode("CODE1");
        assertTrue(resultReadByCode1.isOk());
        assertEquals("UpdatedName1", resultReadByCode1.getValue().getName());

        Main.Result<Main.Record> resultReadByCode2 = store.readByCode("CODE2");
        assertTrue(!resultReadByCode2.isOk());
        assertEquals("not_found", resultReadByCode2.getError());

        // List records with query
        Main.Page<Main.Record> page = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, page.getTotal());
        List<Main.Record> items = page.getItems();
        assertEquals(1, items.size());
        assertEquals("CODE1", items.get(0).getCode());
        assertEquals("UpdatedName1", items.get(0).getName());

        // Audit events
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());
        assertEquals(Main.EventType.CREATE, audits.get(0).getType());
        assertEquals(Main.EventType.UPDATE, audits.get(1).getType());
        assertEquals(Main.EventType.DELETE, audits.get(2).getType());

        assertEquals(record1.getId(), audits.get(0).getRecordId());
        assertEquals(record1.getCode(), audits.get(0).getCode());
        assertEquals("Name1", audits.get(0).getName());

        assertEquals(record1.getId(), audits.get(1).getRecordId());
        assertEquals(record1.getCode(), audits.get(1).getCode());
        assertEquals("UpdatedName1", audits.get(1).getName());

        assertEquals(record2.getId(), audits.get(2).getRecordId());
        assertEquals(record2.getCode(), audits.get(2).getCode());
        assertEquals(record2.getName(), audits.get(2).getName());
    }
}