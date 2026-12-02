import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture Main.main output
        var outContent = new java.io.ByteArrayOutputStream();
        var originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[]{});

        // Restore standard out stream
        System.setOut(originalOut);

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
        Main.Record updatedRecord1 = updateResult.getValue();
        assertNotNull(updatedRecord1);
        assertEquals("Updated First Item", updatedRecord1.getName());

        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertFalse(store.readById(record2.getId()).isOk());

        // List with pagination
        Main.Page<Main.Record> listPage = store.list("", 0, 10);
        assertEquals(1, listPage.getTotal());
        assertEquals(updatedRecord1, listPage.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("First Item", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(updatedRecord1.getId(), event2.getRecordId());
        assertEquals("CODE1", event2.getCode());
        assertEquals("Updated First Item", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals("CODE2", event3.getCode());
        assertEquals("Second Item", event3.getName());
    }
}