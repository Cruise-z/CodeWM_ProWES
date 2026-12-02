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

        Main.Result<Main.Record> readFirstResult = store.readById(firstRecord.getId());
        assertTrue(readFirstResult.isOk());
        Main.Record updatedRecord = readFirstResult.getValue();
        assertNotNull(updatedRecord);
        assertEquals("UpdatedFirst", updatedRecord.getName());

        Main.Result<Main.Record> readSecondResult = store.readById(secondRecord.getId());
        assertFalse(readSecondResult.isOk());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("xyz");
        assertTrue(readByCodeResult.isOk());
        Main.Record recordByCode = readByCodeResult.getValue();
        assertNotNull(recordByCode);
        assertEquals("xyz", recordByCode.getCode());

        Main.Page<Main.Record> listAllResult = store.list("", 0, 100);
        assertEquals(1, listAllResult.getTotal());
        List<Main.Record> allRecords = listAllResult.getItems();
        assertEquals(1, allRecords.size());
        assertEquals("xyz", allRecords.get(0).getCode());

        Main.Page<Main.Record> listFilteredResult = store.list("updatedfirst", 0, 1);
        assertEquals(1, listFilteredResult.getTotal());
        List<Main.Record> filteredRecords = listFilteredResult.getItems();
        assertEquals(1, filteredRecords.size());
        assertEquals("xyz", filteredRecords.get(0).getCode());

        Main.Page<Main.Record> listPaginatedResult = store.list("xyz", 0, 0);
        assertEquals(1, listPaginatedResult.getTotal());
        List<Main.Record> paginatedRecords = listPaginatedResult.getItems();
        assertEquals(0, paginatedRecords.size());

        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent firstEvent = auditEvents.get(0);
        assertEquals(1, firstEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstEvent.getType());
        assertEquals(1L, firstEvent.getRecordId());
        assertEquals("XYZ", firstEvent.getCode());
        assertEquals("First", firstEvent.getName());

        Main.AuditEvent secondEvent = auditEvents.get(1);
        assertEquals(2, secondEvent.getSeq());
        assertEquals(Main.EventType.CREATE, secondEvent.getType());
        assertEquals(2L, secondEvent.getRecordId());
        assertEquals("uvw", secondEvent.getCode());
        assertEquals("Second", secondEvent.getName());

        Main.AuditEvent thirdEvent = auditEvents.get(2);
        assertEquals(3, thirdEvent.getSeq());
        assertEquals(Main.EventType.DELETE, thirdEvent.getType());
        assertEquals(2L, thirdEvent.getRecordId());
        assertEquals("uvw", thirdEvent.getCode());
        assertEquals("Second", thirdEvent.getName());
    }
}