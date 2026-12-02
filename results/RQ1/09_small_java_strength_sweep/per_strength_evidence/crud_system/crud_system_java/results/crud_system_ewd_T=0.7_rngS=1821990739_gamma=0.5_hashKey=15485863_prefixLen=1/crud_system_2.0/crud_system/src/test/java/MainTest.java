import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final var originalOut = System.out;
        final var baos = new java.io.ByteArrayOutputStream();
        final var newOut = new java.io.PrintStream(baos);
        System.setOut(newOut);

        // Call the main method
        Main.main(new String[]{});

        // Restore the original standard output
        System.setOut(originalOut);

        // Assert that the printed string is as expected
        assertEquals("p10_crud_system_java OK\n", baos.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create second record with a case-insensitive duplicate code
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "First Record");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Second Record");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Update name of the first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(resultUpdate.isOk());
        Main.Record updatedRecord1 = resultUpdate.getValue();
        assertEquals("Updated First Record", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        // Read records to verify changes
        Main.Result<Main.Record> resultReadById1 = store.readById(record1.getId());
        assertTrue(resultReadById1.isOk());
        assertEquals(updatedRecord1, resultReadById1.getValue());

        Main.Result<Main.Record> resultReadById2 = store.readById(record2.getId());
        assertFalse(resultReadById2.isOk());
        assertEquals("not_found", resultReadById2.getError());

        Main.Result<Main.Record> resultReadByCode1 = store.readByCode("CODE1");
        assertTrue(resultReadByCode1.isOk());
        assertEquals(updatedRecord1, resultReadByCode1.getValue());

        Main.Result<Main.Record> resultReadByCode2 = store.readByCode("CODE2");
        assertFalse(resultReadByCode2.isOk());
        assertEquals("not_found", resultReadByCode2.getError());

        // List records to verify pagination and sorting
        Main.Page<Main.Record> listPage1 = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage1.getTotal());
        assertEquals(1, listPage1.getItems().size());
        assertEquals(updatedRecord1, listPage1.getItems().get(0));

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
    }
}