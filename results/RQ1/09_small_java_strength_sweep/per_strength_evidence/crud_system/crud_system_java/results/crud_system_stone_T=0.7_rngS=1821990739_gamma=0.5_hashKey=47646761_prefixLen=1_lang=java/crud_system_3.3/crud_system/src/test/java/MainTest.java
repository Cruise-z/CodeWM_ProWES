import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream oldOut = System.out;
        try {
            System.setOut(new PrintStream(baos));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", baos.toString());
        } finally {
            System.setOut(oldOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());

        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create Records
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("XYZ", "Second");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Read By Id
        Main.Result<Main.Record> readByIdResult1 = store.readById(record1.getId());
        assertTrue(readByIdResult1.isOk());
        assertEquals(record1, readByIdResult1.getValue());

        // Read By Code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("ABC");
        assertTrue(readByCodeResult1.isOk());
        assertEquals(record1, readByCodeResult1.getValue());

        // Update Name
        Main.Result<Main.Record> updateResult1 = store.updateName(record1.getId(), "UpdatedFirst");
        assertTrue(updateResult1.isOk());
        assertEquals("UpdatedFirst", updateResult1.getValue().getName());

        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // List All Records
        Main.Page<Main.Record> pageResult = store.list("", 0, 10);
        assertEquals(1, pageResult.getTotal());
        assertEquals("UpdatedFirst", pageResult.getItems().get(0).getName());

        // Audit Events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals("ABC", auditEvents.get(0).getCode());
        assertEquals("XYZ", auditEvents.get(1).getCode());
        assertEquals("UpdatedFirst", auditEvents.get(2).getName());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
    }
}