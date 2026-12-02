import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture Main.main output
        StringBuilder outContent = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.ByteArrayOutputStream() {
            @Override
            public void write(byte[] b, int off, int len) {
                outContent.append(new String(b, off, len));
            }
        }));

        Main.main(new String[] {});

        // Restore original stdout
        System.setOut(System.out);

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());
        assertNotNull(firstCreateResult.getValue());

        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Name");
        assertTrue(firstCreateResult.isOk());
        Main.Record firstRecord = firstCreateResult.getValue();

        // Create second record
        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Name");
        assertTrue(secondCreateResult.isOk());
        Main.Record secondRecord = secondCreateResult.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Name");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // Read by ID - first record
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(updatedFirstRecord.getCode(), readByIdResult.getValue().getCode());
        assertEquals(updatedFirstRecord.getName(), readByIdResult.getValue().getName());

        // Read by code - first record
        Main.Result<Main.Record> readByCodeResult = store.readByCode(firstRecord.getCode());
        assertTrue(readByCodeResult.isOk());
        assertEquals(updatedFirstRecord.getCode(), readByCodeResult.getValue().getCode());
        assertEquals(updatedFirstRecord.getName(), readByCodeResult.getValue().getName());

        // Read by ID - deleted record
        Main.Result<Main.Record> readByIdDeletedResult = store.readById(secondRecord.getId());
        assertFalse(readByIdDeletedResult.isOk());
        assertEquals("not_found", readByIdDeletedResult.getError());

        // Read by code - deleted record
        Main.Result<Main.Record> readByCodeDeletedResult = store.readByCode(secondRecord.getCode());
        assertFalse(readByCodeDeletedResult.isOk());
        assertEquals("not_found", readByCodeDeletedResult.getError());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedFirstRecord.getCode(), listResult.getItems().get(0).getCode());
        assertEquals(updatedFirstRecord.getName(), listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(firstRecord.getId(), auditEvents.get(0).getRecordId());
        assertEquals(firstRecord.getCode(), auditEvents.get(0).getCode());
        assertEquals(firstRecord.getName(), auditEvents.get(0).getName());

        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(updatedFirstRecord.getId(), auditEvents.get(1).getRecordId());
        assertEquals(updatedFirstRecord.getCode(), auditEvents.get(1).getCode());
        assertEquals(updatedFirstRecord.getName(), auditEvents.get(1).getName());

        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
        assertEquals(secondRecord.getId(), auditEvents.get(2).getRecordId());
        assertEquals(secondRecord.getCode(), auditEvents.get(2).getCode());
        assertEquals(secondRecord.getName(), auditEvents.get(2).getName());
    }
}