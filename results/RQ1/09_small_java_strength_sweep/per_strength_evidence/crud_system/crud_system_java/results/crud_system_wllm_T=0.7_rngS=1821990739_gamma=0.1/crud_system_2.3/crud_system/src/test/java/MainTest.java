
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

        // Execute main method
        Main.main(new String[]{});

        // Restore standard output stream
        System.setOut(originalOut);

        // Verify output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create a second record with code "abc" (should be rejected)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());
        long id1 = createResult1.getValue().getId();

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());
        long id2 = createResult2.getValue().getId();

        // Read by ID
        Main.Result<Main.Record> readResult1 = store.readById(id1);
        assertTrue(readResult1.isOk());
        assertNotNull(readResult1.getValue());
        assertEquals(id1, readResult1.getValue().getId());
        assertEquals("CODE1", readResult1.getValue().getCode());
        assertEquals("First Record", readResult1.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readResult2 = store.readByCode("CODE2");
        assertTrue(readResult2.isOk());
        assertNotNull(readResult2.getValue());
        assertEquals(id2, readResult2.getValue().getId());
        assertEquals("CODE2", readResult2.getValue().getCode());
        assertEquals("Second Record", readResult2.getValue().getName());

        // Update name of first record
        Main.Result<Main.Record> updateResult1 = store.updateName(id1, "Updated First Record");
        assertTrue(updateResult1.isOk());
        assertNotNull(updateResult1.getValue());
        assertEquals(id1, updateResult1.getValue().getId());
        assertEquals("CODE1", updateResult1.getValue().getCode());
        assertEquals("Updated First Record", updateResult1.getValue().getName());

        // Delete second record
        Main.Result<Boolean> deleteResult2 = store.delete(id2);
        assertTrue(deleteResult2.isOk());
        assertNotNull(deleteResult2.getValue());
        assertTrue(deleteResult2.getValue());

        // Verify list method
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(id1, listResult.getItems().get(0).getId());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Verify audit method
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify CREATE event for first record
        Main.AuditEvent createAudit1 = auditEvents.get(0);
        assertEquals(1L, createAudit1.getSeq());
        assertEquals(Main.EventType.CREATE, createAudit1.getType());
        assertEquals(id1, createAudit1.getRecordId());
        assertEquals("CODE1", createAudit1.getCode());
        assertEquals("First Record", createAudit1.getName());

        // Verify UPDATE event for first record
        Main.AuditEvent updateAudit1 = auditEvents.get(1);
        assertEquals(2L, updateAudit1.getSeq());
        assertEquals(Main.EventType.UPDATE, updateAudit1.getType());
        assertEquals(id1, updateAudit1.getRecordId());
        assertEquals("CODE1", updateAudit1.getCode());
        assertEquals("Updated First Record", updateAudit1.getName());

        // Verify DELETE event for second record
        Main.AuditEvent deleteAudit2 = auditEvents.get(2);
        assertEquals(3L, deleteAudit2.getSeq());
        assertEquals(Main.EventType.DELETE, deleteAudit2.getType());
        assertEquals(id2, deleteAudit2.getRecordId());
        assertEquals("CODE2", deleteAudit2.getCode());
        assertEquals("Second Record", deleteAudit2.getName());
    }
}