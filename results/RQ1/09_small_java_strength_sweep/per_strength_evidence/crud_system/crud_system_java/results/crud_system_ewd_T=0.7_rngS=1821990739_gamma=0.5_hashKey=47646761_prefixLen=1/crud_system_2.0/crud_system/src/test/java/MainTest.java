
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
        try {
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", outputStream.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        // Attempt to create duplicate record with different case
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());
        long id1 = createResult1.getValue().getId();

        Main.Result<Main.Record> createResult2 = store.create("XYZ", "Second");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());
        long id2 = createResult2.getValue().getId();

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertEquals("ABC", readByIdResult.getValue().getCode());
        assertEquals("First", readByIdResult.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ");
        assertTrue(readByCodeResult.isOk());
        assertEquals("XYZ", readByCodeResult.getValue().getCode());
        assertEquals("Second", readByCodeResult.getValue().getName());

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated First");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First", updateResult.getValue().getName());

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals("ABC", auditEvents.get(0).getCode());
        assertEquals("XYZ", auditEvents.get(1).getCode());
        assertEquals("ABC", auditEvents.get(2).getCode());
        assertEquals("XYZ", auditEvents.get(3).getCode());
        assertEquals("First", auditEvents.get(0).getName());
        assertEquals("Second", auditEvents.get(1).getName());
        assertEquals("Updated First", auditEvents.get(2).getName());
        assertEquals("Second", auditEvents.get(3).getName());

        // List records with pagination
        Main.Page<Main.Record> pageResult = store.list("", 0, 10);
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getItems().size());
        assertEquals("ABC", pageResult.getItems().get(0).getCode());
        assertEquals("Updated First", pageResult.getItems().get(0).getName());
    }
}