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
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertEquals(false, result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Verify reads
        Main.Result<Main.Record> readByIdResult = store.readById(updatedRecord1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("UpdatedName1", readByIdResult.getValue().getName());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals("UpdatedName1", readByCodeResult.getValue().getName());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("UpdatedName1", listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(1L, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("Name1", auditEvents.get(0).getName());

        assertEquals(2L, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals("CODE2", auditEvents.get(1).getCode());
        assertEquals("Name2", auditEvents.get(1).getName());

        assertEquals(3L, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals("CODE1", auditEvents.get(2).getCode());
        assertEquals("UpdatedName1", auditEvents.get(2).getName());

        assertEquals(4L, auditEvents.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals("CODE2", auditEvents.get(3).getCode());
        assertEquals("Name2", auditEvents.get(3).getName());
    }
}