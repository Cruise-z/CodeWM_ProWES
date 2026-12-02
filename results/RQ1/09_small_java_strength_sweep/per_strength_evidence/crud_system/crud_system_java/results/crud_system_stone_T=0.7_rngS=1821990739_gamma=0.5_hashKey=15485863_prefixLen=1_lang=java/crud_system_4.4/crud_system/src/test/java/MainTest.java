import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        assertTrue(!result2.isOk() && "duplicate".equals(result2.getError()));
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("abc_01", "First Record");
        assertTrue(result1.isOk());
        long id1 = result1.getValue().getId();

        Main.Result<Main.Record> result2 = store.create("abc_02", "Second Record");
        assertTrue(result2.isOk());
        long id2 = result2.getValue().getId();

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated First Record");
        assertTrue(updateResult.isOk() && "Updated First Record".equals(updateResult.getValue().getName()));

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk() && deleteResult.getValue());

        // Read records
        Main.Result<Main.Record> readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk() && "Updated First Record".equals(readByIdResult.getValue().getName()));

        Main.Result<Main.Record> readByCodeResult = store.readByCode("abc_01");
        assertTrue(readByCodeResult.isOk() && "Updated First Record".equals(readByCodeResult.getValue().getName()));

        // List with pagination
        Main.Page<Main.Record> listPage = store.list("", 0, 10);
        assertEquals(1, listPage.getTotal());
        assertEquals(1, listPage.getItems().size());
        assertEquals(id1, listPage.getItems().get(0).getId());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());

        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(3, auditEvents.get(2).getSeq());

        assertEquals(id1, auditEvents.get(0).getRecordId());
        assertEquals(id1, auditEvents.get(1).getRecordId());
        assertEquals(id2, auditEvents.get(2).getRecordId());

        assertEquals("abc_01", auditEvents.get(0).getCode());
        assertEquals("abc_01", auditEvents.get(1).getCode());
        assertEquals("abc_02", auditEvents.get(2).getCode());

        assertEquals("First Record", auditEvents.get(0).getName());
        assertEquals("Updated First Record", auditEvents.get(1).getName());
        assertEquals("Second Record", auditEvents.get(2).getName());
    }
}