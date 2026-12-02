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

        // Call Main.main
        Main.main(new String[]{});

        // Reset System.out to its original state
        System.setOut(originalOut);

        // Assert the output is exactly "p10_crud_system_java OK\n"
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Attempt to create a second record with code "abc" (should be rejected as duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(record1, readByIdResult.getValue());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(record1, readByCodeResult.getValue());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(record1.getId(), listResult.getItems().get(0).getId());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        assertEquals(1L, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("First Record", auditEvents.get(0).getName());

        assertEquals(2L, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(record2.getId(), auditEvents.get(1).getRecordId());
        assertEquals("CODE2", auditEvents.get(1).getCode());
        assertEquals("Second Record", auditEvents.get(1).getName());

        assertEquals(3L, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(record1.getId(), auditEvents.get(2).getRecordId());
        assertEquals("CODE1", auditEvents.get(2).getCode());
        assertEquals("Updated First Record", auditEvents.get(2).getName());

        assertEquals(4L, auditEvents.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(record2.getId(), auditEvents.get(3).getRecordId());
        assertEquals("CODE2", auditEvents.get(3).getCode());
        assertEquals("Second Record", auditEvents.get(3).getName());
    }
}