
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect stdout to capture output
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        // Call the main method
        Main.main(new String[]{});

        // Reset stdout
        System.setOut(originalOut);

        // Verify output
        assertEquals("p10_crud_system_java OK\n", outputStream.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());

        // Try to create a duplicate record with different case
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> firstResult = store.create("CODE1", "First");
        assertTrue(firstResult.isOk());
        Main.Record firstRecord = firstResult.getValue();

        Main.Result<Main.Record> secondResult = store.create("CODE2", "Second");
        assertTrue(secondResult.isOk());
        Main.Record secondRecord = secondResult.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "UpdatedFirst");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // Read records by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readByIdRecord = readByIdResult.getValue();
        assertEquals("UpdatedFirst", readByIdRecord.getName());

        // Read records by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        Main.Record readByCodeRecord = readByCodeResult.getValue();
        assertEquals("UpdatedFirst", readByCodeRecord.getName());

        // List records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", listResult.getItems().get(0).getName());

        // Check audit events
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // First event
        Main.AuditEvent firstAuditEvent = auditEvents.get(0);
        assertEquals(1L, firstAuditEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstAuditEvent.getType());
        assertEquals(firstRecord.getId(), firstAuditEvent.getRecordId());
        assertEquals("CODE1", firstAuditEvent.getCode());
        assertEquals("First", firstAuditEvent.getName());

        // Second event
        Main.AuditEvent secondAuditEvent = auditEvents.get(1);
        assertEquals(2L, secondAuditEvent.getSeq());
        assertEquals(Main.EventType.CREATE, secondAuditEvent.getType());
        assertEquals(secondRecord.getId(), secondAuditEvent.getRecordId());
        assertEquals("CODE2", secondAuditEvent.getCode());
        assertEquals("Second", secondAuditEvent.getName());

        // Third event
        Main.AuditEvent thirdAuditEvent = auditEvents.get(2);
        assertEquals(3L, thirdAuditEvent.getSeq());
        assertEquals(Main.EventType.DELETE, thirdAuditEvent.getType());
        assertEquals(secondRecord.getId(), thirdAuditEvent.getRecordId());
        assertEquals("CODE2", thirdAuditEvent.getCode());
        assertEquals("Second", thirdAuditEvent.getName());
    }
}