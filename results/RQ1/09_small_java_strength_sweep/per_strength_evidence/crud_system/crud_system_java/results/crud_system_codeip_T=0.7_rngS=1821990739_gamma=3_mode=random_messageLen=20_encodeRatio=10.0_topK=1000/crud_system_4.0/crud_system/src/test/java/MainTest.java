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
            // Reset System.out to its normal value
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

        // Try to create second record with code "abc" (case insensitive duplicate)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record with code "CODE1" and name "NAME1"
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "NAME1");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        // Create second record with code "CODE2" and name "NAME2"
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "NAME2");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "UPDATED_NAME1");
        assertTrue(updateResult.isOk());
        assertNotNull(updateResult.getValue());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read the first record by id to check the update effect
        Main.Result<Main.Record> readByIdResult = store.readById(createResult1.getValue().getId());
        assertTrue(readByIdResult.isOk());
        assertNotNull(readByIdResult.getValue());
        assertEquals("UPDATED_NAME1", readByIdResult.getValue().getName());

        // Read the second record by id to check the delete effect
        Main.Result<Main.Record> deletedReadByIdResult = store.readById(createResult2.getValue().getId());
        assertFalse(deletedReadByIdResult.isOk());
        assertEquals("not_found", deletedReadByIdResult.getError());

        // Read the second record by code to check the delete effect
        Main.Result<Main.Record> deletedReadByCodeResult = store.readByCode("CODE2");
        assertFalse(deletedReadByCodeResult.isOk());
        assertEquals("not_found", deletedReadByCodeResult.getError());

        // List all records with no query and reasonable pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("UPDATED_NAME1", listResult.getItems().get(0).getName());

        // Check audit for three events: CREATE, UPDATE, DELETE
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());
        assertEquals(Main.EventType.CREATE, audits.get(0).getType());
        assertEquals(createResult1.getValue().getRecordId(), audits.get(0).getRecordId());
        assertEquals("NAME1", audits.get(0).getName());

        assertEquals(Main.EventType.UPDATE, audits.get(1).getType());
        assertEquals(createResult1.getValue().getRecordId(), audits.get(1).getRecordId());
        assertEquals("UPDATED_NAME1", audits.get(1).getName());

        assertEquals(Main.EventType.DELETE, audits.get(2).getType());
        assertEquals(createResult2.getValue().getRecordId(), audits.get(2).getRecordId());
        assertEquals("NAME2", audits.get(2).getName());
    }
}