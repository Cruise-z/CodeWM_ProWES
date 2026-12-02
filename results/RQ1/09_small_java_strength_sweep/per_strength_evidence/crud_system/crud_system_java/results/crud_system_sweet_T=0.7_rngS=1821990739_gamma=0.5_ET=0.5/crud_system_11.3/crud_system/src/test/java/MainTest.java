import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect stdout to capture printed output
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Restore original stdout
        System.setOut(originalOut);

        // Verify the expected output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());

        // Trying to create a duplicate record (case-insensitive)
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "Name1");
        assertTrue(firstCreateResult.isOk());
        Main.Record firstRecord = firstCreateResult.getValue();

        // Create second record
        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Name2");
        assertTrue(secondCreateResult.isOk());
        Main.Record secondRecord = secondCreateResult.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedfirstRecord = updateResult.getValue();

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // Read by ID after update
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("UpdatedName1", readByIdResult.getValue().getName());

        // Read by code after deletion
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE2");
        assertFalse(readByCodeResult.isOk());
        assertEquals("not_found", readByCodeResult.getError());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(firstRecord.getId(), listResult.getItems().get(0).getId());

        // Verify audit log
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify CREATE event for first record
        Main.AuditEvent createEvent0 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, createEvent0.getType());
        assertEquals(firstRecord.getId(), createEvent0.getRecordId());
        assertEquals(firstRecord.getCode(), createEvent0.getCode());
        assertEquals(firstRecord.getName(), createEvent0.getName());

        // Verify CREATE event for second record
        Main.AuditEvent createEvent1 = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(secondRecord.getId(), createEvent1.getRecordId());
        assertEquals(secondRecord.getCode(), createEvent1.getCode());
        assertEquals(secondRecord.getName(), createEvent1.getName());

        // Verify UPDATE event for first record
        Main.AuditEvent updateEvent = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(firstRecord.getId(), updateEvent.getRecordId());
        assertEquals(firstRecord.getCode(), updateEvent.getCode());
        assertEquals(updatedfirstRecord.getName(), updateEvent.getName());

        // Verify DELETE event for second record is not present
        assertFalse(
                auditEvents.stream().anyMatch(a -> a.getType() == Main.EventType.DELETE
                                                  && a.getRecordId() == secondRecord.getId())
        );
    }
}