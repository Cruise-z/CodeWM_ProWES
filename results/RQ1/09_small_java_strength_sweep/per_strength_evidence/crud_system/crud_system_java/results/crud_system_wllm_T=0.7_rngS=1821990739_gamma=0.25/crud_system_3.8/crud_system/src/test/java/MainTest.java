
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

        Main.AuditEvent create1Event = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, create1Event.getType());
        assertEquals(record1.getId(), create1Event.getRecordId());
        assertEquals(record1.getCode(), create1Event.getCode());
        assertEquals(record1.getName(), create1Event.getName());

        Main.AuditEvent create2Event = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, create2Event.getType());
        assertEquals(record2.getId(), create2Event.getRecordId());
        assertEquals(record2.getCode(), create2Event.getCode());
        assertEquals(record2.getName(), create2Event.getName());

        Main.AuditEvent update1Event = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, update1Event.getType());
        assertEquals(updatedRecord1.getId(), update1Event.getRecordId());
        assertEquals(updatedRecord1.getCode(), update1Event.getCode());
        assertEquals(updatedRecord1.getName(), update1Event.getName());

        Main.AuditEvent delete2Event = auditEvents.get(3);
        assertEquals(Main.EventType.DELETE, delete2Event.getType());
        assertEquals(record2.getId(), delete2Event.getRecordId());
        assertEquals(record2.getCode(), delete2Event.getCode());
        assertEquals(record2.getName(), delete2Event.getName());
    }
}