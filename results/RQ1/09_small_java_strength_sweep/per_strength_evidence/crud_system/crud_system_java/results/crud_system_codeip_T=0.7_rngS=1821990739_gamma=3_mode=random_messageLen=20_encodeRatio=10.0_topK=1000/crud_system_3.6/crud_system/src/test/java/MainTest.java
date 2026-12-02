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
        Main.Result<Main.Record> createResult2 = store.create("Code2", "Name2");
        assertTrue(createResult2.isOk());

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "NewName1");
        assertTrue(updateResult.isOk());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());

        // Read by id to verify changes
        Main.Result<Main.Record> readByIdResult = store.readById(createResult1.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertEquals("NewName1", readByIdResult.getValue().getName());

        // Read by code to verify changes
        Main.Result<Main.Record> readByCodeResult = store.readByCode("Code1");
        assertTrue(readByCodeResult.isOk());
        assertEquals("NewName1", readByCodeResult.getValue().getName());

        // List all records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals("NewName1", listResult.getItems().get(0).getName());

        // Verify audit logs
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());
        assertEquals(Main.EventType.CREATE, audits.get(0).getType());
        assertEquals(Main.EventType.UPDATE, audits.get(1).getType());
        assertEquals(Main.EventType.DELETE, audits.get(2).getType());

        // Verify audit event sequences
        assertEquals(1L, audits.get(0).getSeq());
        assertEquals(2L, audits.get(1).getSeq());
        assertEquals(3L, audits.get(2).getSeq());
    }
}