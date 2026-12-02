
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
        Main.Result<Main.Record> readByIdFirst = store.readById(firstId);
        assertTrue(readByIdFirst.isOk());
        assertEquals("First", readByIdFirst.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeFirst = store.readByCode("ABC");
        assertTrue(readByCodeFirst.isOk());
        assertEquals("First", readByCodeFirst.getValue().getName());

        // Update name
        Main.Result<Main.Record> updateFirst = store.updateName(firstId, "UpdatedFirst");
        assertTrue(updateFirst.isOk());
        assertEquals("UpdatedFirst", updateFirst.getValue().getName());

        // Delete record
        Main.Result<Boolean> deleteSecond = store.delete(secondId);
        assertTrue(deleteSecond.isOk());
        assertEquals(Boolean.TRUE, deleteSecond.getValue());

        // List records
        Main.Page<Main.Record> listAll = store.list("", 0, 10);
        assertEquals(1, listAll.getTotal());
        assertEquals("UpdatedFirst", listAll.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals("ABC", auditEvents.get(0).getCode());
        assertEquals("First", auditEvents.get(0).getName());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals("XYZ", auditEvents.get(1).getCode());
        assertEquals("Second", auditEvents.get(1).getName());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals("ABC", auditEvents.get(2).getCode());
        assertEquals("UpdatedFirst", auditEvents.get(2).getName());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals("XYZ", auditEvents.get(3).getCode());
        assertEquals("Second", auditEvents.get(3).getName());
    }
}