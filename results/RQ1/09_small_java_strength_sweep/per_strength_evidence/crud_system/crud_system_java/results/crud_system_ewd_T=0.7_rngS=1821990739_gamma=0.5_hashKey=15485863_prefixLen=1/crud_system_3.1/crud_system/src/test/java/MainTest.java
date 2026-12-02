import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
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
        assertTrue(deleteResult.getValue());

        // Read records
        Main.Result<Main.Record> readResultById1 = store.readById(record1.getId());
        assertTrue(readResultById1.isOk());
        assertEquals("UpdatedName1", readResultById1.getValue().getName());

        Main.Result<Main.Record> readResultById2 = store.readById(record2.getId());
        assertFalse(readResultById2.isOk());
        assertEquals("not_found", readResultById2.getError());

        Main.Result<Main.Record> readResultByCode1 = store.readByCode("Code1");
        assertTrue(readResultByCode1.isOk());
        assertEquals("UpdatedName1", readResultByCode1.getValue().getName());

        Main.Result<Main.Record> readResultByCode2 = store.readByCode("Code2");
        assertFalse(readResultByCode2.isOk());
        assertEquals("not_found", readResultByCode2.getError());

        // List records
        Main.Page<Main.Record> listPage1 = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage1.getTotal());
        assertEquals(1, listPage1.getItems().size());
        assertEquals("Code1", listPage1.getItems().get(0).getCode());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());

        assertEquals(1L, auditEvents.get(0).getSeq());
        assertEquals(2L, auditEvents.get(1).getSeq());
        assertEquals(3L, auditEvents.get(2).getSeq());

        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals(record1.getId(), auditEvents.get(1).getRecordId());
        assertEquals(record2.getId(), auditEvents.get(2).getRecordId());

        assertEquals("Code1", auditEvents.get(0).getCode());
        assertEquals("Code1", auditEvents.get(1).getCode());
        assertEquals("Code2", auditEvents.get(2).getCode());

        assertEquals("Name1", auditEvents.get(0).getName());
        assertEquals("Name1", auditEvents.get(1).getName());
        assertEquals("Name2", auditEvents.get(2).getName());
    }

    public void tearDownStreams() {
        System.setOut(originalOut);
    }
}