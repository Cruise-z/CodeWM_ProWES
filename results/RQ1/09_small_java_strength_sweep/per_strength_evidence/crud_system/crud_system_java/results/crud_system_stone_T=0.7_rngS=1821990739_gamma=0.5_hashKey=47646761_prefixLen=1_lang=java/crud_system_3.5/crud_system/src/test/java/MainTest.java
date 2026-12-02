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
        assertTrue(readByIdResult.isOk(), "Read by ID should be successful");
        assertEquals("ABC", readByIdResult.getValue().getCode(), "Read by ID should return correct code");

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("xyz");
        assertTrue(readByCodeResult.isOk(), "Read by Code should be successful");
        assertEquals("XYZ", readByCodeResult.getValue().getCode(), "Read by Code should return correct code");

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated Name");
        assertTrue(updateResult.isOk(), "Update name should be successful");
        assertEquals("Updated Name", updateResult.getValue().getName(), "Name should be updated correctly");

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk(), "Delete should be successful");

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal(), "List should contain 1 record");
        assertEquals("ABC", listResult.getItems().get(0).getCode(), "List should return correct code");

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size(), "There should be 4 audit events");

        assertEquals(1, auditEvents.get(0).getSeq(), "Seq of first audit event should be 1");
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType(), "Type of first audit event should be CREATE");
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId(), "Record ID of first audit event should be correct");
        assertEquals("ABC", auditEvents.get(0).getCode(), "Code of first audit event should be ABC");
        assertEquals("First", auditEvents.get(0).getName(), "Name of first audit event should be First");

        assertEquals(2, auditEvents.get(1).getSeq(), "Seq of second audit event should be 2");
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType(), "Type of second audit event should be CREATE");
        assertEquals(record2.getId(), auditEvents.get(1).getRecordId(), "Record ID of second audit event should be correct");
        assertEquals("XYZ", auditEvents.get(1).getCode(), "Code of second audit event should be XYZ");
        assertEquals("Second", auditEvents.get(1).getName(), "Name of second audit event should be Second");

        assertEquals(3, auditEvents.get(2).getSeq(), "Seq of third audit event should be 3");
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType(), "Type of third audit event should be UPDATE");
        assertEquals(record1.getId(), auditEvents.get(2).getRecordId(), "Record ID of third audit event should be correct");
        assertEquals("ABC", auditEvents.get(2).getCode(), "Code of third audit event should be ABC");
        assertEquals("Updated Name", auditEvents.get(2).getName(), "Name of third audit event should be Updated Name");

        assertEquals(4, auditEvents.get(3).getSeq(), "Seq of fourth audit event should be 4");
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType(), "Type of fourth audit event should be DELETE");
        assertEquals(record2.getId(), auditEvents.get(3).getRecordId(), "Record ID of fourth audit event should be correct");
        assertEquals("XYZ", auditEvents.get(3).getCode(), "Code of fourth audit event should be XYZ");
        assertEquals("Second", auditEvents.get(3).getName(), "Name of fourth audit event should be Second");
    }
}