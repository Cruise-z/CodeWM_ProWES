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

        // Assert that the output matches the expected string
        assertEquals("p10_crud_system_java OK\n", outContent.toString());

        // Reset System.out
        System.setOut(System.out);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        // Attempt to create a duplicate record with different case
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Alpha");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        Main.Result<Main.Record> createResult2 = store.create("uvw", "Beta");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "AlphaUpdated");
        assertTrue(updateResult.isOk());
        assertEquals("AlphaUpdated", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // Verify reads reflect state
        Main.Result<Main.Record> readByIdResult = store.readById(createResult1.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("AlphaUpdated", readByIdResult.getValue().getName());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ");
        assertTrue(readByCodeResult.isOk());
        assertEquals("AlphaUpdated", readByCodeResult.getValue().getName());

        // List with pagination and filtering
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("AlphaUpdated", listResult.getItems().get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(createResult1.getValue().getId(), auditEvents.get(0).getRecordId());
        assertEquals("XYZ", auditEvents.get(0).getCode());
        assertEquals("Alpha", auditEvents.get(0).getName());

        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(createResult2.getValue().getId(), auditEvents.get(1).getRecordId());
        assertEquals("uvw", auditEvents.get(1).getCode());
        assertEquals("Beta", auditEvents.get(1).getName());

        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(createResult1.getValue().getId(), auditEvents.get(2).getRecordId());
        assertEquals("XYZ", auditEvents.get(2).getCode());
        assertEquals("AlphaUpdated", auditEvents.get(2).getName());
    }
}