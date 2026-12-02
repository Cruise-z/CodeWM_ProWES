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

        // Read and verify the updated record by ID
        Main.Result<Main.Record> readResult1 = store.readById(1L);
        assertTrue(readResult1.isOk());
        assertEquals("XYZ", readResult1.getValue().getCode());
        assertEquals("Updated", readResult1.getValue().getName());

        // Try to read a deleted record by ID
        Main.Result<Main.Record> readResult2 = store.readById(2L);
        assertFalse(readResult2.isOk());
        assertEquals("not_found", readResult2.getError());

        // Try to read a deleted record by code
        Main.Result<Main.Record> readResult3 = store.readByCode("LMN");
        assertFalse(readResult3.isOk());
        assertEquals("not_found", readResult3.getError());

        // List all records with no filter, offset and large limit
        Main.Page<Main.Record> listResult = store.list("", 0, 100);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());

        // Verify the audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        // First event: CREATE of XYZ
        assertEquals(1L, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(1L, auditEvents.get(0).getRecordId());
        assertEquals("XYZ", auditEvents.get(0).getCode());
        assertEquals("Initial", auditEvents.get(0).getName());

        // Second event: CREATE of LMN
        assertEquals(2L, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(2L, auditEvents.get(1).getRecordId());
        assertEquals("LMN", auditEvents.get(1).getCode());
        assertEquals("Another", auditEvents.get(1).getName());

        // Third event: UPDATE of XYZ
        assertEquals(3L, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(1L, auditEvents.get(2).getRecordId());
        assertEquals("XYZ", auditEvents.get(2).getCode());
        assertEquals("Another", auditEvents.get(2).getName()); // Name before update

        // Fourth event: DELETE of LMN
        assertEquals(4L, auditEvents.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(2L, auditEvents.get(3).getRecordId());
        assertEquals("LMN", auditEvents.get(3).getCode());
        assertEquals("Another", auditEvents.get(3).getName());

        // Check if the list result matches the single remaining item
        Main.Record record = listResult.getItems().get(0);
        assertEquals(1L, record.getId());
        assertEquals("XYZ", record.getCode());
        assertEquals("Updated", record.getName());
    }
}