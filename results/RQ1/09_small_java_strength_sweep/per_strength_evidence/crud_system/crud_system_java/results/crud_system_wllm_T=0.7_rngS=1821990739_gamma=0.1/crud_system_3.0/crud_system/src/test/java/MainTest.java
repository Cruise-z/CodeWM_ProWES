
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Use ByteArrayOutputStream to capture stdout
        final java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;

        try {
            System.setOut(new java.io.PrintStream(out));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", out.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // First create is successful
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Second create is rejected as a duplicate
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");

        assertTrue(createResult1.isOk());
        assertTrue(createResult2.isOk());

        Long id1 = createResult1.getValue().getId();
        Long id2 = createResult2.getValue().getId();

        // Read by ID
        Main.Result<Main.Record> readResult1 = store.readById(id1);
        assertTrue(readResult1.isOk());
        assertEquals("CODE1", readResult1.getValue().getCode());
        assertEquals("Name1", readResult1.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readResult2 = store.readByCode("CODE2");
        assertTrue(readResult2.isOk());
        assertEquals("CODE2", readResult2.getValue().getCode());
        assertEquals("Name2", readResult2.getValue().getName());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "UpdatedName1");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedName1", updateResult.getValue().getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Verify list contents and pagination
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("CODE1", items.get(0).getCode());
        assertEquals("UpdatedName1", items.get(0).getName());

        // Verify audit events in correct order with correct details
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertAuditEvent(auditEvents.get(0), 1L, Main.EventType.CREATE, id1, "CODE1", "Name1");
        assertAuditEvent(auditEvents.get(1), 2L, Main.EventType.CREATE, id2, "CODE2", "Name2");
        assertAuditEvent(auditEvents.get(2), 3L, Main.EventType.UPDATE, id1, "CODE1", "UpdatedName1");
    }

    private void assertAuditEvent(Main.AuditEvent event, long seq, Main.EventType type, long recordId, String code, String name) {
        assertEquals(seq, event.getSeq());
        assertEquals(type, event.getType());
        assertEquals(recordId, event.getRecordId());
        assertEquals(code, event.getCode());
        assertEquals(name, event.getName());
    }
}