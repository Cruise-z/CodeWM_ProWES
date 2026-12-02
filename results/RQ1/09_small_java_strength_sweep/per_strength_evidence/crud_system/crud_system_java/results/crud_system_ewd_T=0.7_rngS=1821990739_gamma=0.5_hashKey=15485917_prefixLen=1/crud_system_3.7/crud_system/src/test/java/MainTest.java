import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(byteArrayOutputStream);
        System.setOut(printStream);

        Main.main(new String[]{});

        printStream.close();
        System.setOut(System.out);

        assertEquals("p10_crud_system_java OK\n", byteArrayOutputStream.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());

        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Record");
        Main.Record firstRecord = firstCreateResult.getValue();
        assertNotNull(firstRecord);
        assertEquals(1, firstRecord.getId());
        assertEquals("CODE1", firstRecord.getCode());
        assertEquals("First Record", firstRecord.getName());

        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");
        Main.Record secondRecord = secondCreateResult.getValue();
        assertNotNull(secondRecord);
        assertEquals(2, secondRecord.getId());
        assertEquals("CODE2", secondRecord.getCode());
        assertEquals("Second Record", secondRecord.getName());

        Main.Result<Main.Record> updateResult = store.updateName(1, "Updated First Record");
        Main.Record updatedRecord = updateResult.getValue();
        assertNotNull(updatedRecord);
        assertEquals(1, updatedRecord.getId());
        assertEquals("CODE1", updatedRecord.getCode());
        assertEquals("Updated First Record", updatedRecord.getName());

        Main.Result<Boolean> deleteResult = store.delete(2);
        assertTrue(deleteResult.isOk());

        Main.Result<Main.Record> readByIdAfterDelete = store.readById(2);
        assertFalse(readByIdAfterDelete.isOk());

        Main.Result<Main.Record> readByCodeAfterDelete = store.readByCode("CODE2");
        assertFalse(readByCodeAfterDelete.isOk());

        Main.Result<Main.Record> readByIdAfterUpdate = store.readById(1);
        Main.Record recordAfterUpdate = readByIdAfterUpdate.getValue();
        assertNotNull(recordAfterUpdate);
        assertEquals(1, recordAfterUpdate.getId());
        assertEquals("CODE1", recordAfterUpdate.getCode());
        assertEquals("Updated First Record", recordAfterUpdate.getName());

        Main.Result<Main.Record> readByCodeAfterUpdate = store.readByCode("CODE1");
        Main.Record recordAfterCodeUpdate = readByCodeAfterUpdate.getValue();
        assertNotNull(recordAfterCodeUpdate);
        assertEquals(1, recordAfterCodeUpdate.getId());
        assertEquals("CODE1", recordAfterCodeUpdate.getCode());
        assertEquals("Updated First Record", recordAfterCodeUpdate.getName());

        Main.Page<Main.Record> page = store.list("", 0, Integer.MAX_VALUE);
        List<Main.Record> items = page.getItems();
        assertEquals(1, page.getTotal());
        assertEquals(1, items.size());
        Main.Record listedRecord = items.get(0);
        assertEquals(1, listedRecord.getId());
        assertEquals("CODE1", listedRecord.getCode());
        assertEquals("Updated First Record", listedRecord.getName());

        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent firstEvent = auditEvents.get(0);
        assertEquals(1, firstEvent.getSeq());
        assertEquals(Main.AuditEvent.EventType.CREATE, firstEvent.getType());
        assertEquals(1, firstEvent.getRecordId());
        assertEquals("CODE1", firstEvent.getCode());
        assertEquals("First Record", firstEvent.getName());

        Main.AuditEvent secondEvent = auditEvents.get(1);
        assertEquals(2, secondEvent.getSeq());
        assertEquals(Main.AuditEvent.EventType.UPDATE, secondEvent.getType());
        assertEquals(1, secondEvent.getRecordId());
        assertEquals("CODE1", secondEvent.getCode());
        assertEquals("Updated First Record", secondEvent.getName());

        Main.AuditEvent thirdEvent = auditEvents.get(2);
        assertEquals(3, thirdEvent.getSeq());
        assertEquals(Main.AuditEvent.EventType.DELETE, thirdEvent.getType());
        assertEquals(2, thirdEvent.getRecordId());
        assertEquals("CODE2", thirdEvent.getCode());
        assertEquals("Second Record", thirdEvent.getName());
    }
}