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

        Main.Result<Main.Record> updateNameResult = store.updateName(firstRecord.getId(), "Updated First Record");
        Main.Record updatedRecord = updateNameResult.getValue();
        assertNotNull(updatedRecord);
        assertEquals("CODE1", updatedRecord.getCode());
        assertEquals("Updated First Record", updatedRecord.getName());

        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        Main.Result<Main.Record> firstReadResult = store.readById(firstRecord.getId());
        Main.Record fetchedFirstRecord = firstReadResult.getValue();
        assertNotNull(fetchedFirstRecord);
        assertEquals(1, fetchedFirstRecord.getId());
        assertEquals("CODE1", fetchedFirstRecord.getCode());
        assertEquals("Updated First Record", fetchedFirstRecord.getName());

        Main.Result<Main.Record> deletedReadResult = store.readById(secondRecord.getId());
        assertFalse(deletedReadResult.isOk());

        Main.Result<Main.Record> codeReadResult = store.readByCode("CODE1");
        Main.Record fetchedByCodeRecord = codeReadResult.getValue();
        assertNotNull(fetchedByCodeRecord);
        assertEquals(1, fetchedByCodeRecord.getId());
        assertEquals("CODE1", fetchedByCodeRecord.getCode());
        assertEquals("Updated First Record", fetchedByCodeRecord.getName());

        Main.Result<Main.Record> nonExistentReadResult = store.readByCode("CODE2");
        assertFalse(nonExistentReadResult.isOk());

        Main.Page<Main.Record> page = store.list("", 0, 1000);
        List<Main.Record> pageItems = page.getItems();
        assertEquals(1, page.getTotal());
        assertEquals(1, pageItems.size());
        Main.Record paginatedRecord = pageItems.get(0);
        assertNotNull(paginatedRecord);
        assertEquals(1, paginatedRecord.getId());
        assertEquals("CODE1", paginatedRecord.getCode());
        assertEquals("Updated First Record", paginatedRecord.getName());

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