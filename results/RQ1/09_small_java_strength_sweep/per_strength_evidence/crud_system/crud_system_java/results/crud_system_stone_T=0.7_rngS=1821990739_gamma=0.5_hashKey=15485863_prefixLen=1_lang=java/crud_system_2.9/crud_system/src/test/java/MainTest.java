import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        final StringBuilder output = new StringBuilder();
        final PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(new OutputStream() {
                @Override
                public void write(int b) {
                    output.append((char) b);
                }
            }));

            Main.main(new String[]{});

            assertEquals("p10_crud_system_java OK\n", output.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create second record with the same code (different case)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertEquals(false, result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        long id1 = result1.getValue().getId();

        Main.Result<Main.Record> result2 = store.create("DEF", "Second");
        assertTrue(result2.isOk());
        long id2 = result2.getValue().getId();

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated First");
        assertTrue(updateResult.isOk());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());

        // Read records
        Main.Result<Main.Record> readResultById1 = store.readById(id1);
        assertTrue(readResultById1.isOk());
        assertEquals("Updated First", readResultById1.getValue().getName());

        Main.Result<Main.Record> readResultById2 = store.readById(id2);
        assertEquals(false, readResultById2.isOk());
        assertEquals("not_found", readResultById2.getError());

        Main.Result<Main.Record> readResultByCode1 = store.readByCode("ABC");
        assertTrue(readResultByCode1.isOk());
        assertEquals(id1, readResultByCode1.getValue().getId());

        Main.Result<Main.Record> readResultByCode2 = store.readByCode("DEF");
        assertEquals(false, readResultByCode2.isOk());
        assertEquals("not_found", readResultByCode2.getError());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(id1, listResult.getItems().get(0).getId());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
    }
}