
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final PrintStream standardOut = System.out;
        try {
            ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
            System.setOut(new PrintStream(outputStreamCaptor));

            // Call the main method
            Main.main(new String[]{});

            // Verify the output
            assertEquals("p10_crud_system_java OK\n", outputStreamCaptor.toString());
        } finally {
            // Reset the standard output
            System.setOut(standardOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());
        assertNotNull(firstResult.getValue());

        // Attempt to create a second record with code "abc" (should be rejected as a duplicate)
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertNotNull(secondResult.getError());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> firstResult = store.create("CODE1", "First Record");
        Main.Result<Main.Record> secondResult = store.create("code2", "Second Record");
        assertTrue(firstResult.isOk());
        assertTrue(secondResult.isOk());

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstResult.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("CODE1", readByIdResult.getValue().getCode());
        assertEquals("First Record", readByIdResult.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("code2");
        assertTrue(readByCodeResult.isOk());
        assertEquals("code2", readByCodeResult.getValue().getCode());
        assertEquals("Second Record", readByCodeResult.getValue().getName());

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(firstResult.getValue().getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondResult.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Verify list function with pagination and filtering
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        // Check the first audit event
        Main.AuditEvent firstAudit = auditEvents.get(0);
        assertEquals(1L, firstAudit.getSeq());
        assertEquals(Main.EventType.CREATE, firstAudit.getType());
        assertEquals(firstResult.getValue().getId(), firstAudit.getRecordId());
        assertEquals("CODE1", firstAudit.getCode());
        assertEquals("First Record", firstAudit.getName());

        // Check the second audit event
        Main.AuditEvent secondAudit = auditEvents.get(1);
        assertEquals(2L, secondAudit.getSeq());
        assertEquals(Main.EventType.CREATE, secondAudit.getType());
        assertEquals(secondResult.getValue().getId(), secondAudit.getRecordId());
        assertEquals("code2", secondAudit.getCode());
        assertEquals("Second Record", secondAudit.getName());

        // Check the third audit event
        Main.AuditEvent thirdAudit = auditEvents.get(2);
        assertEquals(3L, thirdAudit.getSeq());
        assertEquals(Main.EventType.UPDATE, thirdAudit.getType());
        assertEquals(firstResult.getValue().getId(), thirdAudit.getRecordId());
        assertEquals("CODE1", thirdAudit.getCode());
        assertEquals("Updated First Record", thirdAudit.getName());

        // Check the fourth audit event
        Main.AuditEvent fourthAudit = auditEvents.get(3);
        assertEquals(4L, fourthAudit.getSeq());
        assertEquals(Main.EventType.DELETE, fourthAudit.getType());
        assertEquals(secondResult.getValue().getId(), fourthAudit.getRecordId());
        assertEquals("code2", fourthAudit.getCode());
        assertEquals("Second Record", fourthAudit.getName());
    }
}