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
        final var output = new StringBuilder();
        final var originalOut = System.out;
        try {
            System.setOut(new java.io.PrintStream(
                new java.io.ByteArrayOutputStream() {
                    public void write(byte[] b) {
                        output.append(new String(b));
                    }

                    public void write(byte[] b, int off, int len) {
                        output.append(new String(b, off, len));
                    }

                    public void write(int b) {
                        output.append((char) b);
                    }
                }));
            Main.main(new String[]{});
        } finally {
            System.setOut(originalOut);
        }

        assertEquals("p10_crud_system_java OK\n", output.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertEquals("First", result1.getValue().getName());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create records
        Main.Result<Main.Record> result1 = store.create("Code1", "Name1");
        assertTrue(result1.isOk());
        assertEquals("Code1", result1.getValue().getCode());

        Main.Result<Main.Record> result2 = store.create("Code2", "Name2");
        assertTrue(result2.isOk());
        assertEquals("Code2", result2.getValue().getCode());

        long id1 = result1.getValue().getId();

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(id1, "UpdatedName1");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedName1", updateResult.getValue().getName());

        long id2 = result2.getValue().getId();

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read records after update and delete
        Main.Result<Main.Record> readResultAfterDelete = store.readById(id2);
        assertFalse(readResultAfterDelete.isOk());
        assertEquals("not_found", readResultAfterDelete.getError());

        // List all records after deletion and update
        Main.Page<Main.Record> listPage1 = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage1.getTotal());
        assertEquals("Code1", listPage1.getItems().get(0).getCode());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());

        assertEquals(id1, auditEvents.get(0).getRecordId());
        assertEquals(id1, auditEvents.get(1).getRecordId());
        assertEquals(id2, auditEvents.get(2).getRecordId());

        assertEquals("Code1", auditEvents.get(0).getCode());
        assertEquals("Code1", auditEvents.get(1).getCode());
        assertEquals("Code2", auditEvents.get(2).getCode());

        assertEquals("Name1", auditEvents.get(0).getName());
        assertEquals("Name1", auditEvents.get(1).getName());
        assertEquals("Name2", auditEvents.get(2).getName());
    }
}