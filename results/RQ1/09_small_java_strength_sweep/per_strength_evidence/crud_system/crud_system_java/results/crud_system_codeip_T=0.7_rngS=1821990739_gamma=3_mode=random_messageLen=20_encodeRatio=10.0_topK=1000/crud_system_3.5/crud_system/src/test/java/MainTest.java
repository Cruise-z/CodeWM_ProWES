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
            
        } catch (Exception ex) {
            fail("Exception occurred: " + ex.getMessage());
        } finally {
            // Reset System.out to its original value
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

        // Try to create second record with code "abc" (case-insensitive duplicate)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("Code1", "Name1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();
        
        Main.Result<Main.Record> createResult2 = store.create("Code2", "Name2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "NewName1");
        assertTrue(updateResult.isOk());
        assertEquals("NewName1", record1.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Read the first record by id and verify its new name
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("NewName1", readByIdResult.getValue().getName());

        // Read the second record by id and verify it's deleted
        Main.Result<Main.Record> readByIdDeletedResult = store.readById(record2.getId());
        assertFalse(readByIdDeletedResult.isOk());
        assertEquals("not_found", readByIdDeletedResult.getError());

        // Read the second record by code and verify it's deleted
        Main.Result<Main.Record> readByCodeDeletedResult = store.readByCode("Code2");
        assertFalse(readByCodeDeletedResult.isOk());
        assertEquals("not_found", readByCodeDeletedResult.getError());

        // List all records with no filter and verify content and order
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(record1, listResult.getItems().get(0));
        assertEquals("NewName1", record1.getName());

        // Verify audit history matches operations performed
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());
        assertEquals(Main.EventType.CREATE, audits.get(0).getType());
        assertEquals("Code1", audits.get(0).getCode());
        assertEquals("Name1", audits.get(0).getName());

        assertEquals(Main.EventType.CREATE, audits.get(1).getType());
        assertEquals("Code2", audits.get(1).getCode());
        assertEquals("Name2", audits.get(1).getName());

        assertEquals(Main.EventType.UPDATE, audits.get(2).getType());
        assertEquals("Code1", audits.get(2).getCode());
        assertEquals("NewName1", audits.get(2).getName());
    }
}