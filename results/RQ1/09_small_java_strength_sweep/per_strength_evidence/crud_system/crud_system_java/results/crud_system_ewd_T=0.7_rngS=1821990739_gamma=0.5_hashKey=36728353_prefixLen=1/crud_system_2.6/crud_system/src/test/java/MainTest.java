import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        final String expectedOutput = "p10_crud_system_java OK\n";
        final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        final PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(outContent));
            Main.main(new String[0]);
            assertEquals(expectedOutput, outContent.toString(), "Main.main should print the correct output");
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk(), "Creating the first record with code ABC should succeed");

        Main.Result<Main.Record> createSecondResult = store.create("abc", "Second");
        assertFalse(createSecondResult.isOk(), "Creating the second record with code abc should fail due to duplicate");
        assertEquals("duplicate", createSecondResult.getError(), "Error message for duplicate should be \"duplicate\"");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createFirstResult = store.create("XYZ", "First");
        assertTrue(createFirstResult.isOk(), "Creating the first record with code XYZ should succeed");

        Main.Result<Main.Record> createSecondResult = store.create("uvw", "Second");
        assertTrue(createSecondResult.isOk(), "Creating the second record with code uvw should succeed");

        long idFirst = createFirstResult.getValue().getId();
        long idSecond = createSecondResult.getValue().getId();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(idFirst, "UpdatedFirst");
        assertTrue(updateResult.isOk(), "Updating the name of the first record should succeed");

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(idSecond);
        assertTrue(deleteResult.isOk(), "Deleting the second record should succeed");

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size(), "There should be three audit events");

        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType(), "First audit event should be CREATE");
        assertEquals(1L, auditEvents.get(0).getSeq(), "First audit event should have seq 1");
        assertEquals("XYZ", auditEvents.get(0).getCode(), "First audit event should have code XYZ");

        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType(), "Second audit event should be UPDATE");
        assertEquals(2L, auditEvents.get(1).getSeq(), "Second audit event should have seq 2");
        assertEquals("XYZ", auditEvents.get(1).getCode(), "Second audit event should have code XYZ");

        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType(), "Third audit event should be DELETE");
        assertEquals(3L, auditEvents.get(2).getSeq(), "Third audit event should have seq 3");
        assertEquals("uvw", auditEvents.get(2).getCode(), "Third audit event should have code uvw");

        // Verify list operation
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(2, listResult.getTotal(), "List should have two items total");

        List<Main.Record> items = listResult.getItems();
        assertEquals(2, items.size(), "List should have two items in the current page");

        assertEquals("XYZ", items.get(0).getCode(), "First item should have code XYZ after sorting");
        assertEquals("UpdatedFirst", items.get(0).getName(), "First item should have name UpdatedFirst after sorting");

        assertEquals("uvw", items.get(1).getCode(), "Second item should have code uvw after sorting");
        assertFalse(store.readById(idSecond).isOk(), "Read by deleted id should fail");
    }
}