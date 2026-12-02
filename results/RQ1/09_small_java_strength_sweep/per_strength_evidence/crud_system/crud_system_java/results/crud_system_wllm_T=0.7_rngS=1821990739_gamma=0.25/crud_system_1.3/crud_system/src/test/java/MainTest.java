import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Restore System.out to its original state
        System.setOut(originalOut);

        // Verify the output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create the first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create a second record with code "abc" (should be rejected as a duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        Main.Result<Main.Record> createResult2 = store.create("code2", "Name2");

        // Verify successful creation
        assertTrue(createResult1.isOk());
        assertTrue(createResult2.isOk());

        // Read by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(createResult1.getValue().getId());
        Main.Result<Main.Record> readByIdResult2 = store.readById(createResult2.getValue().getId());
        assertTrue(readByIdResult1.isOk());
        assertTrue(readByIdResult2.isOk());
        assertEquals("Name1", readByIdResult1.getValue().getName());
        assertEquals("Name2", readByIdResult2.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("CODE1");
        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("code2");
        assertTrue(readByCodeResult1.isOk());
        assertTrue(readByCodeResult2.isOk());
        assertEquals("Name1", readByCodeResult1.getValue().getName());
        assertEquals("Name2", readByCodeResult2.getValue().getName());

        // Update name of the first record
        Main.Result<Main.Record> updateResult1 = store.updateName(createResult1.getValue().getId(), "UpdatedName1");
        assertTrue(updateResult1.isOk());
        assertEquals("UpdatedName1", updateResult1.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult2 = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult2.isOk());
        assertEquals(Boolean.TRUE, deleteResult2.getValue());

        // Verify deletion
        Main.Result<Main.Record> deletedReadResult = store.readById(createResult2.getValue().getId());
        assertFalse(deletedReadResult.isOk());
        assertEquals("not_found", deletedReadResult.getError());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("UpdatedName1", listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify CREATE events
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("Name1", auditEvents.get(0).getName());

        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals("CODE2", auditEvents.get(1).getCode());
        assertEquals("Name2", auditEvents.get(1).getName());

        // Verify UPDATE event
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals("CODE1", auditEvents.get(2).getCode());
        assertEquals("UpdatedName1", auditEvents.get(2).getName());
    }
}