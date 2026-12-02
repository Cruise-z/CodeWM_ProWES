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

        Main.Result<Main.Record> readByIdResult = store.readById(firstCreateResult.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("UpdatedFirst", readByIdResult.getValue().getName());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ");
        assertTrue(readByCodeResult.isOk());
        assertEquals("UpdatedFirst", readByCodeResult.getValue().getName());

        Main.Result<Main.Record> notFoundResult = store.readById(123L);
        assertFalse(notFoundResult.isOk());
        assertEquals("not_found", notFoundResult.getError());

        Main.Page<Main.Record> pageResult = store.list("", 0, 100);
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getItems().size());
        assertEquals("XYZ", pageResult.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", pageResult.getItems().get(0).getName());

        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent firstEvent = auditEvents.get(0);
        assertEquals(1, firstEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstEvent.getType());
        assertEquals(1, firstEvent.getRecordId());
        assertEquals("XYZ", firstEvent.getCode());
        assertEquals("First", firstEvent.getName());

        Main.AuditEvent secondEvent = auditEvents.get(1);
        assertEquals(2, secondEvent.getSeq());
        assertEquals(Main.EventType.CREATE, secondEvent.getType());
        assertEquals(2, secondEvent.getRecordId());
        assertEquals("LMN", secondEvent.getCode());
        assertEquals("Second", secondEvent.getName());

        Main.AuditEvent thirdEvent = auditEvents.get(2);
        assertEquals(3, thirdEvent.getSeq());
        assertEquals(Main.EventType.DELETE, thirdEvent.getType());
        assertEquals(2, thirdEvent.getRecordId());
        assertEquals("LMN", thirdEvent.getCode());
        assertEquals("Second", thirdEvent.getName());
    }
}