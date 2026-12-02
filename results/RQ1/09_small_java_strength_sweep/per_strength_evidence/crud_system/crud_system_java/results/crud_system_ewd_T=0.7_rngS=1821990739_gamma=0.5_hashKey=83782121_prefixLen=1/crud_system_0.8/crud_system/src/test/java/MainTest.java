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

        // Assert that the output is correct
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // First creation should succeed
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Second creation with same code (different case) should fail due to duplicate
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "First");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("PQR", "Second");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedFirst");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Read by ID should return updated record for first record
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(updatedRecord1, readByIdResult.getValue());

        // Read by code should return updated record for first record
        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ");
        assertTrue(readByCodeResult.isOk());
        assertEquals(updatedRecord1, readByCodeResult.getValue());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedRecord1, listResult.getItems().get(0));

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals("XYZ", auditEvents.get(0).getCode());
        assertEquals("First", auditEvents.get(0).getName());

        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(record2.getId(), auditEvents.get(1).getRecordId());
        assertEquals("PQR", auditEvents.get(1).getCode());
        assertEquals("Second", auditEvents.get(1).getName());

        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
        assertEquals(record2.getId(), auditEvents.get(2).getRecordId());
        assertEquals("PQR", auditEvents.get(2).getCode());
        assertEquals("Second", auditEvents.get(2).getName());
    }
}