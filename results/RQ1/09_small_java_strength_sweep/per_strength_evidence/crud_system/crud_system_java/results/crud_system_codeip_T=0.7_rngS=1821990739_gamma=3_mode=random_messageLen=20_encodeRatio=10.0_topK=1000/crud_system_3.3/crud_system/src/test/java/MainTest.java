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
            
            // Reset System.out
            output.append(bos.toString());
        } catch (Exception e) {
            fail("Exception occurred: " + e.getMessage());
        } finally {
            System.setOut(originalOut);
        }
        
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
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult1.isOk());
        assertTrue(createResult2.isOk());

        // Read by id and code
        Main.Result<Main.Record> readByIdResult = store.readById(createResult1.getValue().getId());
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByIdResult.isOk());
        assertTrue(readByCodeResult.isOk());
        assertEquals(createResult1.getValue(), readByIdResult.getValue());
        assertEquals(createResult1.getValue(), readByCodeResult.getValue());

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "NewName1");
        assertTrue(updateResult.isOk());
        assertEquals("NewName1", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List all records with no query and pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals("NewName1", listResult.getItems().get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());
        assertEquals(Main.EventType.CREATE, audits.get(0).getType());
        assertEquals(Main.EventType.CREATE, audits.get(1).getType());
        assertEquals(Main.EventType.UPDATE, audits.get(1).getType());
        assertEquals(Main.EventType.DELETE, audits.get(2).getType());
        assertEquals("CODE1", audits.get(0).getCode());
        assertEquals("NAME1", audits.get(0).getName());
        assertEquals("NewName1", audits.get(1).getName());
        assertEquals("CODE2", audits.get(2).getCode());
        assertEquals("NAME2", audits.get(2).getName());
    }
}