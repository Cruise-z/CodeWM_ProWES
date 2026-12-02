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
            String expectedOutput = "p10_crud_system_java OK\n";
            assertEquals(expectedOutput, outContent.toString(), "Main.main should print deterministic message");
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk(), "Creating the first record with code ABC should succeed");

        Main.Result<Main.Record> createSecondResult = store.create("abc", "Second");
        assertFalse(createSecondResult.isOk(), "Creating the second record with code abc (duplicate of ABC) should fail");
        assertEquals("duplicate", createSecondResult.getError(), "Error message should be 'duplicate' for duplicate creation");
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        store.create("XYZ", "Third");
        store.create("LMN", "Fourth");

        // Update the name of the first record
        store.updateName(1, "Third Updated");

        // Delete the second record
        store.delete(2);

        // Check audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size(), "Should have 3 audit events");

        assertTrue(auditEvents.get(0).getType().toString().equals(Main.EventType.CREATE.toString()), "First audit event should be CREATE");
        assertTrue(auditEvents.get(1).getType().toString().equals(Main.EventType.UPDATE.toString()), "Second audit event should be UPDATE");
        assertTrue(auditEvents.get(2).getType().toString().equals(Main.EventType.DELETE.toString()), "Third audit event should be DELETE");

        // Check listing functionality
        Main.Page<Main.Record> listing = store.list("", 0, 10);
        assertEquals(2, listing.getItems().size(), "Should have 2 records listed before deletion, now only 1 after deletion");
        assertTrue(listing.getItems().stream().anyMatch(r -> "Third Updated".equals(r.getName())), "One record name should be 'Third Updated'");
        assertTrue(listing.getItems().stream().noneMatch(r -> "Fourth".equals(r.getName())), "'Fourth' should have been deleted and not appear in listing");
        assertTrue(listing.getItems().stream().anyMatch(r -> "LMN".equals(r.getCode())), "'Fourth' should have been removed from index");

        listing = store.list("TH", 0, 1); // Case-insensitive search
        assertTrue(listing.getItems().size() == 0, "Searching for 'TH', which is not present, should return empty list.");
    }
}