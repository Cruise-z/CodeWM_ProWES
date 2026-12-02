import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call Main.main
        Main.main(new String[]{});

        // Reset System.out
        System.setOut(originalOut);

        // Assert the output is as expected
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create a second record with code "abc" (should be rejected)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Example1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("LMN", "Example2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedExample1");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedExample1", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read by ID (should be not found for deleted record)
        Main.Result<Main.Record> readByIdResult = store.readById(record2.getId());
        assertFalse(readByIdResult.isOk());
        assertEquals("not_found", readByIdResult.getError());

        // Read by code (should be not found for deleted record)
        Main.Result<Main.Record> readByCodeResult = store.readByCode("LMN");
        assertFalse(readByCodeResult.isOk());
        assertEquals("not_found", readByCodeResult.getError());

        // List all records with no filter
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("XYZ", items.get(0).getCode());
        assertEquals("UpdatedExample1", items.get(0).getName());

        // Check audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals("XYZ", auditEvents.get(0).getCode());
        assertEquals("Example1", auditEvents.get(0).getName());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals("LMN", auditEvents.get(1).getCode());
        assertEquals("Example2", auditEvents.get(1).getName());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals("XYZ", auditEvents.get(2).getCode());
        assertEquals("UpdatedExample1", auditEvents.get(2).getName());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals("LMN", auditEvents.get(3).getCode());
        assertEquals("Example2", auditEvents.get(3).getName());
    }
}