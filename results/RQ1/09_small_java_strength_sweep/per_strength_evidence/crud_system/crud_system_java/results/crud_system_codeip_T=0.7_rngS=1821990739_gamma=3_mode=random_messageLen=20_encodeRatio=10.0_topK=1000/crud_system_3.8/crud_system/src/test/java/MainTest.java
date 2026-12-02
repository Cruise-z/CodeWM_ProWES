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

        // Attempt to create second record with code "abc" (case-insensitive duplicate)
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

        // Verify audit details for CREATE event of first record
        Main.AuditEvent createEvent1 = audits.get(0);
        assertEquals(createResult1.getValue().getId(), createEvent1.getRecordId());
        assertEquals("Code1", createEvent1.getCode());
        assertEquals("Name1", createEvent1.getName());

        // Verify audit details for UPDATE event of first record
        Main.AuditEvent updateEvent1 = audits.get(1);
        assertEquals(createResult1.getValue().getId(), updateEvent1.getRecordId());
        assertEquals("Code1", updateEvent1.getCode());
        assertEquals("NewName1", updateEvent1.getName());

        // Verify audit details for DELETE event of second record
        Main.AuditEvent deleteEvent2 = audits.get(2);
        assertEquals(createResult2.getValue().getId(), deleteEvent2.getRecordId());
        assertEquals("Code2", deleteEvent2.getCode());
        assertEquals("Name2", deleteEvent2.getName());
    }
}