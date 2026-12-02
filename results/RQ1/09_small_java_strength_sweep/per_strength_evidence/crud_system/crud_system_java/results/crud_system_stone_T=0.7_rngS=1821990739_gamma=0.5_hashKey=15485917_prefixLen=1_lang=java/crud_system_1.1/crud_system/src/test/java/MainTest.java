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

        // Reset System.out to original
        System.setOut(originalOut);

        // Assert output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());
        assertNotNull(firstCreateResult.getValue());

        // Attempt to create duplicate record with different case
        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertNull(secondCreateResult.getValue());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Record");
        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");
        assertTrue(firstCreateResult.isOk());
        assertTrue(secondCreateResult.isOk());

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstCreateResult.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("First Record", readByIdResult.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals("First Record", readByCodeResult.getValue().getName());

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(firstCreateResult.getValue().getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(secondCreateResult.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
    }
}