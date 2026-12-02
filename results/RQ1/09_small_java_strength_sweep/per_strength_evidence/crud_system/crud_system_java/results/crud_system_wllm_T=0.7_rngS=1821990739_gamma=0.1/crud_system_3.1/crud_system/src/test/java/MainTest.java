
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
        assertNotNull(readResult1.getValue());
        assertEquals(id1, readResult1.getValue().getId());
        assertEquals("CODE1", readResult1.getValue().getCode());
        assertEquals("Name1", readResult1.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readResult2 = store.readByCode("CODE2");
        assertTrue(readResult2.isOk());
        assertNotNull(readResult2.getValue());
        assertEquals(id2, readResult2.getValue().getId());
        assertEquals("CODE2", readResult2.getValue().getCode());
        assertEquals("Name2", readResult2.getValue().getName());

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "UpdatedName1");
        assertTrue(updateResult.isOk());
        assertNotNull(updateResult.getValue());
        assertEquals(id1, updateResult.getValue().getId());
        assertEquals("CODE1", updateResult.getValue().getCode());
        assertEquals("UpdatedName1", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertNotNull(deleteResult.getValue());
        assertTrue(deleteResult.getValue());

        // Verify list contents after update and delete
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertNotNull(listResult.getItems());
        assertEquals(1, listResult.getItems().size());
        assertEquals(id1, listResult.getItems().get(0).getId());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("UpdatedName1", listResult.getItems().get(0).getName());

        // Verify audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify audit create event for first record
        Main.AuditEvent auditCreate1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(id1, auditCreate1.getRecordId());
        assertEquals("CODE1", auditCreate1.getCode());
        assertEquals("Name1", auditCreate1.getName());

        // Verify audit create event for second record
        Main.AuditEvent auditCreate2 = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, auditCreate2.getType());
        assertEquals(id2, auditCreate2.getRecordId());
        assertEquals("CODE2", auditCreate2.getCode());
        assertEquals("Name2", auditCreate2.getName());

        // Verify audit update event for first record
        Main.AuditEvent auditUpdate = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, auditUpdate.getType());
        assertEquals(id1, auditUpdate.getRecordId());
        assertEquals("CODE1", auditUpdate.getCode());
        assertEquals("UpdatedName1", auditUpdate.getName());
    }
}