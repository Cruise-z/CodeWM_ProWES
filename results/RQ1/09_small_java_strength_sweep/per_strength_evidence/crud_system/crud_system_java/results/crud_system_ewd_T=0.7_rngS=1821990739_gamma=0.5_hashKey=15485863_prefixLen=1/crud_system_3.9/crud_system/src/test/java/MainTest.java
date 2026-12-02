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

        // Read records after update and delete
        Main.Result<Main.Record> readResultAfterUpdate = store.readById(result1.getValue().getId());
        assertTrue(readResultAfterUpdate.isOk());
        assertEquals("Omega", readResultAfterUpdate.getValue().getName());

        Main.Result<Main.Record> readResultAfterDelete = store.readById(result2.getValue().getId());
        assertFalse(readResultAfterDelete.isOk());
        assertEquals("not_found", readResultAfterDelete.getError());

        // Read records after update using code
        Main.Result<Main.Record> readResultByCodeAfterUpdate = store.readByCode("X1");
        assertTrue(readResultByCodeAfterUpdate.isOk());
        assertEquals("X1", readResultByCodeAfterUpdate.getValue().getCode());

        // Read records after deletion by code
        Main.Result<Main.Record> readResultByCodeAfterDelete = store.readByCode("X2");
        assertFalse(readResultByCodeAfterDelete.isOk());
        assertEquals("not_found", readResultByCodeAfterDelete.getError());

        // List records with pagination and sorting
        Main.Page<Main.Record> listPage1 = store.list("", 0, Integer.MAX_VALUE); // Get all with no pagination
        assertEquals(1, listPage1.getTotal());
        assertEquals("X1", listPage1.getItems().get(0).getCode());

        Main.Page<Main.Record> listPage2 = store.list("Omeg", 0, Integer.MAX_VALUE); // Search for "Omeg"
        assertEquals(1, listPage2.getTotal());
        assertEquals("X1", listPage2.getItems().get(0).getCode());

        Main.Page<Main.Record> listPage3 = store.list("Nonexistent", 0, Integer.MAX_VALUE); // Search for something non-existent
        assertEquals(0, listPage3.getTotal());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());

        assertEquals(Long.valueOf(1L), auditEvents.get(0).getRecordId());
        assertEquals(Long.valueOf(2L), auditEvents.get(1).getRecordId());
        assertEquals(Long.valueOf(1L), auditEvents.get(2).getRecordId());
        assertEquals(Long.valueOf(2L), auditEvents.get(3).getRecordId());

        assertEquals("X1", auditEvents.get(2).getCode());  // Code remains same during update
        assertEquals("Omega", auditEvents.get(2).getName());// Name updated in audit
        assertEquals(Long.valueOf(1L), auditEvents.get(2).getSeq());  // Sequence numbers increment
        assertEquals(Long.valueOf(2L), auditEvents.get(3).getSeq());
    }
}