import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect System.out to capture output
        StringBuilder output = new StringBuilder();
        PrintStream originalOut = System.out;
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            PrintStream capture = new PrintStream(bos);
            System.setOut(capture);
            
            // Call main method
            Main.main(new String[0]);
            
            // Get printed string
            output.append(bos.toString());
        } catch (Exception e) {
            fail("Exception occurred: " + e.getMessage());
        } finally {
            // Restore System.out
            System.setOut(originalOut);
        }
        
        // Verify output is as expected
        assertEquals("p10_crud_system_java OK\n", output.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        // Attempt to create second record with code "abc" (case-insensitive duplicate)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult2.isOk());

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "NewName1");
        assertTrue(updateResult.isOk());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());

        // Read the first record by ID and verify its new name
        Main.Result<Main.Record> readByIdResult = store.readById(createResult1.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("NewName1", readByIdResult.getValue().getName());

        // Read the second record by code (it should not be found)
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE2");
        assertFalse(readByCodeResult.isOk());
        assertEquals("not_found", readByCodeResult.getError());

        // List all records with pagination and verify order
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("NewName1", listResult.getItems().get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("NAME1", auditEvents.get(0).getName());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals("CODE2", auditEvents.get(1).getCode());
        assertEquals("NAME2", auditEvents.get(1).getName());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
        assertEquals("CODE2", auditEvents.get(2).getCode());
        assertEquals("NAME2", auditEvents.get(2).getName());
    }
}