import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final String expectedOutput = "p10_crud_system_java OK\n";
        final String actualOutput = captureStandardOutput(Main::main);

        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        assertEquals(record1, resultReadById.getValue());

        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE1");
        assertTrue(resultReadByCode.isOk());
        assertEquals(record1, resultReadByCode.getValue());

        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk());
        Main.Record updatedRecord = resultUpdate.getValue();
        assertEquals("UpdatedName1", updatedRecord.getName());

        Main.Result<Main.Record> resultReadByIdAgain = store.readById(record1.getId());
        assertTrue(resultReadByIdAgain.isOk());
        assertEquals(updatedRecord, resultReadByIdAgain.getValue());

        Main.Result<Main.Record> resultDelete = store.delete(record1.getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        Main.Result<Main.Record> resultReadByIdAfterDelete = store.readById(record1.getId());
        assertFalse(resultReadByIdAfterDelete.isOk());
        assertEquals("not_found", resultReadByIdAfterDelete.getError());

        Main.Page<Main.Record> listAll = store.list("", 0, 100);
        assertEquals(0, listAll.getTotal());
        assertTrue(listAll.getItems().isEmpty());

        Main.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals(record1.getCode(), event1.getCode());
        assertEquals(record1.getName(), event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(record1.getId(), event2.getRecordId());
        assertEquals(updatedRecord.getCode(), event2.getCode());
        assertEquals(updatedRecord.getName(), event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record1.getId(), event3.getRecordId());
        assertEquals(updatedRecord.getCode(), event3.getCode());
        assertEquals(updatedRecord.getName(), event3.getName());
    }

    private String captureStandardOutput(Runnable runnable) {
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;
        try (outContent) {
            System.setOut(new java.io.PrintStream(outContent));
            runnable.run();
            return outContent.toString();
        } finally {
            System.setOut(originalOut);
        }
    }
}