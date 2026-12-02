
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect stdout to capture output
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        // Call the main method
        Main.main(new String[]{});

        // Reset stdout
        System.setOut(originalOut);

        // Verify output
        assertEquals("p10_crud_system_java OK\n", outputStream.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Try to create a duplicate record with different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Read records by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(record1.getId());
        assertTrue(readByIdResult1.isOk());
        assertEquals("Updated First Record", readByIdResult1.getValue().getName());

        Main.Result<Main.Record> readByIdResult2 = store.readById(record2.getId());
        assertFalse(readByIdResult2.isOk());
        assertEquals("not_found", readByIdResult2.getError());

        // Read records by code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("CODE1");
        assertTrue(readByCodeResult1.isOk());
        assertEquals("Updated First Record", readByCodeResult1.getValue().getName());

        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("CODE2");
        assertFalse(readByCodeResult2.isOk());
        assertEquals("not_found", readByCodeResult2.getError());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Check audit events
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("First Record", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(record1.getId(), event2.getRecordId());
        assertEquals("CODE1", event2.getCode());
        assertEquals("Updated First Record", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals("CODE2", event3.getCode());
        assertEquals("Second Record", event3.getName());
    }
}