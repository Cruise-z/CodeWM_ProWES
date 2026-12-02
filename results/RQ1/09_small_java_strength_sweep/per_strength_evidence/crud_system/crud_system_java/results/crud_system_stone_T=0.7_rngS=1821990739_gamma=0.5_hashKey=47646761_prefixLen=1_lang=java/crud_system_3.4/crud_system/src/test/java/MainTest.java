import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream oldOut = System.out;
        try {
            System.setOut(new PrintStream(baos));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", baos.toString(), "Captured stdout should match the expected output");
        } finally {
            System.setOut(oldOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk(), "Creating \"ABC\" should be successful");

        // Try to create duplicate record with different case
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk(), "Creating \"abc\" should fail as it's a case-insensitive duplicate");
        assertEquals("duplicate", createResult2.getError(), "The error should be \"duplicate\"");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("XYZ", "Second");
        Main.Record record2 = createResult2.getValue();

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk(), "Reading by ID should be successful");
        assertEquals("ABC", readByIdResult.getValue().getCode(), "Read record code should be \"ABC\"");
        
        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ");
        assertTrue(readByCodeResult.isOk(), "Reading by Code should be successful");
        assertEquals("XYZ", readByCodeResult.getValue().getCode(), "Read record code should be \"XYZ\"");

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First");
        assertTrue(updateResult.isOk(), "Updating name should be successful");

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk(), "Deleting record should be successful");

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size(), "There should be 4 audit events");

        assertEquals(1, auditEvents.get(0).getSeq(), "First audit event sequence should be 1");
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType(), "First audit event type should be CREATE");
        assertEquals("ABC", auditEvents.get(0).getCode(), "First audit event code should be \"ABC\"");
        
        assertEquals(2, auditEvents.get(1).getSeq(), "Second audit event sequence should be 2");
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType(), "Second audit event type should be CREATE");
        assertEquals("XYZ", auditEvents.get(1).getCode(), "Second audit event code should be \"XYZ\"");
        
        assertEquals(3, auditEvents.get(2).getSeq(), "Third audit event sequence should be 3");
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType(), "Third audit event type should be UPDATE");
        assertEquals("ABC", auditEvents.get(2).getCode(), "Third audit event code should be \"ABC\"");
        
        assertEquals(4, auditEvents.get(3).getSeq(), "Fourth audit event sequence should be 4");
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType(), "Fourth audit event type should be DELETE");
        assertEquals("XYZ", auditEvents.get(3).getCode(), "Fourth audit event code should be \"XYZ\"");

        // Verify list
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal(), "List total should be 1");
        assertEquals(1, listResult.getItems().size(), "List items size should be 1");
        assertEquals("Updated First", listResult.getItems().get(0).getName(), "List item name should be \"Updated First\"");
    }
}