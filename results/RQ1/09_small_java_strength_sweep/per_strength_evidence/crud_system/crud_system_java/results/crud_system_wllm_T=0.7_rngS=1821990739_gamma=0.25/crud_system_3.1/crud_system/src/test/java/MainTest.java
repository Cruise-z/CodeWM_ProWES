
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture Main.main output
        var oldOut = System.out;
        try {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
            System.setOut(new java.io.PrintStream(out));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", out.toString());
        } finally {
            System.setOut(oldOut); // Restore original stdout
        }
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Creating first record with code "ABC"
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());
        
        // Trying to create a second record with duplicate code "abc"
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Creating first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Item");
        assertTrue(createResult1.isOk());
        Main.Record firstRecord = createResult1.getValue();

        // Creating second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Item");
        assertTrue(createResult2.isOk());
        Main.Record secondRecord = createResult2.getValue();

        // Updating name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Item");
        assertTrue(updateResult.isOk());

        // Deleting the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // Reading updated first record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readRecordById = readByIdResult.getValue();
        assertEquals("Updated First Item", readRecordById.getName());

        // Reading second record by ID (should not found)
        Main.Result<Main.Record> readByIdNotFoundResult = store.readById(secondRecord.getId());
        assertFalse(readByIdNotFoundResult.isOk());
        assertEquals("not_found", readByIdNotFoundResult.getError());

        // Reading second record by code (should not found)
        Main.Result<Main.Record> readByCodeNotFoundResult = store.readByCode(secondRecord.getCode());
        assertFalse(readByCodeNotFoundResult.isOk());
        assertEquals("not_found", readByCodeNotFoundResult.getError());

        // Listing all records with pagination
        Main.Page<Main.Record> listPage = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage.getTotal());
        assertEquals(1, listPage.getItems().size());
        Main.Record listedRecord = listPage.getItems().get(0);
        assertEquals(firstRecord.getId(), listedRecord.getId());
        assertEquals(firstRecord.getCode(), listedRecord.getCode());
        assertEquals("Updated First Item", listedRecord.getName());

        // Checking audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Checking CREATE event
        Main.AuditEvent createAudit = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, createAudit.getType());
        assertEquals(firstRecord.getId(), createAudit.getRecordId());
        assertEquals(firstRecord.getCode(), createAudit.getCode());
        assertEquals(firstRecord.getName(), createAudit.getName());

        // Checking UPDATE event
        Main.AuditEvent updateAudit = auditEvents.get(1);
        assertEquals(Main.EventType.UPDATE, updateAudit.getType());
        assertEquals(firstRecord.getId(), updateAudit.getRecordId());
        assertEquals(firstRecord.getCode(), updateAudit.getCode());
        assertEquals("Updated First Item", updateAudit.getName());

        // Checking DELETE event
        Main.AuditEvent deleteAudit = auditEvents.get(2);
        assertEquals(Main.EventType.DELETE, deleteAudit.getType());
        assertEquals(secondRecord.getId(), deleteAudit.getRecordId());
        assertEquals(secondRecord.getCode(), deleteAudit.getCode());
        assertEquals(secondRecord.getName(), deleteAudit.getName());
    }
}