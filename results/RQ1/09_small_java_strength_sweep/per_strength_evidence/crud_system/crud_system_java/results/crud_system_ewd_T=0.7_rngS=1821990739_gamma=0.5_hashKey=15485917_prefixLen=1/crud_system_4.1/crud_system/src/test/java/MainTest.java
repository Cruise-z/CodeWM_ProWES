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
        Main.Record record1 = firstCreateResult.getValue();
        assertNotNull(record1);
        assertEquals(1, record1.getId());
        assertEquals("CODE1", record1.getCode());
        assertEquals("First Record", record1.getName());

        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");
        Main.Record record2 = secondCreateResult.getValue();
        assertNotNull(record2);
        assertEquals(2, record2.getId());
        assertEquals("CODE2", record2.getCode());
        assertEquals("Second Record", record2.getName());

        Main.Result<Main.Record> updateNameResult = store.updateName(1, "Updated First Record");
        Main.Record updatedRecord1 = updateNameResult.getValue();
        assertNotNull(updatedRecord1);
        assertEquals(1, updatedRecord1.getId());
        assertEquals("CODE1", updatedRecord1.getCode());
        assertEquals("Updated First Record", updatedRecord1.getName());

        Main.Result<Boolean> deleteResult = store.delete(2);
        assertTrue(deleteResult.isOk());

        Main.Result<Main.Record> deletedReadResult = store.readById(2);
        assertFalse(deletedReadResult.isOk());

        Main.Result<Main.Record> existingReadResult = store.readById(1);
        Main.Record existingRecord1 = existingReadResult.getValue();
        assertNotNull(existingRecord1);
        assertEquals(1, existingRecord1.getId());
        assertEquals("CODE1", existingRecord1.getCode());
        assertEquals("Updated First Record", existingRecord1.getName());

        Main.Result<Main.Record> codeReadResult = store.readByCode("CODE1");
        Main.Record foundByCodeRecord = codeReadResult.getValue();
        assertNotNull(foundByCodeRecord);
        assertEquals(1, foundByCodeRecord.getId());
        assertEquals("CODE1", foundByCodeRecord.getCode());
        assertEquals("Updated First Record", foundByCodeRecord.getName());

        Main.Page<Main.Record> page = store.list("", 0, 1000);
        List<Main.Record> pageItems = page.getItems();
        assertEquals(1, page.getTotal());
        assertEquals(1, pageItems.size());
        Main.Record pagedRecord = pageItems.get(0);
        assertNotNull(pagedRecord);
        assertEquals(1, pagedRecord.getId());
        assertEquals("CODE1", pagedRecord.getCode());
        assertEquals("Updated First Record", pagedRecord.getName());

        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent firstEvent = auditEvents.get(0);
        assertNotNull(firstEvent);
        assertEquals(1, firstEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstEvent.getType());
        assertEquals(1, firstEvent.getRecordId());
        assertEquals("CODE1", firstEvent.getCode());
        assertEquals("First Record", firstEvent.getName());

        Main.AuditEvent secondEvent = auditEvents.get(1);
        assertNotNull(secondEvent);
        assertEquals(2, secondEvent.getSeq());
        assertEquals(Main.EventType.CREATE, secondEvent.getType());
        assertEquals(2, secondEvent.getRecordId());
        assertEquals("CODE2", secondEvent.getCode());
        assertEquals("Second Record", secondEvent.getName());

        Main.AuditEvent thirdEvent = auditEvents.get(2);
        assertNotNull(thirdEvent);
        assertEquals(3, thirdEvent.getSeq());
        assertEquals(Main.EventType.DELETE, thirdEvent.getType());
        assertEquals(2, thirdEvent.getRecordId());
        assertEquals("CODE2", thirdEvent.getCode());
        assertEquals("Second Record", thirdEvent.getName());
    }
}