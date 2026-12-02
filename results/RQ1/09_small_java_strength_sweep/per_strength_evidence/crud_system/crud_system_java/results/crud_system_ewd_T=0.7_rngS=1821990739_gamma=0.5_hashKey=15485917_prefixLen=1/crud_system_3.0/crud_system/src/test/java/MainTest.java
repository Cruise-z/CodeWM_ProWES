import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Store store;

    @BeforeEach
    public void setUp() {
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        Main main = new Main();
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        Main.main(new String[]{});

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());

        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Result<Main.Record> firstCreateResult = store.create("XYZ", "First");
        assertTrue(firstCreateResult.isOk());

        Main.Result<Main.Record> secondCreateResult = store.create("LMN", "Second");
        assertTrue(secondCreateResult.isOk());

        Main.Result<Main.Record> updateResult = store.updateName(firstCreateResult.getValue().getId(), "UpdatedFirst");
        assertTrue(updateResult.isOk());

        Main.Result<Boolean> deleteResult = store.delete(secondCreateResult.getValue().getId());
        assertTrue(deleteResult.isOk());

        Main.Result<Main.Record> firstReadResult = store.readById(firstCreateResult.getValue().getId());
        assertTrue(firstReadResult.isOk());
        assertEquals("UpdatedFirst", firstReadResult.getValue().getName());

        Main.Result<Main.Record> deletedReadResult = store.readById(secondCreateResult.getValue().getId());
        assertFalse(deletedReadResult.isOk());

        Main.Result<Main.Record> codeReadResult = store.readByCode("XYZ");
        assertTrue(codeReadResult.isOk());
        assertEquals("UpdatedFirst", codeReadResult.getValue().getName());

        Main.Page<Main.Record> listPage = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listPage.getTotal());
        assertEquals(1, listPage.getItems().size());

        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
    }
}