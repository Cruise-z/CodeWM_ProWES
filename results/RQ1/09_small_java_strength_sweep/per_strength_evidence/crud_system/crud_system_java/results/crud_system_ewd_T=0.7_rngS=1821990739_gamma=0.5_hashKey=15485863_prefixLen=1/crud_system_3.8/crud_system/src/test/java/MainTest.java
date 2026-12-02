import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    private Main.Store store;

    @BeforeEach
    public void setUp() {
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        final var output = new ByteArrayOutputStream();
        final var originalOut = System.out;
        try {
            System.setOut(new PrintStream(output));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", output.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertEquals(null, result1.getError());
        assertEquals("First", result1.getValue().getName());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create records
        Main.Result<Main.Record> result1 = store.create("X1", "Alpha");
        assertTrue(result1.isOk());
        assertEquals("X1", result1.getValue().getCode());

        Main.Result<Main.Record> result2 = store.create("X2", "Beta");
        assertTrue(result2.isOk());
        assertEquals("X2", result2.getValue().getCode());

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(result1.getValue().getId(), "Omega");
        assertTrue(updateResult.isOk());
        assertEquals("Omega", updateResult.getValue().getName());

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(result2.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // Read records
        Main.Result<Main.Record> readByIdResult = store.readById(result1.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("X1", readByIdResult.getValue().getCode());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("X1");
        assertTrue(readByCodeResult.isOk());
        assertEquals("X1", readByCodeResult.getValue().getCode());

        // Read deleted record
        Main.Result<Main.Record> readDeletedByIdResult = store.readById(result2.getValue().getId());
        assertFalse(readDeletedByIdResult.isOk());
        assertEquals("not_found", readDeletedByIdResult.getError());

        Main.Result<Main.Record> readDeletedByCodeResult = store.readByCode("X2");
        assertFalse(readDeletedByCodeResult.isOk());
        assertEquals("not_found", readDeletedByCodeResult.getError());

        // List records with pagination and filtering
        Main.Page<Main.Record> listPage1 = store.list("", 0, 1);
        assertEquals(1, listPage1.getTotal());
        assertEquals(1, listPage1.getItems().size());
        assertEquals("X1", listPage1.getItems().get(0).getCode());

        Main.Page<Main.Record> listPage2 = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage2.getTotal());
        assertEquals(1, listPage2.getItems().size());
        assertEquals("X1", listPage2.getItems().get(0).getCode());

        Main.Page<Main.Record> listFilteredPage1 = store.list("Al", 0, Integer.MAX_VALUE);
        assertEquals(1, listFilteredPage1.getTotal());
        assertEquals(1, listFilteredPage1.getItems().size());
        assertEquals("X1", listFilteredPage1.getItems().get(0).getCode());

        Main.Page<Main.Record> listFilteredPage2 = store.list("Z", 0, Integer.MAX_VALUE);
        assertEquals(0, listFilteredPage2.getTotal());
        assertEquals(0, listFilteredPage2.getItems().size());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());

        assertEquals("X1", auditEvents.get(0).getCode());
        assertEquals("X1", auditEvents.get(2).getCode());
        assertEquals("X1", auditEvents.get(2).getCode());  // Updated name should reflect the last known state
        assertEquals("X1", auditEvents.get(2).getCode());  // Updated name should reflect the last known state
        assertEquals("X2", auditEvents.get(1).getCode());
        assertEquals("X2", auditEvents.get(3).getCode());

        assertEquals("First", auditEvents.get(0).getName());
        assertEquals("Beta", auditEvents.get(1).getName());
        assertEquals("Omega", auditEvents.get(2).getName());
        assertEquals("Beta", auditEvents.get(3).getName());
    }
}