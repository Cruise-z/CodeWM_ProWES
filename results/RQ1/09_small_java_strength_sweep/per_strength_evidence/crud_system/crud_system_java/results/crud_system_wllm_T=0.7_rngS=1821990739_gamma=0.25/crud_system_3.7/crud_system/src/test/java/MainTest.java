
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture Main.main output
        var outContent = new java.io.ByteArrayOutputStream();
        var originalOut = System.out;
        try {
            System.setOut(new java.io.PrintStream(outContent));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", outContent.toString());
        } finally {
            System.setOut(originalOut); // Restore standard out
        }
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Creating first record
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        
        // Trying to create a duplicate record (case insensitive)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Creating first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Item");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Creating second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Item");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Reading first record by Id
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readRecord1 = readByIdResult.getValue();
        assertEquals(record1.getId(), readRecord1.getId());
        assertEquals(record1.getCode(), readRecord1.getCode());
        assertEquals(record1.getName(), readRecord1.getName());

        // Reading second record by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE2");
        assertTrue(readByCodeResult.isOk());
        Main.Record readRecord2 = readByCodeResult.getValue();
        assertEquals(record2.getId(), readRecord2.getId());
        assertEquals(record2.getCode(), readRecord2.getCode());
        assertEquals(record2.getName(), readRecord2.getName());

        // Updating name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Item");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals(record1.getId(), updatedRecord1.getId());
        assertEquals(record1.getCode(), updatedRecord1.getCode());
        assertEquals("Updated First Item", updatedRecord1.getName());

        // Deleting second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        
        // Listing all records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedRecord1.getId(), listResult.getItems().get(0).getId());
        assertEquals(updatedRecord1.getCode(), listResult.getItems().get(0).getCode());
        assertEquals(updatedRecord1.getName(), listResult.getItems().get(0).getName());

        // Checking audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        // Verify Create Audit Event for Record1
        Main.AuditEvent createAuditEvent1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, createAuditEvent1.getType());
        assertEquals(record1.getId(), createAuditEvent1.getRecordId());
        assertEquals(record1.getCode(), createAuditEvent1.getCode());
        assertEquals(record1.getName(), createAuditEvent1.getName());

        // Verify Create Audit Event for Record2
        Main.AuditEvent createAuditEvent2 = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, createAuditEvent2.getType());
        assertEquals(record2.getId(), createAuditEvent2.getRecordId());
        assertEquals(record2.getCode(), createAuditEvent2.getCode());
        assertEquals(record2.getName(), createAuditEvent2.getName());

        // Verify Update Audit Event for Record1
        Main.AuditEvent updateAuditEvent1 = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, updateAuditEvent1.getType());
        assertEquals(record1.getId(), updateAuditEvent1.getRecordId());
        assertEquals(record1.getCode(), updateAuditEvent1.getCode());
        assertEquals(record1.getName(), updateAuditEvent1.getName()); // Old name should be captured in audit
        
        // Verify Delete Audit Event for Record2
        Main.AuditEvent deleteAuditEvent2 = auditEvents.get(3);
        assertEquals(Main.EventType.DELETE, deleteAuditEvent2.getType());
        assertEquals(record2.getId(), deleteAuditEvent2.getRecordId());
        assertEquals(record2.getCode(), deleteAuditEvent2.getCode());
        assertEquals(record2.getName(), deleteAuditEvent2.getName()); // Old name should be captured in audit
    }
}