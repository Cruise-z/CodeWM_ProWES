
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[]{});

        assertEquals("p10_crud_system_java OK\n", outContent.toString());

        // Reset System.out
        System.setOut(System.out);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> createFirst = store.create("ABC", "First");
        assertTrue(createFirst.isOk());
        assertNotNull(createFirst.getValue());

        Main.Result<Main.Record> createSecond = store.create("abc", "Second");
        assertFalse(createSecond.isOk());
        assertEquals("duplicate", createSecond.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createFirst = store.create("ABC", "First");
        assertTrue(createFirst.isOk());
        assertNotNull(createFirst.getValue());
        long firstId = createFirst.getValue().getId();

        Main.Result<Main.Record> createSecond = store.create("XYZ", "Second");
        assertTrue(createSecond.isOk());
        assertNotNull(createSecond.getValue());
        long secondId = createSecond.getValue().getId();

        // Read by ID
        Main.Result<Main.Record> readFirstById = store.readById(firstId);
        assertTrue(readFirstById.isOk());
        assertEquals("ABC", readFirstById.getValue().getCode());
        assertEquals("First", readFirstById.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readSecondByCode = store.readByCode("xyz");
        assertTrue(readSecondByCode.isOk());
        assertEquals("XYZ", readSecondByCode.getValue().getCode());
        assertEquals("Second", readSecondByCode.getValue().getName());

        // Update name
        Main.Result<Main.Record> updateFirst = store.updateName(firstId, "UpdatedFirst");
        assertTrue(updateFirst.isOk());
        assertEquals("UpdatedFirst", updateFirst.getValue().getName());

        // Delete second record
        Main.Result<Boolean> deleteSecond = store.delete(secondId);
        assertTrue(deleteSecond.isOk());
        assertTrue(deleteSecond.getValue());

        // Read deleted record
        Main.Result<Main.Record> readDeleted = store.readById(secondId);
        assertFalse(readDeleted.isOk());
        assertEquals("not_found", readDeleted.getError());

        // List records
        Main.Page<Main.Record> listAll = store.list("", 0, 10);
        assertEquals(1, listAll.getTotal());
        assertEquals("ABC", listAll.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", listAll.getItems().get(0).getName());

        // Filtered list
        Main.Page<Main.Record> filterByName = store.list("updated", 0, 10);
        assertEquals(1, filterByName.getTotal());
        assertEquals("ABC", filterByName.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", filterByName.getItems().get(0).getName());

        // Pagination
        Main.Page<Main.Record> paginate = store.list("", 0, 1);
        assertEquals(1, paginate.getTotal());
        assertEquals(1, paginate.getItems().size());
        assertEquals("ABC", paginate.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", paginate.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(firstId, auditEvents.get(0).getRecordId());
        assertEquals("ABC", auditEvents.get(0).getCode());
        assertEquals("First", auditEvents.get(0).getName());

        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(secondId, auditEvents.get(1).getRecordId());
        assertEquals("XYZ", auditEvents.get(1).getCode());
        assertEquals("Second", auditEvents.get(1).getName());

        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(firstId, auditEvents.get(2).getRecordId());
        assertEquals("ABC", auditEvents.get(2).getCode());
        assertEquals("UpdatedFirst", auditEvents.get(2).getName());

        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(secondId, auditEvents.get(3).getRecordId());
        assertEquals("XYZ", auditEvents.get(3).getCode());
        assertEquals("Second", auditEvents.get(3).getName());
    }
}