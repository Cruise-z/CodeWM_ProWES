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

        // Attempt to create a second record with code "abc" (should be rejected)
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());

        // Ensure that the second record was not created
        Main.Result<Main.Record> readResult = store.readByCode("abc");
        assertFalse(readResult.isOk());
        assertEquals("not_found", readResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Third");
        assertTrue(createResult1.isOk());
        long id1 = createResult1.getValue().getId();

        Main.Result<Main.Record> createResult2 = store.create("uvw", "Fourth");
        assertTrue(createResult2.isOk());
        long id2 = createResult2.getValue().getId();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Third Updated");
        assertTrue(updateResult.isOk());
        assertEquals("Third Updated", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Ensure that the second record was deleted
        Main.Result<Main.Record> readByCodeResult = store.readByCode("uvw");
        assertFalse(readByCodeResult.isOk());
        assertEquals("not_found", readByCodeResult.getError());

        // Ensure that the first record was updated
        Main.Result<Main.Record> readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertEquals("XYZ", readByIdResult.getValue().getCode());
        assertEquals("Third Updated", readByIdResult.getValue().getName());

        // Perform a list operation to verify the contents
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());

        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());

        Main.Record record = items.get(0);
        assertEquals("XYZ", record.getCode().toUpperCase());
        assertEquals("Third Updated", record.getName());

        // Check audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // First event: create XYZ
        Main.AuditEvent eventCreate = auditEvents.get(0);
        assertEquals(1L, eventCreate.getSeq());
        assertEquals(Main.EventType.CREATE, eventCreate.getType());
        assertEquals("XYZ", eventCreate.getCode().toUpperCase());
        assertEquals("Third", eventCreate.getName()); // Original name before update

        // Second event: update XYZ
        Main.AuditEvent eventUpdate = auditEvents.get(1);
        assertEquals(2L, eventUpdate.getSeq());
        assertEquals(Main.EventType.UPDATE, eventUpdate.getType());
        assertEquals("XYZ", eventUpdate.getCode().toUpperCase());
        assertEquals("Third Updated", eventUpdate.getName()); // New name after update

        // Third event: delete uvw
        Main.AuditEvent eventDelete = auditEvents.get(2);
        assertEquals(3L, eventDelete.getSeq());
        assertEquals(Main.EventType.DELETE, eventDelete.getType());
        assertEquals("uvw", eventDelete.getCode().toUpperCase());
        assertEquals("Fourth", eventDelete.getName()); // Name before deletion
    }
}