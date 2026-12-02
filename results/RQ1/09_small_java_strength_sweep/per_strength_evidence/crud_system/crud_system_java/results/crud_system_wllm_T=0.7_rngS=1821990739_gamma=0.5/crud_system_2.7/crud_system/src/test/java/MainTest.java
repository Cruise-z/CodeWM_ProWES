import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Capture standard output
        StringBuilder output = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) {
                output.append((char) b);
            }
        }));

        Main.main(new String[0]);

        // Restore standard output
        System.setOut(System.out);

        assertEquals("p10_crud_system_java OK\n", output.toString(), "Main.main should print exact message and newline");
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk(), "First creation should succeed");

        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk(), "Second creation should fail due to case-insensitive duplicate");
        assertEquals("duplicate", secondCreateResult.getError(), "Error should be duplicate");
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create Records
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Record");
        assertTrue(firstCreateResult.isOk(), "First creation should succeed");

        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");
        assertTrue(secondCreateResult.isOk(), "Second creation should succeed");

        // Read by ID and Code
        Main.Result<Main.Record> readByIdResult = store.readById(firstCreateResult.getValue().getId());
        assertTrue(readByIdResult.isOk(), "Read by ID should succeed");

        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk(), "Read by Code should succeed");

        // Update Name
        Main.Result<Main.Record> updateResult = store.updateName(firstCreateResult.getValue().getId(), "Updated Name");
        assertTrue(updateResult.isOk(), "Update should succeed");

        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(secondCreateResult.getValue().getId());
        assertTrue(deleteResult.isOk(), "Delete should succeed");

        // List Records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(2, listResult.getTotal(), "Total records should be 2 after update and delete");

        // Audit Events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size(), "There should be 4 audit events: CREATE, CREATE, UPDATE, DELETE");
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType(), "First audit event type should be CREATE");
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType(), "Second audit event type should be CREATE");
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType(), "Third audit event type should be UPDATE");
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType(), "Fourth audit event type should be DELETE");
    }
}