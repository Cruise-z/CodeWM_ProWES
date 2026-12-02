import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Capture standard output
        StringBuilder output = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) {
                output.append((char) b);
            }
        }));

        Main.main(new String[0]);

        // Restore standard output
        System.setOut(System.out);

        assertEquals("p10_crud_system_java OK\n", output.toString(), "Main.main should print exact line and nothing else.");
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> firstCreate = store.create("ABC", "First");
        assertTrue(firstCreate.isOk(), "First creation should succeed");

        Main.Result<Main.Record> secondCreate = store.create("abc", "Second");
        assertFalse(secondCreate.isOk(), "Second creation should be rejected as duplicate");
        assertEquals("duplicate", secondCreate.getError(), "Error message for duplicate should be 'duplicate'");
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "Name1");
        assertTrue(firstCreateResult.isOk());
        Main.Record firstRecord = firstCreateResult.getValue();

        // Create second record
        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Name2");
        assertTrue(secondCreateResult.isOk());
        Main.Record secondRecord = secondCreateResult.getValue();

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(firstRecord, readByIdResult.getValue());

        // Read by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode(firstRecord.getCode());
        assertTrue(readByCodeResult.isOk());
        assertEquals(firstRecord, readByCodeResult.getValue());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord = updateResult.getValue();
        assertEquals("UpdatedName1", updatedRecord.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedRecord, listResult.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(firstRecord.getId(), auditEvents.get(0).getRecordId());
        assertEquals(firstRecord.getCode(), auditEvents.get(0).getCode());
        assertEquals(firstRecord.getName(), auditEvents.get(0).getName());

        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(secondRecord.getId(), auditEvents.get(1).getRecordId());
        assertEquals(secondRecord.getCode(), auditEvents.get(1).getCode());
        assertEquals(secondRecord.getName(), auditEvents.get(1).getName());

        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(updatedRecord.getId(), auditEvents.get(2).getRecordId());
        assertEquals(updatedRecord.getCode(), auditEvents.get(2).getCode());
        assertEquals(updatedRecord.getName(), auditEvents.get(2).getName());

        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(secondRecord.getId(), auditEvents.get(3).getRecordId());
        assertEquals(secondRecord.getCode(), auditEvents.get(3).getCode());
        assertEquals(secondRecord.getName(), auditEvents.get(3).getName());
    }
}