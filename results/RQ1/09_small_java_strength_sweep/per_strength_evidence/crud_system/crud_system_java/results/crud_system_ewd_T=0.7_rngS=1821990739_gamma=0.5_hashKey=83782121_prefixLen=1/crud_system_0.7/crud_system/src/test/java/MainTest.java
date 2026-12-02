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

        // Restore the original standard output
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

        // Read by ID should reflect update
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("UpdatedFirst", readByIdResult.getValue().getName());

        // Read by code should reflect deletion
        Main.Result<Main.Record> readByCodeResult = store.readByCode("PQR");
        assertFalse(readByCodeResult.isOk());
        assertEquals("not_found", readByCodeResult.getError());

        // List should return the correct results
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals("XYZ", listResult.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", listResult.getItems().get(0).getName());

        // Audit should capture the correct events in order
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals("XYZ", auditEvents.get(0).getCode());
        assertEquals("First", auditEvents.get(0).getName());

        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals("PQR", auditEvents.get(1).getCode());
        assertEquals("Second", auditEvents.get(1).getName());

        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals("XYZ", auditEvents.get(2).getCode());
        assertEquals("UpdatedFirst", auditEvents.get(2).getName());

        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
        assertEquals("PQR", auditEvents.get(2).getCode());
        assertEquals("Second", auditEvents.get(2).getName());
    }
}