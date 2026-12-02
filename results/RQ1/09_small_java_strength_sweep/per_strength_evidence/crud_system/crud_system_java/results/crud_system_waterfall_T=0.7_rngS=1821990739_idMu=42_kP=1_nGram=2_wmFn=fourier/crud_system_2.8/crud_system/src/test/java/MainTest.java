import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Call the main method
        Main.main(new String[]{});

        // Reset the standard output
        System.setOut(originalOut);

        // Assert the output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());
        assertEquals("ABC", result1.getValue().getCode());
        assertEquals("First", result1.getValue().getName());

        // Attempt to create second record with code "abc" (case-insensitive duplicate)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());
        assertEquals("XYZ", createResult1.getValue().getCode());
        assertEquals("First", createResult1.getValue().getName());

        Main.Result<Main.Record> createResult2 = store.create("uvw", "Second");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());
        assertEquals("uvw", createResult2.getValue().getCode());
        assertEquals("Second", createResult2.getValue().getName());

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "UpdatedFirst");
        assertTrue(updateResult.isOk());
        assertNotNull(updateResult.getValue());
        assertEquals("XYZ", updateResult.getValue().getCode());
        assertEquals("UpdatedFirst", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read records by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(createResult1.getValue().getId());
        assertTrue(readByIdResult1.isOk());
        assertNotNull(readByIdResult1.getValue());
        assertEquals("XYZ", readByIdResult1.getValue().getCode());
        assertEquals("UpdatedFirst", readByIdResult1.getValue().getName());

        Main.Result<Main.Record> readByIdResult2 = store.readById(createResult2.getValue().getId());
        assertFalse(readByIdResult2.isOk());
        assertNull(readByIdResult2.getValue());
        assertEquals("not_found", readByIdResult2.getError());

        // Read records by Code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("XYZ");
        assertTrue(readByCodeResult1.isOk());
        assertNotNull(readByCodeResult1.getValue());
        assertEquals("XYZ", readByCodeResult1.getValue().getCode());
        assertEquals("UpdatedFirst", readByCodeResult1.getValue().getName());

        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("uvw");
        assertFalse(readByCodeResult2.isOk());
        assertNull(readByCodeResult2.getValue());
        assertEquals("not_found", readByCodeResult2.getError());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("XYZ", listResult.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(createResult1.getValue().getId(), auditEvents.get(0).getRecordId());
        assertEquals("XYZ", auditEvents.get(0).getCode());
        assertEquals("First", auditEvents.get(0).getName());

        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(createResult2.getValue().getId(), auditEvents.get(1).getRecordId());
        assertEquals("uvw", auditEvents.get(1).getCode());
        assertEquals("Second", auditEvents.get(1).getName());

        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(createResult1.getValue().getId(), auditEvents.get(2).getRecordId());
        assertEquals("XYZ", auditEvents.get(2).getCode());
        assertEquals("UpdatedFirst", auditEvents.get(2).getName());
    }
}