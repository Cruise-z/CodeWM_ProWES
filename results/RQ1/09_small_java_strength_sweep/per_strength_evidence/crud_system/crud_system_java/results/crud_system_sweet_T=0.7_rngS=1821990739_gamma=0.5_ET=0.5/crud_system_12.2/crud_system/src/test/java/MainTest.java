import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Locale;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect stdout to capture Main.main output
        var oldOut = System.out;
        var baos = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(baos));

        Main.main(new String[] {});

        // Restore stdout and check the result
        System.setOut(oldOut);
        assertEquals("p10_crud_system_java OK\n", baos.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> create1 = store.create("ABC", "First");
        assertTrue(create1.isOk());

        Main.Result<Main.Record> create2 = store.create("abc", "Second");
        assertFalse(create2.isOk());
        assertEquals("duplicate", create2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> create1 = store.create("CODE1", "Name1");
        assertTrue(create1.isOk());
        Main.Record record1 = create1.getValue();

        // Create second record
        Main.Result<Main.Record> create2 = store.create("CODE2", "Name2");
        assertTrue(create2.isOk());
        Main.Record record2 = create2.getValue();

        // Update name of first record
        Main.Result<Main.Record> update1 = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(update1.isOk());

        // Delete second record
        Main.Result<Boolean> delete2 = store.delete(record2.getId());
        assertTrue(delete2.isOk());

        // Read updated first record by ID
        Main.Result<Main.Record> readByIdAfterUpdate = store.readById(record1.getId());
        assertTrue(readByIdAfterUpdate.isOk());
        Main.Record updatedRecord1 = readByIdAfterUpdate.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Read non-existent second record by ID
        Main.Result<Main.Record> readByIdAfterDelete = store.readById(record2.getId());
        assertFalse(readByIdAfterDelete.isOk());
        assertEquals("not_found", readByIdAfterDelete.getError());

        // Read updated first record by code
        Main.Result<Main.Record> readByCodeAfterUpdate = store.readByCode("CODE1");
        assertTrue(readByCodeAfterUpdate.isOk());
        Main.Record readRecord1ByCode = readByCodeAfterUpdate.getValue();
        assertEquals("UpdatedName1", readRecord1ByCode.getName());

        // List all records with pagination, case-insensitive query
        Main.Page<Main.Record> listPageWithQuery = store.list("code1", 0, 10);
        assertEquals(1, listPageWithQuery.getTotal());
        List<Main.Record> listItems = listPageWithQuery.getItems();
        assertEquals(1, listItems.size());
        assertEquals("CODE1", listItems.get(0).getCode());
        assertEquals("UpdatedName1", listItems.get(0).getName());

        // List all records with pagination, case-insensitive query
        Main.Page<Main.Record> listPageWithQuery2 = store.list("Name", 0, 10);
        assertEquals(1, listPageWithQuery2.getTotal());
        List<Main.Record> listItems2 = listPageWithQuery2.getItems();
        assertEquals(1, listItems2.size());
        assertEquals("CODE1", listItems2.get(0).getCode());
        assertEquals("UpdatedName1", listItems2.get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("Name1", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(record1.getId(), event2.getRecordId());
        assertEquals("CODE1", event2.getCode());
        assertEquals("UpdatedName1", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals("CODE2", event3.getCode());
        assertEquals("Name2", event3.getName());
    }
}