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

        // First create with "ABC"
        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());

        // Then try to create with "abc"
        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> create1Result = store.create("code1", "First Item");
        Main.Record firstRecord = create1Result.getValue();
        assertNotNull(firstRecord);

        Main.Result<Main.Record> create2Result = store.create("code2", "Second Item");
        Main.Record secondRecord = create2Result.getValue();
        assertNotNull(secondRecord);

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Item");
        Main.Record updatedFirstRecord = updateResult.getValue();
        assertNotNull(updatedFirstRecord);
        assertEquals("Updated First Item", updatedFirstRecord.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // Read records by Id and Code
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        Main.Record readByIdRecord = readByIdResult.getValue();
        assertNotNull(readByIdRecord);
        assertEquals(updatedFirstRecord.getCode(), readByIdRecord.getCode());
        assertEquals(updatedFirstRecord.getName(), readByIdRecord.getName());

        Main.Result<Main.Record> readByCodeResult = store.readByCode(firstRecord.getCode());
        Main.Record readByCodeRecord = readByCodeResult.getValue();
        assertNotNull(readByCodeRecord);
        assertEquals(readByIdRecord.getId(), readByCodeRecord.getId());

        // List with pagination
        Main.Page<Main.Record> listPage = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage.getTotal());
        assertEquals(updatedFirstRecord.getCode(), listPage.getItems().get(0).getCode());
        assertEquals(updatedFirstRecord.getName(), listPage.getItems().get(0).getName());

        // Check audit events
        var auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent firstAudit = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, firstAudit.getType());
        assertEquals(firstRecord.getId(), firstAudit.getRecordId());
        assertEquals(firstRecord.getCode(), firstAudit.getCode());
        assertEquals(firstRecord.getName(), firstAudit.getName());

        Main.AuditEvent secondAudit = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, secondAudit.getType());
        assertEquals(secondRecord.getId(), secondAudit.getRecordId());
        assertEquals(secondRecord.getCode(), secondAudit.getCode());
        assertEquals(secondRecord.getName(), secondAudit.getName());

        Main.AuditEvent thirdAudit = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, thirdAudit.getType());
        assertEquals(firstRecord.getId(), thirdAudit.getRecordId());
        assertEquals(updatedFirstRecord.getCode(), thirdAudit.getCode());
        assertEquals(updatedFirstRecord.getName(), thirdAudit.getName());

        Main.AuditEvent fourthAudit = new Main.AuditEvent(4, Main.EventType.DELETE, secondRecord.getId(), secondRecord.getCode(), secondRecord.getName());
        Main.AuditEvent fifthAudit = new Main.AuditEvent(5, Main.EventType.DELETE, firstRecord.getId(), firstRecord.getCode(), updatedFirstRecord.getName());

        // Additional asserts for remaining CRUD operation auditing (Delete)
        Main.Result<Boolean> finalDeleteResult = store.delete(firstRecord.getId());
        assertTrue(finalDeleteResult.isOk());

        var finalAuditEvents = store.audit();
        assertEquals(4, finalAuditEvents.size());

        Main.AuditEvent lastAudit = finalAuditEvents.get(3);
        assertEquals(Main.EventType.DELETE, lastAudit.getType());
        assertEquals(firstRecord.getId(), lastAudit.getRecordId());
        assertEquals(firstRecord.getCode(), lastAudit.getCode());
        assertEquals(updatedFirstRecord.getName(), lastAudit.getName());
    }
}