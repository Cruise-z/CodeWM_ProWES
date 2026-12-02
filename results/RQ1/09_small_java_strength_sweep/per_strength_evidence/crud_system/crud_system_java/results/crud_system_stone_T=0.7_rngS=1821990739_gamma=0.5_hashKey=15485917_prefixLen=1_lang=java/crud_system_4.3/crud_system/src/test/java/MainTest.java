import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Store store;

    @BeforeEach
    public void setUp() {
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream old = System.out;
        try {
            System.setOut(ps);
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", baos.toString());
            assertEquals(old, System.out);
        } finally {
            System.out.flush();
            System.setOut(old);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());

        Main.Result<Main.Record> duplicateCreateResult = store.create("abc", "Second");
        assertFalse(duplicateCreateResult.isOk());
        assertEquals("duplicate", duplicateCreateResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Record");
        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");
        Main.Result<Main.Record> updateNameResult = store.updateName(firstCreateResult.getValue().getId(), "Updated First Record");
        Main.Result<Boolean> deleteResult = store.delete(secondCreateResult.getValue().getId());

        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        Main.AuditEvent firstCreateEvent = auditEvents.get(0);
        Main.AuditEvent secondCreateEvent = auditEvents.get(1);
        Main.AuditEvent updateNameEvent = auditEvents.get(2);
        Main.AuditEvent deleteEvent = auditEvents.get(3);

        assertEquals(1, firstCreateEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstCreateEvent.getType());
        assertEquals(1, firstCreateEvent.getRecordId());
        assertEquals("CODE1", firstCreateEvent.getCode());

        assertEquals(2, secondCreateEvent.getSeq());
        assertEquals(Main.EventType.CREATE, secondCreateEvent.getType());
        assertEquals(2, secondCreateEvent.getRecordId());
        assertEquals("CODE2", secondCreateEvent.getCode());

        assertEquals(3, updateNameEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateNameEvent.getType());
        assertEquals(1, updateNameEvent.getRecordId());
        assertEquals("CODE1", updateNameEvent.getCode());

        assertEquals(4, deleteEvent.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(2, deleteEvent.getRecordId());
        assertEquals("CODE2", deleteEvent.getCode());

        Main.Result<Main.Record> firstReadResult = store.readById(1);
        Main.Result<Main.Record> deletedReadResult = store.readById(2);

        assertNotNull(firstReadResult.getValue());
        assertNull(deletedReadResult.getValue());

        Main.Result<Main.Record> firstCodeReadResult = store.readByCode("CODE1");
        Main.Result<Main.Record> deletedCodeReadResult = store.readByCode("CODE2");

        assertNotNull(firstCodeReadResult.getValue());
        assertNull(deletedCodeReadResult.getValue());

        Main.Page<Main.Record> page = store.list("first", 0, 1);
        List<Main.Record> pageItems = page.getItems();

        assertEquals(1, page.getTotal());
        assertEquals(1, pageItems.size());
        assertEquals(1, pageItems.get(0).getId());

        Main.Record updatedRecord = store.readById(1).getValue();
        assertNotNull(updatedRecord);
        assertEquals(1, updatedRecord.getId());
        assertEquals("CODE1", updatedRecord.getCode());
        assertEquals("Updated First Record", updatedRecord.getName());
    }
}