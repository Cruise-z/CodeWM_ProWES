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

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("Code1", "Name1");
        assertTrue(result1.isOk());
        Main.Record record1 = result1.getValue();

        Main.Result<Main.Record> result2 = store.create("Code2", "Name2");
        assertTrue(result2.isOk());
        Main.Record record2 = result2.getValue();

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedName1", updateResult.getValue().getName());

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Read records
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(record1.getId(), readByIdResult.getValue().getId());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("Code1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(record1.getCode(), readByCodeResult.getValue().getCode());

        // List records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(record1.getCode(), listResult.getItems().get(0).getCode());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());

        assertEquals(1L, auditEvents.get(0).getRecordId());
        assertEquals(1L, auditEvents.get(1).getRecordId());
        assertEquals(2L, auditEvents.get(2).getRecordId());

        assertEquals("Code1", auditEvents.get(0).getCode());
        assertEquals("Code1", auditEvents.get(1).getCode());
        assertEquals("Code2", auditEvents.get(2).getCode());

        assertEquals("Name1", auditEvents.get(0).getName());
        assertEquals("Name1 -> UpdatedName1", auditEvents.get(1).getName());
        assertEquals("Name2", auditEvents.get(2).getName());
    }

    @BeforeEach
    public void restoreStreams() {
        System.setOut(originalOut);
    }
}