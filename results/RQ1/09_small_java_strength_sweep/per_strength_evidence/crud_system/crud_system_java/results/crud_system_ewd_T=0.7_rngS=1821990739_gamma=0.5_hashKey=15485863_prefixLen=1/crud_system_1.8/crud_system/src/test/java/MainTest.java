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
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Read records by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(record1.getId());
        assertTrue(readByIdResult1.isOk());
        assertEquals(record1, readByIdResult1.getValue());

        Main.Result<Main.Record> readByIdResult2 = store.readById(record2.getId());
        assertTrue(readByIdResult2.isOk());
        assertEquals(record2, readByIdResult2.getValue());

        // Read records by Code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("CODE1");
        assertTrue(readByCodeResult1.isOk());
        assertEquals(record1, readByCodeResult1.getValue());

        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("CODE2");
        assertTrue(readByCodeResult2.isOk());
        assertEquals(record2, readByCodeResult2.getValue());

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(record1.getId(), listResult.getItems().get(0).getId());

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