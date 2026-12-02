import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Store store;

    @BeforeEach
    public void setUp() {
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        final PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(outContent));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", outContent.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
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

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Read records
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("UpdatedName1", readByIdResult.getValue().getName());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("Code1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(readByIdResult.getValue().getName(), readByCodeResult.getValue().getName());

        // List records
        Main.Page<Main.Record> listPage = store.list("", 0, 10);
        assertEquals(1, listPage.getTotal());
        assertEquals(readByIdResult.getValue(), listPage.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());

        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals(record1.getCode(), auditEvents.get(0).getCode());
        assertEquals("Name1", auditEvents.get(0).getName());

        assertEquals(record1.getId(), auditEvents.get(1).getRecordId());
        assertEquals(record1.getCode(), auditEvents.get(1).getCode());
        assertEquals("UpdatedName1", auditEvents.get(1).getName());

        assertEquals(record2.getId(), auditEvents.get(2).getRecordId());
        assertEquals(record2.getCode(), auditEvents.get(2).getCode());
        assertEquals(record2.getName(), auditEvents.get(2).getName());
    }
}