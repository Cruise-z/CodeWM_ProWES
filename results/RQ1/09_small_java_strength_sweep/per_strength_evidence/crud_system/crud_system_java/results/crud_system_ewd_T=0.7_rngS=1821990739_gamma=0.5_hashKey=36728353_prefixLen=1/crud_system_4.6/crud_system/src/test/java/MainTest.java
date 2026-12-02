import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
        System.setOut(new PrintStream(outContent));

        Main.main(new String[]{});

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
        System.setOut(null);
    }

    @Test
    public void test_duplicate_rejection() {
        // First create a record with code "ABC"
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk(), "Creating the first record with code ABC should succeed");

        // Try to create another record with code "abc" which is a case-insensitive duplicate
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertTrue(!createResult2.isOk(), "Creating the second record with code abc should fail");
        assertEquals("duplicate", createResult2.getError(), "Error message should be 'duplicate' for case-insensitive duplicate");

    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        store.create("XYZ", "Initial");
        store.create("LMN", "Another");

        // Update the name of the first record with id 1
        store.updateName(1L, "Modified");

        // Delete the second record with id 2
        store.delete(2L);

        // Check if reads reflect state correctly
        Main.Result<Main.Record> readAfterDelete = store.readById(2L);
        assertTrue(readAfterDelete.getValue() == null, "Reading deleted record by ID should fail");
        assertTrue(readAfterDelete.getError().equals("not_found"));

        Main.Result<Main.Record> readByNameAfterDelete = store.readByCode("LMN");
        assertTrue(readByNameAfterDelete.getValue() == null, "Reading deleted record by code should fail");
        assertTrue(readByNameAfterDelete.getError().equals("not_found"));

        // Check audit trail has correct order
        List<Main.AuditEvent> events = store.audit();
        assertTrue(events.size() == 3, "Should log three operations in audit trail");

        assertTrue(events.get(0).getType() == Main.EventType.CREATE && events.get(0).getSeq() == 1,
            "First audit record type should be CREATE with seq=1");

        assertTrue(events.get(1).getType() == Main.EventType.UPDATE && events.get(1).getSeq() == 2,
            "Second audit record type should be UPDATE with seq=2");

        assertTrue(events.get(2).getType() == Main.EventType.DELETE && events.get(2).getSeq() == 3,
            "Third audit record type should be DELETE with seq=3");

        // Check listing functionality with no filter
        Main.Page<Main.Record> listings = store.list("", 0, 5);
        assertTrue(listings.getItems().size() == 1, "Should only list the non-deleted item");

        assertTrue(listings.getItems().get(0).getId() == 1,
            "Should only list the non-deleted item by ID");

        assertTrue(listings.getItems().get(0).getName().equals("Modified"),
            "Should only list the non-deleted item by Name as 'Modified'");
    }
}