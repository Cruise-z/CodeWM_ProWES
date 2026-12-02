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
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Third");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("LMN", "Fourth");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedThird");
        assertTrue(updateResult.isOk());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Read records
        Main.Result<Main.Record> readResultById = store.readById(record1.getId());
        assertTrue(readResultById.isOk());
        assertEquals("UpdatedThird", readResultById.getValue().getName());

        Main.Result<Main.Record> readResultByCode = store.readByCode("XYZ");
        assertTrue(readResultByCode.isOk());
        assertEquals("UpdatedThird", readResultByCode.getValue().getName());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals("XYZ", listResult.getItems().get(0).getCode());
        assertEquals("UpdatedThird", listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals("XYZ", auditEvents.get(0).getCode());
        assertEquals("Third", auditEvents.get(0).getName());

        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(record1.getId(), auditEvents.get(1).getRecordId());
        assertEquals("XYZ", auditEvents.get(1).getCode());
        assertEquals("UpdatedThird", auditEvents.get(1).getName());

        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
        assertEquals(record2.getId(), auditEvents.get(2).getRecordId());
        assertEquals("LMN", auditEvents.get(2).getCode());
        assertEquals("Fourth", auditEvents.get(2).getName());
    }
}