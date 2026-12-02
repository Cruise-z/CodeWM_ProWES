import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream old = System.out;

        System.setOut(ps);

        Main.main(new String[]{});

        System.out.flush();
        System.setOut(old);

        assertEquals("p10_crud_system_java OK\n", baos.toString());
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
        assertTrue(firstCreateResult.isOk());

        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");
        assertTrue(secondCreateResult.isOk());

        Main.Result<Main.Record> updateNameResult = store.updateName(firstCreateResult.getValue().getId(), "Updated First Record");
        assertTrue(updateNameResult.isOk());

        Main.Result<Boolean> deleteResult = store.delete(secondCreateResult.getValue().getId());
        assertTrue(deleteResult.isOk());

        Main.Result<Main.Record> firstReadById = store.readById(firstCreateResult.getValue().getId());
        assertTrue(firstReadById.isOk());
        assertEquals("CODE1", firstReadById.getValue().getCode());
        assertEquals("Updated First Record", firstReadById.getValue().getName());

        Main.Result<Main.Record> firstReadByCode = store.readByCode("CODE1");
        assertTrue(firstReadByCode.isOk());
        assertEquals("CODE1", firstReadByCode.getValue().getCode());
        assertEquals("Updated First Record", firstReadByCode.getValue().getName());

        Main.Result<Main.Record> nonExistentReadById = store.readById(123L);  // Some non-existent ID
        assertFalse(nonExistentReadById.isOk());
        assertEquals("not_found", nonExistentReadById.getError());

        Main.Result<Main.Record> nonExistentReadByCode = store.readByCode("CODE123");  // Some non-existent CODE
        assertFalse(nonExistentReadByCode.isOk());
        assertEquals("not_found", nonExistentReadByCode.getError());

        Main.Page<Main.Record> resultListAll = store.list("", 0, Integer.MAX_VALUE);
        List<Main.Record> resultListAllItems = resultListAll.getItems();
        assertEquals(1, resultListAll.getTotal());
        assertEquals(1, resultListAllItems.size());

        Main.Record recordFromResult = resultListAllItems.get(0);
        assertEquals(1, recordFromResult.getId());
        assertEquals("CODE1", recordFromResult.getCode());
        assertEquals("Updated First Record", recordFromResult.getName());

        Main.Record recordFromId = store.readById(1).getValue();
        Main.Record recordFromCode = store.readByCode("CODE1").getValue();

        assertNotNull(recordFromId);
        assertNotNull(recordFromCode);

        assertEquals(1, recordFromId.getId());
        assertEquals(1, recordFromCode.getId());
        assertEquals("CODE1", recordFromId.getCode());
        assertEquals("CODE1", recordFromCode.getCode());

        List<Main.AuditEvent> auditList = store.audit();
        assertEquals(3, auditList.size());

        Main.AuditEvent firstEvent = auditList.get(0);
        Main.AuditEvent secondEvent = auditList.get(1);
        Main.AuditEvent thirdEvent = auditList.get(2);

        assertNotNull(firstEvent);
        assertNotNull(secondEvent);
        assertNotNull(thirdEvent);

        assertEquals(1, firstEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstEvent.getType());
        assertEquals(1, firstEvent.getRecordId());
        assertEquals("CODE1", firstEvent.getCode());
        assertEquals("First Record", firstEvent.getName());

        assertEquals(2, secondEvent.getSeq());
        assertEquals(Main.EventType.CREATE, secondEvent.getType());
        assertEquals(2, secondEvent.getRecordId());
        assertEquals("CODE2", secondEvent.getCode());
        assertEquals("Second Record", secondEvent.getName());

        assertEquals(3, thirdEvent.getSeq());
        assertEquals(Main.EventType.DELETE, thirdEvent.getType());
        assertEquals(2, thirdEvent.getRecordId());
        assertEquals("CODE2", thirdEvent.getCode());
        assertEquals("Second Record", thirdEvent.getName());
    }
}