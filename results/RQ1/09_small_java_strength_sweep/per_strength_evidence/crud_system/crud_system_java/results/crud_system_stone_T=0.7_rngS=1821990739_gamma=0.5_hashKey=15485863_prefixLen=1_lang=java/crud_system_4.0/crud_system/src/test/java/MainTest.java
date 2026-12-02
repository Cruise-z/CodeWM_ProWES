import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private Main.Store store;

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outContent));
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        Main.main(new String[]{});
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertEquals("First", result1.getValue().getName());

        // Attempt to create second record with a duplicate normalized code
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create records
        Main.Result<Main.Record> result1 = store.create("abc_1", "First Record");
        assertTrue(result1.isOk());
        assertEquals("First Record", result1.getValue().getName());
        Main.Record record1 = result1.getValue();

        Main.Result<Main.Record> result2 = store.create("abc_2", "Second Record");
        assertTrue(result2.isOk());
        assertEquals("Second Record", result2.getValue().getName());
        Main.Record record2 = result2.getValue();

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", record1.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read records
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("abc_1", readByIdResult.getValue().getCode());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("abc_1");
        assertTrue(readByCodeResult.isOk());
        assertEquals("abc_1", readByCodeResult.getValue().getCode());

        // List records
        Main.Page<Main.Record> listPage = store.list("", 0, 10);
        assertEquals(1, listPage.getTotal());
        assertEquals(1, listPage.getItems().size());
        assertEquals("abc_1", listPage.getItems().get(0).getCode());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());

        assertEquals("abc_1", auditEvents.get(0).getCode());
        assertEquals("abc_1", auditEvents.get(2).getCode());
        assertEquals("abc_1", auditEvents.get(2).getCode()); // Update doesn't affect the original code
        assertEquals("abc_1", auditEvents.get(2).getCode());

        assertEquals("abc_2", auditEvents.get(1).getCode());
    }
}