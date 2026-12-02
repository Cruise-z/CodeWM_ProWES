import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture System.out content
        final StringBuilder outContent = new StringBuilder();
        final java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) {
                outContent.append((char) b);
            }
        }));

        // Call main method
        Main.main(new String[]{});

        // Restore System.out
        System.setOut(originalOut);

        // Assert output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // First create should succeed
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Second create with same code (different case) should fail due to duplicate
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Read by ID
        Main.Result<Main.Record> resultReadById1 = store.readById(record1.getId());
        assertTrue(resultReadById1.isOk());
        assertEquals(record1, resultReadById1.getValue());

        Main.Result<Main.Record> resultReadById2 = store.readById(record2.getId());
        assertTrue(resultReadById2.isOk());
        assertEquals(record2, resultReadById2.getValue());

        // Read by Code
        Main.Result<Main.Record> resultReadByCode1 = store.readByCode("CODE1");
        assertTrue(resultReadByCode1.isOk());
        assertEquals(record1, resultReadByCode1.getValue());

        Main.Result<Main.Record> resultReadByCode2 = store.readByCode("CODE2");
        assertTrue(resultReadByCode2.isOk());
        assertEquals(record2, resultReadByCode2.getValue());

        // Update name of first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk());
        Main.Record updatedRecord1 = resultUpdate.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        // List all records
        Main.Page<Main.Record> pageResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, pageResult.getTotal());
        assertEquals(updatedRecord1, pageResult.getItems().get(0));

        // Check audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("Name1", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertEquals(record2.getId(), event2.getRecordId());
        assertEquals("CODE2", event2.getCode());
        assertEquals("Name2", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertEquals(updatedRecord1.getId(), event3.getRecordId());
        assertEquals("CODE1", event3.getCode());
        assertEquals("UpdatedName1", event3.getName());

        // Additional DELETE audit event check
        Main.Result<Main.Record> resultReadDeleted = store.readById(record2.getId());
        assertFalse(resultReadDeleted.isOk());
        assertEquals("not_found", resultReadDeleted.getError());
    }
}