import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Store store;

    @BeforeEach
    public void setUp() {
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(outContent));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", outContent.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        // Create the first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());
        assertEquals("ABC", result1.getValue().getCode());

        // Try to create a second record with code "abc" which should be rejected as a duplicate
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Test1");
        assertTrue(createResult1.isOk());
        Main.Result<Main.Record> createResult2 = store.create("uvw", "Test2");
        assertTrue(createResult2.isOk());

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(1L, "Updated Test1");
        assertTrue(updateResult.isOk());
        assertEquals("Updated Test1", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(2L);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(1L);
        assertTrue(readByIdResult.isOk());
        assertEquals("XYZ", readByIdResult.getValue().getCode());
        assertEquals("Updated Test1", readByIdResult.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ");
        assertTrue(readByCodeResult.isOk());
        assertEquals("XYZ", readByCodeResult.getValue().getCode());
        assertEquals("Updated Test1", readByCodeResult.getValue().getName());

        // List all records with no filter
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal()); // One record left after deletion
        assertEquals(1, listResult.getItems().size());
        assertEquals("XYZ", listResult.getItems().get(0).getCode());
        assertEquals("Updated Test1", listResult.getItems().get(0).getName());

        // Audit log should have 3 entries: CREATE, UPDATE, DELETE
        List<Main.AuditEvent> auditLog = store.audit();
        assertEquals(3, auditLog.size());

        // First event: CREATE for "XYZ"
        assertEquals(1L, auditLog.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditLog.get(0).getType());
        assertEquals(1L, auditLog.get(0).getRecordId());
        assertEquals("XYZ", auditLog.get(0).getCode());
        assertEquals("Test1", auditLog.get(0).getName());

        // Second event: UPDATE for "XYZ"
        assertEquals(2L, auditLog.get(1).getSeq());
        assertEquals(Main.EventType.UPDATE, auditLog.get(1).getType());
        assertEquals(1L, auditLog.get(1).getRecordId());
        assertEquals("XYZ", auditLog.get(1).getCode());
        assertEquals("Updated Test1", auditLog.get(1).getName());

        // Third event: DELETE for "uvw"
        assertEquals(3L, auditLog.get(2).getSeq());
        assertEquals(Main.EventType.DELETE, auditLog.get(2).getType());
        assertEquals(2L, auditLog.get(2).getRecordId());
        assertEquals("uvw", auditLog.get(2).getCode());
        assertEquals("Test2", auditLog.get(2).getName());
    }

    private void assertNotNull(Object obj) {
        if (obj == null) {
            throw new AssertionError("Object should not be null");
        }
    }

    private void assertNull(Object obj) {
        if (obj != null) {
            throw new AssertionError("Object should be null");
        }
    }
}