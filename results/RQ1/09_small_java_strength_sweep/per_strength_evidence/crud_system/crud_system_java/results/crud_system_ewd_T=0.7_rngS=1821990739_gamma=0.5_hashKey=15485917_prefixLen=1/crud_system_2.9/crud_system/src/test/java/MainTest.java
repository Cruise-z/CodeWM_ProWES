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
        Main.Record firstRecord = firstCreateResult.getValue();
        assertNotNull(firstRecord);

        Main.Result<Main.Record> secondCreateResult = store.create("uvw", "Second");
        assertTrue(secondCreateResult.isOk());
        Main.Record secondRecord = secondCreateResult.getValue();
        assertNotNull(secondRecord);

        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "UpdatedFirst");
        assertTrue(updateResult.isOk());

        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        Main.Result<Main.Record> firstReadResult = store.readById(firstRecord.getId());
        assertTrue(firstReadResult.isOk());
        Main.Record updatedRecord = firstReadResult.getValue();
        assertNotNull(updatedRecord);
        assertEquals("UpdatedFirst", updatedRecord.getName());

        Main.Result<Main.Record> secondReadResult = store.readById(secondRecord.getId());
        assertFalse(secondReadResult.isOk());

        Main.Result<Main.Record> thirdCreateResult = store.create("xyz", "Third"); // duplicate code
        assertFalse(thirdCreateResult.isOk());

        Main.Result<Main.Record> thirdCreateUniqueResult = store.create("pqr", "Third");
        assertTrue(thirdCreateUniqueResult.isOk());

        Main.Result<Main.Record> thirdCreateUniqueByNameResult = store.readByCode("pqr");
        assertTrue(thirdCreateUniqueByNameResult.isOk());

        Main.Page<Main.Record> pageResult = store.list("", 0, 100);
        List<Main.Record> items = pageResult.getItems();
        assertEquals(2, pageResult.getTotal());
        assertEquals(2, items.size());
        assertEquals("XYZ", items.get(0).getCode());
        assertEquals("pqr", items.get(1).getCode());

        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        Main.AuditEvent firstEvent = auditEvents.get(0);
        Main.AuditEvent secondEvent = auditEvents.get(1);
        Main.AuditEvent thirdEvent = auditEvents.get(2);
        Main.AuditEvent fourthEvent = auditEvents.get(3);

        assertEquals(1, firstEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstEvent.getType());
        assertEquals(1, firstEvent.getRecordId());
        assertEquals("XYZ", firstEvent.getCode());
        assertEquals("First", firstEvent.getName());

        assertEquals(2, secondEvent.getSeq());
        assertEquals(Main.EventType.CREATE, secondEvent.getType());
        assertEquals(2, secondEvent.getRecordId());
        assertEquals("uvw", secondEvent.getCode());
        assertEquals("Second", secondEvent.getName());

        assertEquals(3, thirdEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, thirdEvent.getType());
        assertEquals(1, thirdEvent.getRecordId());
        assertEquals("XYZ", thirdEvent.getCode());
        assertEquals("UpdatedFirst", thirdEvent.getName());

        assertEquals(4, fourthEvent.getSeq());
        assertEquals(Main.EventType.DELETE, fourthEvent.getType());
        assertEquals(2, fourthEvent.getRecordId());
        assertEquals("uvw", fourthEvent.getCode());
        assertEquals("Second", fourthEvent.getName());
    }
}