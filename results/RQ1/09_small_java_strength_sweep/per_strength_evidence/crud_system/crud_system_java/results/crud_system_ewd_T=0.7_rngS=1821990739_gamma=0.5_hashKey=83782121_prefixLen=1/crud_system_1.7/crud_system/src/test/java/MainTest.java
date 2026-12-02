import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture System.out to verify output
        final var originalOut = System.out;
        try {
            final var outContent = new java.io.ByteArrayOutputStream();
            System.setOut(new java.io.PrintStream(outContent));

            Main.main(new String[]{});

            assertEquals("p10_crud_system_java OK\n", outContent.toString());
        } finally {
            System.setOut(originalOut);
        }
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
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Read by ID
        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        assertEquals(record1, resultReadById.getValue());

        // Read by Code
        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE1");
        assertTrue(resultReadByCode.isOk());
        assertEquals(record1, resultReadByCode.getValue());

        // Update name
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk());
        assertEquals("UpdatedName1", resultUpdate.getValue().getName());

        // Delete record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 100);
        assertEquals(1, listResult.getTotal());
        assertEquals(record1.getId(), listResult.getItems().get(0).getId());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("Name1", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2, event2.getSeq());
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(record2.getId(), event2.getRecordId());
        assertEquals("CODE2", event2.getCode());
        assertEquals("Name2", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals("CODE2", event3.getCode());
        assertEquals("Name2", event3.getName());
    }
}