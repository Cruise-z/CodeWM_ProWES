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

        // Call Main.main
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
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create duplicate record
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("XYZ", "Second");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First", updateResult.getValue().getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("Updated First", readByIdResult.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("ABC");
        assertTrue(readByCodeResult.isOk());
        assertEquals("Updated First", readByCodeResult.getValue().getName());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals("Updated First", listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals("ABC", auditEvents.get(0).getCode());
        assertEquals("First", auditEvents.get(0).getName());

        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(record2.getId(), auditEvents.get(1).getRecordId());
        assertEquals("XYZ", auditEvents.get(1).getCode());
        assertEquals("Second", auditEvents.get(1).getName());

        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(record1.getId(), auditEvents.get(2).getRecordId());
        assertEquals("ABC", auditEvents.get(2).getCode());
        assertEquals("Updated First", auditEvents.get(2).getName());
    }
}