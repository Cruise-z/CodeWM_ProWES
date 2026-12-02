import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[]{});

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
        System.setOut(System.out); // Reset System.out to default
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        Main.Result<Main.Record> createResult2 = store.create("code2", "Name2");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(createResult1.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("Name1", readByIdResult.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("code2");
        assertTrue(readByCodeResult.isOk());
        assertEquals("Name2", readByCodeResult.getValue().getName());

        // Update Name
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedName1", updateResult.getValue().getName());

        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List Records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals("UpdatedName1", listResult.getItems().get(0).getName());

        // Audit Events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals("code2", auditEvents.get(1).getCode());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals("UpdatedName1", auditEvents.get(2).getName());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals("code2", auditEvents.get(3).getCode());
    }
}