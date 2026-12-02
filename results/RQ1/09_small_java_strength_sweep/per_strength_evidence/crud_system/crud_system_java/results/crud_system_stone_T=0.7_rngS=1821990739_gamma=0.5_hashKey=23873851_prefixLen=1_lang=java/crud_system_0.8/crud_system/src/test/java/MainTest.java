import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[]{});

        // Reset System.out to normal
        System.setOut(System.out);

        // Assert the printed message
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create a duplicate record (case-insensitive)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> resultCreate1 = store.create("ABC", "First");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("DEF", "Second");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "Updated First");
        assertTrue(resultUpdate.isOk());
        Main.Record updatedRecord1 = resultUpdate.getValue();
        assertEquals("Updated First", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());

        // Read by ID and Code
        Main.Result<Main.Record> resultReadById = store.readById(record1.getId());
        assertTrue(resultReadById.isOk());
        assertEquals(updatedRecord1, resultReadById.getValue());

        Main.Result<Main.Record> resultReadByCode = store.readByCode("ABC");
        assertTrue(resultReadByCode.isOk());
        assertEquals(updatedRecord1, resultReadByCode.getValue());

        // List all records
        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal());
        assertEquals(1, page.getItems().size());
        assertEquals(updatedRecord1, page.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        Main.AuditEvent audit1 = audits.get(0);
        assertEquals(1, audit1.getSeq());
        assertEquals(Main.EventType.CREATE, audit1.getType());
        assertEquals(record1.getId(), audit1.getRecordId());
        assertEquals("ABC", audit1.getCode());
        assertEquals("First", audit1.getName());

        Main.AuditEvent audit2 = audits.get(1);
        assertEquals(2, audit2.getSeq());
        assertEquals(Main.EventType.CREATE, audit2.getType());
        assertEquals(record2.getId(), audit2.getRecordId());
        assertEquals("DEF", audit2.getCode());
        assertEquals("Second", audit2.getName());

        Main.AuditEvent audit3 = audits.get(2);
        assertEquals(3, audit3.getSeq());
        assertEquals(Main.EventType.UPDATE, audit3.getType());
        assertEquals(record1.getId(), audit3.getRecordId());
        assertEquals("ABC", audit3.getCode());
        assertEquals("Updated First", audit3.getName());
    }
}