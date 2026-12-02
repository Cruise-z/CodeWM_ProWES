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

        // Try to create a second record with code "abc" (should be rejected)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());

        // Validate the records state
        assertTrue(store.readById(1).isOk()); // First record should exist
        assertFalse(store.readById(2).isOk()); // Second record should not exist
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        store.create("XYZ", "Initial");
        store.create("LMN", "Another");

        // Update the name of the first record
        store.updateName(1, "Updated");

        // Delete the second record
        store.delete(2);

        // Validate reads
        assertTrue(store.readById(1).isOk()); // First record should exist with updated name
        assertFalse(store.readById(2).isOk()); // Second record should be deleted

        assertTrue(store.readByCode("XYZ").isOk()); // First record accessible by updated code
        assertFalse(store.readByCode("LMN").isOk()); // Second record not accessible by old code

        // Validate list
        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal()); // Only one record left
        List<Main.Record> items = page.getItems();
        assertEquals(1, items.size()); // One item in this page
        assertTrue(items.get(0).getId() == 1); // It is the updated record
        assertTrue(items.get(0).getName().equals("Updated")); // Name is updated

        // Validate audit
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size()); // Three audit events in total
        assertTrue(audits.get(0).getType() == Main.EventType.CREATE && audits.get(0).getSeq() == 1); // First create event
        assertTrue(audits.get(1).getType() == Main.EventType.UPDATE && audits.get(1).getSeq() == 2); // Update event
        assertTrue(audits.get(2).getType() == Main.EventType.DELETE && audits.get(2).getSeq() == 3); // Delete event
    }
}