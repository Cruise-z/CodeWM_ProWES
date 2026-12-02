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

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create a duplicate record with same code in different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();
        assertNotNull(record1);

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();
        assertNotNull(record2);

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(record1, readByIdResult.getValue());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(record1, readByCodeResult.getValue());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertNotNull(updatedRecord1);
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(updatedRecord1, listResult.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent createEvent1 = auditEvents.get(0);
        assertEquals(1, createEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(record1.getId(), createEvent1.getRecordId());
        assertEquals("CODE1", createEvent1.getCode());
        assertEquals("Name1", createEvent1.getName());

        Main.AuditEvent createEvent2 = auditEvents.get(1);
        assertEquals(2, createEvent2.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent2.getType());
        assertEquals(record2.getId(), createEvent2.getRecordId());
        assertEquals("CODE2", createEvent2.getCode());
        assertEquals("Name2", createEvent2.getName());

        Main.AuditEvent updateEvent = auditEvents.get(2);
        assertEquals(3, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(record1.getId(), updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("UpdatedName1", updateEvent.getName());
    }
}