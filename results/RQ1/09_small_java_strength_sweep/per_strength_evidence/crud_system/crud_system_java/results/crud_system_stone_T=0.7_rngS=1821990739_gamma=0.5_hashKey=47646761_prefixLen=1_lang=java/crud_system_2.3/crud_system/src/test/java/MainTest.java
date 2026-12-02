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
        Main.Result<Main.Record> readByIdResult1 = store.readById(id1);
        assertTrue(readByIdResult1.isOk());
        assertEquals("ABC", readByIdResult1.getValue().getCode());
        assertEquals("First", readByIdResult1.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("XYZ");
        assertTrue(readByCodeResult1.isOk());
        assertEquals("XYZ", readByCodeResult1.getValue().getCode());
        assertEquals("Second", readByCodeResult1.getValue().getName());

        // Update Name
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated First");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First", updateResult.getValue().getName());

        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Verify delete by ID
        Main.Result<Main.Record> deletedReadResult = store.readById(id2);
        assertFalse(deletedReadResult.isOk());
        assertEquals("not_found", deletedReadResult.getError());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("ABC", listResult.getItems().get(0).getCode());
        assertEquals("Updated First", listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(1, auditEvents.get(0).getRecordId());
        assertEquals("ABC", auditEvents.get(0).getCode());
        assertEquals("First", auditEvents.get(0).getName());

        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(2, auditEvents.get(1).getRecordId());
        assertEquals("XYZ", auditEvents.get(1).getCode());
        assertEquals("Second", auditEvents.get(1).getName());

        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
        assertEquals(2, auditEvents.get(2).getRecordId());
        assertEquals("XYZ", auditEvents.get(2).getCode());
        assertEquals("Second", auditEvents.get(2).getName());
    }
}