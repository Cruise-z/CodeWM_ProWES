import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final StringBuilder outContent = new StringBuilder();
        final java.io.ByteArrayOutputStream outStream = new java.io.ByteArrayOutputStream() {
            @Override
            public void write(int b) {
                outContent.append((char) b);
            }
        };

        System.setOut(new java.io.PrintStream(outStream));

        Main.main(new String[]{});

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
        System.setOut(System.out); // Reset System.out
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

        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        assertEquals(record1, resultReadById.getValue());

        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE1");
        assertTrue(resultReadByCode.isOk());
        assertEquals(record1, resultReadByCode.getValue());

        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk());
        assertEquals("UpdatedName1", resultUpdate.getValue().getName());

        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal());
        assertEquals(1, page.getItems().size());
        assertEquals(record1, page.getItems().get(0));

        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        Main.AuditEvent eventCreate1 = audits.get(0);
        assertEquals(1L, eventCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, eventCreate1.getType());
        assertEquals(record1.getId(), eventCreate1.getRecordId());
        assertEquals("CODE1", eventCreate1.getCode());
        assertEquals("Name1", eventCreate1.getName());

        Main.AuditEvent eventCreate2 = audits.get(1);
        assertEquals(2L, eventCreate2.getSeq());
        assertEquals(Main.EventType.CREATE, eventCreate2.getType());
        assertEquals(record2.getId(), eventCreate2.getRecordId());
        assertEquals("CODE2", eventCreate2.getCode());
        assertEquals("Name2", eventCreate2.getName());

        Main.AuditEvent eventUpdate = audits.get(2);
        assertEquals(3L, eventUpdate.getSeq());
        assertEquals(Main.EventType.UPDATE, eventUpdate.getType());
        assertEquals(record1.getId(), eventUpdate.getRecordId());
        assertEquals("CODE1", eventUpdate.getCode());
        assertEquals("UpdatedName1", eventUpdate.getName());
    }
}