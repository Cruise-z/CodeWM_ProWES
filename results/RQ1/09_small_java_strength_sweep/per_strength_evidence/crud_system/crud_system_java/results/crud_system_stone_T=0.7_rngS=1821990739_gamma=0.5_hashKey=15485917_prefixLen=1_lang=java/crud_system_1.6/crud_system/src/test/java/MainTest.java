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

        Main.main(new String[]{});

        // Assert output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());

        // Reset System.out
        System.setOut(originalOut);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // First creation should succeed
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Second creation with duplicate code should fail
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        assertTrue(createResult1.isOk());
        assertTrue(createResult2.isOk());

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(createResult1.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("CODE1", readByIdResult.getValue().getCode());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE2");
        assertTrue(readByCodeResult.isOk());
        assertEquals("Second Record", readByCodeResult.getValue().getName());

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        Main.AuditEvent auditCreate1 = auditEvents.get(0);
        assertEquals(1, auditCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(createResult1.getValue().getId(), auditCreate1.getRecordId());
        assertEquals("CODE1", auditCreate1.getCode());
        assertEquals("First Record", auditCreate1.getName());

        Main.AuditEvent auditCreate2 = auditEvents.get(1);
        assertEquals(2, auditCreate2.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate2.getType());
        assertEquals(createResult2.getValue().getId(), auditCreate2.getRecordId());
        assertEquals("CODE2", auditCreate2.getCode());
        assertEquals("Second Record", auditCreate2.getName());

        Main.AuditEvent auditUpdate = auditEvents.get(2);
        assertEquals(3, auditUpdate.getSeq());
        assertEquals(Main.EventType.UPDATE, auditUpdate.getType());
        assertEquals(createResult1.getValue().getId(), auditUpdate.getRecordId());
        assertEquals("CODE1", auditUpdate.getCode());
        assertEquals("Updated First Record", auditUpdate.getName());

        Main.AuditEvent auditDelete = auditEvents.get(3);
        assertEquals(4, auditDelete.getSeq());
        assertEquals(Main.EventType.DELETE, auditDelete.getType());
        assertEquals(createResult2.getValue().getId(), auditDelete.getRecordId());
        assertEquals("CODE2", auditDelete.getCode());
        assertEquals("Second Record", auditDelete.getName());
    }
}