import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture Main.main output
        var outContent = new java.io.ByteArrayOutputStream();
        var oldOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[]{});

        // Restore standard out stream
        System.setOut(oldOut);

        // Verify captured output from Main.main
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());

        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create Records
        Main.Result<Main.Record> create1 = store.create("CODE1", "First Item");
        Main.Record record1 = create1.getValue();
        assertNotNull(record1);

        Main.Result<Main.Record> create2 = store.create("CODE2", "Second Item");
        Main.Record record2 = create2.getValue();
        assertNotNull(record2);

        // Read by Id
        Main.Result<Main.Record> readById = store.readById(record1.getId());
        assertTrue(readById.isOk());
        assertEquals(record1, readById.getValue());

        // Read by Code
        Main.Result<Main.Record> readByCode = store.readByCode("CODE1");
        assertTrue(readByCode.isOk());
        assertEquals(record1, readByCode.getValue());

        // Update Name
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Item");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord = updateResult.getValue();
        assertNotNull(updatedRecord);
        assertEquals("Updated First Item", updatedRecord.getName());

        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertFalse(store.readById(record2.getId()).isOk());

        // List with pagination
        Main.Page<Main.Record> listPage = store.list("", 0, 10);
        assertEquals(2, listPage.getTotal());
        assertEquals(updatedRecord, listPage.getItems().get(0));

        // Audit events
        var auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent auditCreate1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(record1.getId(), auditCreate1.getRecordId());
        assertEquals("CODE1", auditCreate1.getCode());
        assertEquals("First Item", auditCreate1.getName());

        Main.AuditEvent auditUpdate1 = auditEvents.get(1);
        assertEquals(Main.EventType.UPDATE, auditUpdate1.getType());
        assertEquals(record1.getId(), auditUpdate1.getRecordId());
        assertEquals("CODE1", auditUpdate1.getCode());
        assertEquals("Updated First Item", auditUpdate1.getName());

        Main.AuditEvent auditDelete2 = auditEvents.get(2);
        assertEquals(Main.EventType.DELETE, auditDelete2.getType());
        assertEquals(record2.getId(), auditDelete2.getRecordId());
        assertEquals("CODE2", auditDelete2.getCode());
        assertEquals("Second Item", auditDelete2.getName());
    }
}