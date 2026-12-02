import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture Main.main output
        var outContent = new java.io.ByteArrayOutputStream();
        var oldOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[]{});

        // Restore standard out stream
        System.setOut(oldOut);

        // Verify captured output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Creating a record with code "ABC" should succeed
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());

        // Creating another record with code "abc" (same code normalized) should fail with "duplicate"
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Item");
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Item");

        // Verify creation
        assertTrue(createResult1.isOk());
        assertTrue(createResult2.isOk());

        // Read by ID for the first record
        Main.Result<Main.Record> readByIdResult = store.readById(createResult1.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("CODE1", readByIdResult.getValue().getCode());
        assertEquals("First Item", readByIdResult.getValue().getName());

        // Read by Code for the second record
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE2");
        assertTrue(readByCodeResult.isOk());
        assertEquals("CODE2", readByCodeResult.getValue().getCode());
        assertEquals("Second Item", readByCodeResult.getValue().getName());

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "Updated First Item");
        assertTrue(updateResult.isOk());
        assertEquals("CODE1", updateResult.getValue().getCode());
        assertEquals("Updated First Item", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());

        // Read by ID for the deleted record should result in "not_found"
        Main.Result<Main.Record> readByIdAfterDeleteResult = store.readById(createResult2.getValue().getId());
        assertFalse(readByIdAfterDeleteResult.isOk());
        assertEquals("not_found", readByIdAfterDeleteResult.getError());

        // List operation with empty query
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Item", listResult.getItems().get(0).getName());

        // Audit operation should have three events in order: CREATE, UPDATE, DELETE
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify Create Audit Event
        Main.AuditEvent createAudit = auditEvents.get(0);
        assertEquals(1, createAudit.getSeq());
        assertEquals(Main.EventType.CREATE, createAudit.getType());
        assertEquals(createResult1.getValue().getId(), createAudit.getRecordId());
        assertEquals("CODE1", createAudit.getCode());
        assertEquals("First Item", createAudit.getName());

        // Verify Update Audit Event
        Main.AuditEvent updateAudit = auditEvents.get(1);
        assertEquals(2, updateAudit.getSeq());
        assertEquals(Main.EventType.UPDATE, updateAudit.getType());
        assertEquals(updateResult.getValue().getId(), updateAudit.getRecordId());
        assertEquals("CODE1", updateAudit.getCode());
        assertEquals("Updated First Item", updateAudit.getName());

        // Verify Delete Audit Event
        Main.AuditEvent deleteAudit = auditEvents.get(2);
        assertEquals(3, deleteAudit.getSeq());
        assertEquals(Main.EventType.DELETE, deleteAudit.getType());
        assertEquals(deleteResult.getValue(), Boolean.TRUE);
        assertEquals(createResult2.getValue().getId(), deleteAudit.getRecordId());
        assertEquals("CODE2", deleteAudit.getCode());
        assertEquals("Second Item", deleteAudit.getName());
    }
}