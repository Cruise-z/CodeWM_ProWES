import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect stdout to capture printed output
        var outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[] {});

        // Restore stdout and assert output
        System.setOut(System.out);
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> create1 = store.create("ABC", "First");
        assertTrue(create1.isOk());
        assertNotNull(create1.getValue());

        Main.Result<Main.Record> create2 = store.create("abc", "Second");
        assertFalse(create2.isOk());
        assertNull(create2.getValue());
        assertEquals("duplicate", create2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create Records
        Main.Result<Main.Record> create1 = store.create("CODE1", "Name1");
        assertTrue(create1.isOk());
        Main.Record record1 = create1.getValue();

        Main.Result<Main.Record> create2 = store.create("CODE2", "Name2");
        assertTrue(create2.isOk());
        Main.Record record2 = create2.getValue();

        // Read Records
        Main.Result<Main.Record> readById1 = store.readById(record1.getId());
        assertTrue(readById1.isOk());
        assertEquals(record1, readById1.getValue());

        Main.Result<Main.Record> readByCode1 = store.readByCode("CODE1");
        assertTrue(readByCode1.isOk());
        assertEquals(record1, readByCode1.getValue());

        // Update Record
        Main.Result<Main.Record> update1 = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(update1.isOk());
        Main.Record updatedRecord1 = update1.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete Record
        Main.Result<Boolean> delete2 = store.delete(record2.getId());
        assertTrue(delete2.isOk());
        assertTrue(delete2.getValue());

        // List Records
        Main.Page<Main.Record> listPage = store.list("", 0, 10);
        assertEquals(1, listPage.getTotal());
        assertEquals(updatedRecord1, listPage.getItems().get(0));

        // Audit Events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("Name1", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(record1.getId(), event2.getRecordId());
        assertEquals("CODE1", event2.getCode());
        assertEquals("UpdatedName1", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals("CODE2", event3.getCode());
        assertEquals("Name2", event3.getName());
    }
}