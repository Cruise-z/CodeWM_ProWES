import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture stdout
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        // Invoke main
        Main.main(new String[]{});

        // Reset stdout
        System.setOut(originalOut);

        // Assert output
        assertEquals("p10_crud_system_java OK\n", outputStream.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create duplicate record with different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> resultCreate1 = store.create("ABC", "First");
        assertTrue(resultCreate1.isOk());
        Main.Record record1 = resultCreate1.getValue();

        Main.Result<Main.Record> resultCreate2 = store.create("DEF", "Second");
        assertTrue(resultCreate2.isOk());
        Main.Record record2 = resultCreate2.getValue();

        // Update name of first record
        Main.Result<Main.Record> resultUpdate = store.updateName(record1.getId(), "Updated First");
        assertTrue(resultUpdate.isOk());
        Main.Record updatedRecord1 = resultUpdate.getValue();
        assertEquals("Updated First", updatedRecord1.getName());

        // Delete second record
        Main.Result<Boolean> resultDelete = store.delete(record2.getId());
        assertTrue(resultDelete.isOk());

        // Verify audit
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        Main.AuditEvent auditCreate1 = audits.get(0);
        assertEquals(1L, auditCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(record1.getId(), auditCreate1.getRecordId());
        assertEquals("ABC", auditCreate1.getCode());
        assertEquals("First", auditCreate1.getName());

        Main.AuditEvent auditUpdate1 = audits.get(1);
        assertEquals(2L, auditUpdate1.getSeq());
        assertEquals(Main.EventType.UPDATE, auditUpdate1.getType());
        assertEquals(record1.getId(), auditUpdate1.getRecordId());
        assertEquals("ABC", auditUpdate1.getCode());
        assertEquals("First", auditUpdate1.getName());  // Name captured at event time

        Main.AuditEvent auditDelete2 = audits.get(2);
        assertEquals(3L, auditDelete2.getSeq());
        assertEquals(Main.EventType.DELETE, auditDelete2.getType());
        assertEquals(record2.getId(), auditDelete2.getRecordId());
        assertEquals("DEF", auditDelete2.getCode());
        assertEquals("Second", auditDelete2.getName());

        // Verify list
        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal());
        List<Main.Record> records = page.getItems();
        assertEquals(1, records.size());

        Main.Record listedRecord = records.get(0);
        assertEquals(record1.getId(), listedRecord.getId());
        assertEquals("ABC", listedRecord.getCode());
        assertEquals("Updated First", listedRecord.getName());
    }
}