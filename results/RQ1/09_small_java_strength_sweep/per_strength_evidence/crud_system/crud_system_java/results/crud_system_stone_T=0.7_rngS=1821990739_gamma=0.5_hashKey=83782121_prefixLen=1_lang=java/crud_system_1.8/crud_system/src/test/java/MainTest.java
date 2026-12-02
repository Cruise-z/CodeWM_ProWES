import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final StringBuilder outContent = new StringBuilder();
        final java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) {
                outContent.append((char) b);
            }
        }));

        // Call the main method
        Main.main(new String[]{});

        // Reset the standard output stream
        System.setOut(originalOut);

        // Assert that the correct message is printed
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Try to create a duplicate record with different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> result1 = store.create("CODE1", "Name1");
        assertTrue(result1.isOk());
        Main.Record record1 = result1.getValue();

        Main.Result<Main.Record> result2 = store.create("CODE2", "Name2");
        assertTrue(result2.isOk());
        Main.Record record2 = result2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read the first record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(updatedRecord1, readByIdResult.getValue());

        // Read the second record by ID (should not found)
        Main.Result<Main.Record> readByIdNotFoundResult = store.readById(record2.getId());
        assertFalse(readByIdNotFoundResult.isOk());
        assertEquals("not_found", readByIdNotFoundResult.getError());

        // Read the first record by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(updatedRecord1, readByCodeResult.getValue());

        // Read the second record by Code (should not found)
        Main.Result<Main.Record> readByCodeNotFoundResult = store.readByCode("CODE2");
        assertFalse(readByCodeNotFoundResult.isOk());
        assertEquals("not_found", readByCodeNotFoundResult.getError());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 100);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(updatedRecord1, listResult.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent auditCreate1 = auditEvents.get(0);
        assertEquals(1L, auditCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(record1.getId(), auditCreate1.getRecordId());
        assertEquals("CODE1", auditCreate1.getCode());
        assertEquals("Name1", auditCreate1.getName());

        Main.AuditEvent auditUpdate1 = auditEvents.get(1);
        assertEquals(2L, auditUpdate1.getSeq());
        assertEquals(Main.EventType.UPDATE, auditUpdate1.getType());
        assertEquals(record1.getId(), auditUpdate1.getRecordId());
        assertEquals("CODE1", auditUpdate1.getCode());
        assertEquals("Name1", auditUpdate1.getName());

        Main.AuditEvent auditDelete2 = auditEvents.get(2);
        assertEquals(3L, auditDelete2.getSeq());
        assertEquals(Main.EventType.DELETE, auditDelete2.getType());
        assertEquals(record2.getId(), auditDelete2.getRecordId());
        assertEquals("CODE2", auditDelete2.getCode());
        assertEquals("Name2", auditDelete2.getName());
    }
}