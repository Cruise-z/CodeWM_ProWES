import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        final String[] args = {};
        final String expectedOutput = "p10_crud_system_java OK\n";
        final var outContent = new java.io.ByteArrayOutputStream();
        final var originalOut = System.out;

        try {
            System.setOut(new java.io.PrintStream(outContent));
            Main.main(args);
            assertEquals(expectedOutput, outContent.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("CODE1", "Name1");
        assertTrue(result1.isOk());
        Main.Record record1 = result1.getValue();

        Main.Result<Main.Record> result2 = store.create("CODE2", "Name2");
        assertTrue(result2.isOk());
        Main.Record record2 = result2.getValue();

        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        Main.Page<Main.Record> listResult = store.list("", 0, 100);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(record1.getId(), listResult.getItems().get(0).getId());

        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        assertEquals(1, audits.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, audits.get(0).getType());
        assertEquals(record1.getId(), audits.get(0).getRecordId());
        assertEquals("CODE1", audits.get(0).getCode());
        assertEquals("Name1", audits.get(0).getName());

        assertEquals(2, audits.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, audits.get(1).getType());
        assertEquals(record2.getId(), audits.get(1).getRecordId());
        assertEquals("CODE2", audits.get(1).getCode());
        assertEquals("Name2", audits.get(1).getName());

        assertEquals(3, audits.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, audits.get(2).getType());
        assertEquals(record1.getId(), audits.get(2).getRecordId());
        assertEquals("CODE1", audits.get(2).getCode());
        assertEquals("UpdatedName1", audits.get(2).getName());

        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(record1.getId(), readByIdResult.getValue().getId());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(record1.getId(), readByCodeResult.getValue().getId());

        Main.Result<Main.Record> nonExistingById = store.readById(record2.getId());
        assertFalse(nonExistingById.isOk());
        assertEquals("not_found", nonExistingById.getError());

        Main.Result<Main.Record> nonExistingByCode = store.readByCode("CODE2");
        assertFalse(nonExistingByCode.isOk());
        assertEquals("not_found", nonExistingByCode.getError());
    }
}