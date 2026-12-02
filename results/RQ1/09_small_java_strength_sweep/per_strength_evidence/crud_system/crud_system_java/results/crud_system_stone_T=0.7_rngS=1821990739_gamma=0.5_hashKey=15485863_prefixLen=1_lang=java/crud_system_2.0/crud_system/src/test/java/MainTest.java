import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call main method
        Main.main(new String[]{});

        // Restore System.out to its original value
        System.setOut(originalOut);

        // Assert that output is as expected
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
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
        Main.Result<Main.Record> result1 = store.create("XYZ", "First Record");
        assertTrue(result1.isOk());
        Main.Record record1 = result1.getValue();

        Main.Result<Main.Record> result2 = store.create("LMN", "Second Record");
        assertTrue(result2.isOk());
        Main.Record record2 = result2.getValue();

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // Read records by ID
        Main.Result<Main.Record> readResult1 = store.readById(record1.getId());
        assertTrue(readResult1.isOk());
        assertEquals("Updated First Record", readResult1.getValue().getName());

        Main.Result<Main.Record> readResult2 = store.readById(record2.getId());
        assertFalse(readResult2.isOk());
        assertEquals("not_found", readResult2.getError());

        // Read records by Code
        Main.Result<Main.Record> readCodeResult1 = store.readByCode("XYZ");
        assertTrue(readCodeResult1.isOk());
        assertEquals("Updated First Record", readCodeResult1.getValue().getName());

        Main.Result<Main.Record> readCodeResult2 = store.readByCode("LMN");
        assertFalse(readCodeResult2.isOk());
        assertEquals("not_found", readCodeResult2.getError());

        // List records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("XYZ", listResult.getItems().get(0).getCode());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());

        assertEquals(1L, auditEvents.get(0).getSeq());
        assertEquals(2L, auditEvents.get(1).getSeq());
        assertEquals(3L, auditEvents.get(2).getSeq());

        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals(record1.getId(), auditEvents.get(1).getRecordId());
        assertEquals(record2.getId(), auditEvents.get(2).getRecordId());

        assertEquals("XYZ", auditEvents.get(0).getCode());
        assertEquals("XYZ", auditEvents.get(1).getCode());
        assertEquals("LMN", auditEvents.get(2).getCode());

        assertEquals("First Record", auditEvents.get(0).getName());
        assertEquals("Updated First Record", auditEvents.get(1).getName());
        assertEquals("Second Record", auditEvents.get(2).getName());
    }
}