import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture stdout
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        // Invoke main
        Main.main(new String[]{});

        // Restore stdout and verify output
        System.setOut(originalOut);
        assertEquals("p10_crud_system_java OK\n", outputStream.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk());

        // Attempt to create duplicate record
        Main.Result<Main.Record> createSecondResult = store.create("abc", "Second");
        assertFalse(createSecondResult.isOk());
        assertEquals("duplicate", createSecondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createFirstResult = store.create("CODE1", "First Record");
        assertTrue(createFirstResult.isOk());
        Main.Record firstRecord = createFirstResult.getValue();

        Main.Result<Main.Record> createSecondResult = store.create("CODE2", "Second Record");
        assertTrue(createSecondResult.isOk());
        Main.Record secondRecord = createSecondResult.getValue();

        // Read by ID
        Main.Result<Main.Record> readFirstByIdResult = store.readById(firstRecord.getId());
        assertTrue(readFirstByIdResult.isOk());
        assertEquals(firstRecord, readFirstByIdResult.getValue());

        // Read by Code
        Main.Result<Main.Record> readFirstByCodeResult = store.readByCode(firstRecord.getCode());
        assertTrue(readFirstByCodeResult.isOk());
        assertEquals(firstRecord, readFirstByCodeResult.getValue());

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(firstRecord.getId(), listResult.getItems().get(0).getId());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Verify audit events
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
    }
}