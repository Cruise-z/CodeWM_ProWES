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

        Main.Page<Main.Record> resultList = store.list("", 0, 10);
        assertEquals(1, resultList.getTotal());
        assertEquals(1, resultList.getItems().size());

        Main.Record record = resultList.getItems().get(0);
        assertEquals("XYZ", record.getCode());
        assertEquals("UpdatedFirst", record.getName());

        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        Main.AuditEvent firstCreateEvent = auditEvents.get(0);
        assertEquals(1, firstCreateEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstCreateEvent.getType());
        assertEquals(1L, firstCreateEvent.getRecordId());
        assertEquals("XYZ", firstCreateEvent.getCode());
        assertEquals("First", firstCreateEvent.getName());

        Main.AuditEvent secondCreateEvent = auditEvents.get(1);
        assertEquals(2, secondCreateEvent.getSeq());
        assertEquals(Main.EventType.CREATE, secondCreateEvent.getType());
        assertEquals(2L, secondCreateEvent.getRecordId());
        assertEquals("LMN", secondCreateEvent.getCode());
        assertEquals("Second", secondCreateEvent.getName());

        Main.AuditEvent updateEvent = auditEvents.get(2);
        assertEquals(3, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(1L, updateEvent.getRecordId());
        assertEquals("XYZ", updateEvent.getCode());
        assertEquals("UpdatedFirst", updateEvent.getName());

        Main.AuditEvent deleteEvent = auditEvents.get(3);
        assertEquals(4, deleteEvent.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(2L, deleteEvent.getRecordId());
        assertEquals("LMN", deleteEvent.getCode());
        assertEquals("Second", deleteEvent.getName());
    }
}