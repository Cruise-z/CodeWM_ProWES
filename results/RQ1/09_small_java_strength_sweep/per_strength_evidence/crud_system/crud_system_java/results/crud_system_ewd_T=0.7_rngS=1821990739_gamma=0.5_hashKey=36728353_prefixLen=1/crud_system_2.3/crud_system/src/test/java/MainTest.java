import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        Main.main(new String[]{});

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
        System.setOut(System.out); // Reset System.out
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());

        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertTrue(!createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "First");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("LMN", "Second");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedFirst");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("UpdatedFirst", updatedRecord1.getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read updated record by ID
        Main.Result<Main.Record> readResultById = store.readById(record1.getId());
        assertTrue(readResultById.isOk());
        Main.Record readRecordById = readResultById.getValue();
        assertEquals("XYZ", readRecordById.getCode());
        assertEquals("UpdatedFirst", readRecordById.getName());

        // Read non-existent record by ID
        Main.Result<Main.Record> readNonExistentById = store.readById(record2.getId());
        assertTrue(!readNonExistentById.isOk());
        assertEquals("not_found", readNonExistentById.getError());

        // Read updated record by Code
        Main.Result<Main.Record> readResultByCode = store.readByCode("XYZ");
        assertTrue(readResultByCode.isOk());
        Main.Record readRecordByCode = readResultByCode.getValue();
        assertEquals("XYZ", readRecordByCode.getCode());
        assertEquals("UpdatedFirst", readRecordByCode.getName());

        // Read non-existent record by Code
        Main.Result<Main.Record> readNonExistentByCode = store.readByCode("LMN");
        assertTrue(!readNonExistentByCode.isOk());
        assertEquals("not_found", readNonExistentByCode.getError());

        // List all records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("XYZ", items.get(0).getCode());
        assertEquals("UpdatedFirst", items.get(0).getName());

        // Audit events order/type/seq
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("XYZ", event1.getCode());
        assertEquals("First", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(record1.getId(), event2.getRecordId());
        assertEquals("XYZ", event2.getCode());
        assertEquals("UpdatedFirst", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals("LMN", event3.getCode());
        assertEquals("Second", event3.getName());
    }
}