import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @Test
    public void test_main_prints_ok() {
        Main.main(new String[]{});
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertEquals(null, result1.getError());
        assertNotNull(result1.getValue());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
        assertNull(result2.getValue());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("Code1", "Name1");
        assertTrue(result1.isOk());
        assertEquals(null, result1.getError());
        assertNotNull(result1.getValue());

        Main.Result<Main.Record> result2 = store.create("Code2", "Name2");
        assertTrue(result2.isOk());
        assertEquals(null, result2.getError());
        assertNotNull(result2.getValue());

        long id1 = result1.getValue().getId();
        long id2 = result2.getValue().getId();

        // Read records by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(id1);
        assertTrue(readByIdResult1.isOk());
        assertEquals("Code1", readByIdResult1.getValue().getCode());

        Main.Result<Main.Record> readByIdResult2 = store.readById(id2);
        assertTrue(readByIdResult2.isOk());
        assertEquals("Code2", readByIdResult2.getValue().getCode());

        // Read records by Code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("Code1");
        assertTrue(readByCodeResult1.isOk());
        assertEquals("Code1", readByCodeResult1.getValue().getCode());

        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("Code2");
        assertTrue(readByCodeResult2.isOk());
        assertEquals("Code2", readByCodeResult2.getValue().getCode());

        // Update name of the first record
        Main.Result<Main.Record> updateNameResult = store.updateName(id1, "UpdatedName1");
        assertTrue(updateNameResult.isOk());
        assertEquals(null, updateNameResult.getError());
        assertEquals("UpdatedName1", readByIdResult1.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());
        assertFalse(store.readById(id2).isOk());
        assertFalse(store.readByCode("Code2").isOk());

        // List all records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(id1, listResult.getItems().get(0).getId());

        // Audit events
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());

        assertEquals(id1, auditEvents.get(0).getRecordId());
        assertEquals(id2, auditEvents.get(1).getRecordId());
        assertEquals(id1, auditEvents.get(2).getRecordId());
        assertEquals(id2, auditEvents.get(3).getRecordId());

        assertEquals("Code1", auditEvents.get(0).getCode());
        assertEquals("Code2", auditEvents.get(1).getCode());
        assertEquals("Code1", auditEvents.get(2).getCode());
        assertEquals("Code2", auditEvents.get(3).getCode());

        assertEquals("Name1", auditEvents.get(0).getName());
        assertEquals("Name2", auditEvents.get(1).getName());
        assertEquals("Name2", auditEvents.get(2).getName());
        assertEquals("Name2", auditEvents.get(3).getName());
    }
}