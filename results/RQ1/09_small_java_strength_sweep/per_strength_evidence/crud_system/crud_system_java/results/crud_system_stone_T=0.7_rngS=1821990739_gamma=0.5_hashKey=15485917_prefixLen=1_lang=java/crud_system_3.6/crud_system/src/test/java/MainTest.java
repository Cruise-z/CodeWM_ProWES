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

        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");
        Main.Record secondRecord = secondCreateResult.getValue();
        assertNotNull(secondRecord);
        assertEquals(2, secondRecord.getId());

        Main.Result<Main.Record> readFirstResult = store.readById(1);
        Main.Record readFirstRecord = readFirstResult.getValue();
        assertNotNull(readFirstRecord);
        assertEquals(1, readFirstRecord.getId());
        assertEquals("CODE1", readFirstRecord.getCode());

        Main.Result<Main.Record> updateFirstResult = store.updateName(1, "Updated First Record");
        Main.Record updatedFirstRecord = updateFirstResult.getValue();
        assertNotNull(updatedFirstRecord);
        assertEquals(1, updatedFirstRecord.getId());
        assertEquals("CODE1", updatedFirstRecord.getCode());
        assertEquals("Updated First Record", updatedFirstRecord.getName());

        Main.Result<Boolean> deleteSecondResult = store.delete(2);
        assertTrue(deleteSecondResult.isOk());

        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        Main.Record listedRecord = items.get(0);
        assertNotNull(listedRecord);
        assertEquals(1, listedRecord.getId());
        assertEquals("CODE1", listedRecord.getCode());
        assertEquals("Updated First Record", listedRecord.getName());

        List<Main.AuditEvent> auditResults = store.audit();
        assertNotNull(auditResults);
        assertEquals(3, auditResults.size());

        Main.AuditEvent firstAuditEvent = auditResults.get(0);
        assertNotNull(firstAuditEvent);
        assertEquals(1, firstAuditEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstAuditEvent.getType());
        assertEquals(1, firstAuditEvent.getRecordId());
        assertEquals("CODE1", firstAuditEvent.getCode());
        assertEquals("First Record", firstAuditEvent.getName());

        Main.AuditEvent secondAuditEvent = auditResults.get(1);
        assertNotNull(secondAuditEvent);
        assertEquals(2, secondAuditEvent.getSeq());
        assertEquals(Main.EventType.CREATE, secondAuditEvent.getType());
        assertEquals(2, secondAuditEvent.getRecordId());
        assertEquals("CODE2", secondAuditEvent.getCode());
        assertEquals("Second Record", secondAuditEvent.getName());

        Main.AuditEvent thirdAuditEvent = auditResults.get(2);
        assertNotNull(thirdAuditEvent);
        assertEquals(3, thirdAuditEvent.getSeq());
        assertEquals(Main.EventType.DELETE, thirdAuditEvent.getType());
        assertEquals(2, thirdAuditEvent.getRecordId());
        assertEquals("CODE2", thirdAuditEvent.getCode());
        assertEquals("Second Record", thirdAuditEvent.getName());
    }
}