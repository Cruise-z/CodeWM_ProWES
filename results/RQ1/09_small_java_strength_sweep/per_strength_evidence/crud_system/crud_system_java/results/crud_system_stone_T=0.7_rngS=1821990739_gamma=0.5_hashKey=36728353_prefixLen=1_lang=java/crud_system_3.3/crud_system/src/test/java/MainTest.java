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
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertEquals("ABC", createResult1.getValue().getCode());

        // Attempt to create a second record with code "abc" (should be rejected as duplicate)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        store.create("XYZ", "Initial");
        store.create("LMN", "Another");

        // Update the name of the first record
        store.updateName(1L, "Updated");

        // Delete the second record
        store.delete(2L);

        // Read and verify the updated record
        Main.Result<Main.Record> readResult = store.readById(1L);
        assertTrue(readResult.isOk());
        assertEquals("XYZ", readResult.getValue().getCode());
        assertEquals("Updated", readResult.getValue().getName());

        // Verify that the deleted record cannot be found
        Main.Result<Main.Record> deletedRecordReadResult = store.readById(2L);
        assertFalse(deletedRecordReadResult.isOk());
        assertEquals("not_found", deletedRecordReadResult.getError());

        // Perform list operation and verify results
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("XYZ", items.get(0).getCode());
        assertEquals("Updated", items.get(0).getName());

        // Verify audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent eventCreate1 = auditEvents.get(0);
        assertEquals(1L, eventCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, eventCreate1.getType());
        assertEquals(1L, eventCreate1.getRecordId());
        assertEquals("XYZ", eventCreate1.getCode());
        assertEquals("Initial", eventCreate1.getName());

        Main.AuditEvent eventCreate2 = auditEvents.get(1);
        assertEquals(2L, eventCreate2.getSeq());
        assertEquals(Main.EventType.CREATE, eventCreate2.getType());
        assertEquals(2L, eventCreate2.getRecordId());
        assertEquals("LMN", eventCreate2.getCode());
        assertEquals("Another", eventCreate2.getName());

        Main.AuditEvent eventUpdate = auditEvents.get(2);
        assertEquals(3L, eventUpdate.getSeq());
        assertEquals(Main.EventType.UPDATE, eventUpdate.getType());
        assertEquals(1L, eventUpdate.getRecordId());
        assertEquals("XYZ", eventUpdate.getCode());
        assertEquals("Updated", eventUpdate.getName());
    }
}