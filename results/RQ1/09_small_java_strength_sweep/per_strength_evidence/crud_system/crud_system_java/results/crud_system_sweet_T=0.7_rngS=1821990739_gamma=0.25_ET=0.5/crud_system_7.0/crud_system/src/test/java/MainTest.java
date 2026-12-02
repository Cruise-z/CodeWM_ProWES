import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect stdout to capture print output
        var outContent = new java.io.ByteArrayOutputStream();
        var originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Restore standard out stream
        System.setOut(originalOut);

        // Verify captured output against expected output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Creating first record (ABC)
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());

        // Creating second record (abc), expected to be duplicate
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create Records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Item");
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Item");
        Main.Record record2 = createResult2.getValue();

        // Read by Id
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(record1.getId(), readByIdResult.getValue().getId());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(record1.getId(), readByCodeResult.getValue().getId());

        // Update Name
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Item");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Item", updateResult.getValue().getName());

        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Audit events verification
        Main.AuditEvent create1Event = store.audit().get(0);
        assertEquals(Main.EventType.CREATE, create1Event.getType());
        assertEquals(record1.getId(), create1Event.getRecordId());
        assertEquals("CODE1", create1Event.getCode());
        assertEquals("First Item", create1Event.getName());

        Main.AuditEvent create2Event = store.audit().get(1);
        assertEquals(Main.EventType.CREATE, create2Event.getType());
        assertEquals(record2.getId(), create2Event.getRecordId());
        assertEquals("CODE2", create2Event.getCode());
        assertEquals("Second Item", create2Event.getName());

        Main.AuditEvent updateEvent = store.audit().get(2);
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(record1.getId(), updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("Updated First Item", updateEvent.getName());

        Main.AuditEvent deleteEvent = store.audit().get(3);
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(record2.getId(), deleteEvent.getRecordId());
        assertEquals("CODE2", deleteEvent.getCode());
        assertEquals("Second Item", deleteEvent.getName());

        // List with pagination verification
        Main.Page<Main.Record> listPage = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage.getTotal()); // 1 remaining item after deleted
        assertEquals(record1.getId(), listPage.getItems().get(0).getId());

        Main.Page<Main.Record> listFilteredPage = store.list("updated", 0, Integer.MAX_VALUE);
        assertEquals(1, listFilteredPage.getTotal());
        assertEquals(record1.getId(), listFilteredPage.getItems().get(0).getId());

        Main.Page<Main.Record> listEmptyPage = store.list("NonExisting", 0, Integer.MAX_VALUE);
        assertEquals(0, listEmptyPage.getTotal());
        assertTrue(listEmptyPage.getItems().isEmpty());
    }
}