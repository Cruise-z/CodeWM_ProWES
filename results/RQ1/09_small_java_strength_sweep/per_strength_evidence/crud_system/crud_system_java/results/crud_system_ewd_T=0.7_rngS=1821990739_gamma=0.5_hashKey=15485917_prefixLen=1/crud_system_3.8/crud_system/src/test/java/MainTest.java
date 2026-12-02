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
        assertEquals(1, updatedRecord.getId());
        assertEquals("CODE1", updatedRecord.getCode());
        assertEquals("Updated First Record", updatedRecord.getName());

        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        Main.Result<Main.Record> readByIdAfterDelete = store.readById(secondRecord.getId());
        assertFalse(readByIdAfterDelete.isOk());

        Main.Result<Main.Record> readByCodeAfterDelete = store.readByCode("CODE2");
        assertFalse(readByCodeAfterDelete.isOk());

        Main.Page<Main.Record> allRecordsPage = store.list("", 0, Integer.MAX_VALUE);
        List<Main.Record> allRecords = allRecordsPage.getItems();
        assertEquals(1, allRecords.size());
        Main.Record remainingRecord = allRecords.get(0);
        assertNotNull(remainingRecord);
        assertEquals(1, remainingRecord.getId());
        assertEquals("CODE1", remainingRecord.getCode());
        assertEquals("Updated First Record", remainingRecord.getName());
        
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent firstCreateEvent = auditEvents.get(0);
        assertEquals(1, firstCreateEvent.getSeq());
        assertEquals(Main.AuditEvent.EventType.CREATE, firstCreateEvent.getType());
        assertEquals(1, firstCreateEvent.getRecordId());
        assertEquals("CODE1", firstCreateEvent.getCode());
        assertEquals("First Record", firstCreateEvent.getName());

        Main.AuditEvent updateNameEvent = auditEvents.get(1);
        assertEquals(2, updateNameEvent.getSeq());
        assertEquals(Main.AuditEvent.EventType.UPDATE, updateNameEvent.getType());
        assertEquals(1, updateNameEvent.getRecordId());
        assertEquals("CODE1", updateNameEvent.getCode());
        assertEquals("Updated First Record", updateNameEvent.getName());

        Main.AuditEvent deleteEvent = auditEvents.get(2);
        assertEquals(3, deleteEvent.getSeq());
        assertEquals(Main.AuditEvent.EventType.DELETE, deleteEvent.getType());
        assertEquals(2, deleteEvent.getRecordId());
        assertEquals("CODE2", deleteEvent.getCode());
        assertEquals("Second Record", deleteEvent.getName());
    }
}