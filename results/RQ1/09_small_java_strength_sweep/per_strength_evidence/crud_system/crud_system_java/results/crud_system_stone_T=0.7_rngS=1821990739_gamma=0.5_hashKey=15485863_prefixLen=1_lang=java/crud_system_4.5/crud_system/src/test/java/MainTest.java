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
        assertEquals(Main.EventTypes.DUPLICATE, result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("Code1", "Name1");
        assertTrue(result1.isOk());
        assertEquals("Code1", result1.getValue().getCode());

        Main.Result<Main.Record> result2 = store.create("Code2", "Name2");
        assertTrue(result2.isOk());
        assertEquals("Code2", result2.getValue().getCode());

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(1L, "UpdatedName1");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedName1", updateResult.getValue().getName());

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(2L);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read records
        Main.Result<Main.Record> readResultById = store.readById(1L);
        assertTrue(readResultById.isOk());
        assertEquals("Code1", readResultById.getValue().getCode());

        Main.Result<Main.Record> readResultByCode = store.readByCode("Code1");
        assertTrue(readResultByCode.isOk());
        assertEquals("Code1", readResultByCode.getValue().getCode());

        // List with pagination
        Main.Page<Main.Record> listPage = store.list("", 0, 1);
        assertEquals(1, listPage.getTotal());
        assertEquals(1, listPage.getItems().size());
        assertEquals("Code1", listPage.getItems().get(0).getCode());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventTypes.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventTypes.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventTypes.DELETE, auditEvents.get(2).getType());

        assertEquals("Code1", auditEvents.get(0).getCode());
        assertEquals("Code1", auditEvents.get(1).getCode());
        assertEquals("Code2", auditEvents.get(2).getCode());

        assertEquals("Name1", auditEvents.get(0).getName());
        assertEquals("UpdatedName1", auditEvents.get(1).getName());
        assertEquals("Name2", auditEvents.get(2).getName());
    }
}