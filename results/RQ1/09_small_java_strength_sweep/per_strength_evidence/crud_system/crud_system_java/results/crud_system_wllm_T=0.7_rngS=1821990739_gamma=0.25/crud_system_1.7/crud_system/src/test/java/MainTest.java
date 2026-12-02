import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Capture the stdout to verify the output of Main.main
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));

        Main.main(new String[]{});

        // Verify that the output matches the expected string exactly
        String expectedOutput = "p10_crud_system_java OK\n";
        assertEquals(expectedOutput, out.toString());

        // Reset the system output to its original state
        System.setOut(System.out);
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // First create operation with code "ABC"
        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());

        // Second create operation with code "abc" which is a duplicate of "ABC"
        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Record");
        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");

        // Verify create results
        assertTrue(firstCreateResult.isOk());
        assertTrue(secondCreateResult.isOk());

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstCreateResult.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("CODE1", readByIdResult.getValue().getCode());
        assertEquals("First Record", readByIdResult.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals("CODE1", readByCodeResult.getValue().getCode());
        assertEquals("First Record", readByCodeResult.getValue().getName());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(firstCreateResult.getValue().getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(secondCreateResult.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify CREATE event for first record
        Main.AuditEvent firstCreateAudit = auditEvents.get(0);
        assertEquals(1, firstCreateAudit.getSeq());
        assertEquals(Main.EventType.CREATE, firstCreateAudit.getType());
        assertEquals(firstCreateResult.getValue().getId(), firstCreateAudit.getRecordId());
        assertEquals("CODE1", firstCreateAudit.getCode());
        assertEquals("First Record", firstCreateAudit.getName());

        // Verify CREATE event for second record
        Main.AuditEvent secondCreateAudit = auditEvents.get(1);
        assertEquals(2, secondCreateAudit.getSeq());
        assertEquals(Main.EventType.CREATE, secondCreateAudit.getType());
        assertEquals(secondCreateResult.getValue().getId(), secondCreateAudit.getRecordId());
        assertEquals("CODE2", secondCreateAudit.getCode());
        assertEquals("Second Record", secondCreateAudit.getName());

        // Verify UPDATE event for first record
        Main.AuditEvent updateAudit = auditEvents.get(2);
        assertEquals(3, updateAudit.getSeq());
        assertEquals(Main.EventType.UPDATE, updateAudit.getType());
        assertEquals(firstCreateResult.getValue().getId(), updateAudit.getRecordId());
        assertEquals("CODE1", updateAudit.getCode());
        assertEquals("Updated First Record", updateAudit.getName());
    }
}