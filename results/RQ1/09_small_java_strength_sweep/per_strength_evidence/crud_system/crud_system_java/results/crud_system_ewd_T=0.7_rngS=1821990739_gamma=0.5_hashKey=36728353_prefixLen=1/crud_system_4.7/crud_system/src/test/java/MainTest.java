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

        // Try to create another record with code "abc" which is case-insensitive duplicate of "ABC"
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertTrue(!createResult2.isOk(), "Creating the second record with code abc should fail");
        assertEquals("duplicate", createResult2.getError(), "Error message for duplicate creation should be 'duplicate'");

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

        // Check if the read operations work correctly
        Main.Result<Main.Record> readAfterDelete = store.readById(2L);
        assertTrue(!readAfterDelete.isOk(), "Reading deleted record by ID should fail");
        assertEquals("not_found", readAfterDelete.getError(), "Error message for not found by ID should be 'not_found'");

        readAfterDelete = store.readByCode("LMN");
        assertTrue(!readAfterDelete.isOk(), "Reading deleted record by code should fail");
        assertEquals("not_found", readAfterDelete.getError(), "Error message for not found by code should be 'not_found'");

        readAfterDelete = store.readById(1L);
        assertTrue(readAfterDelete.isOk(), "Reading updated record by ID should succeed");

        readAfterDelete = store.readByCode("XYZ".toUpperCase());
        assertTrue(readAfterDelete.isOk(), "Reading updated record by code should succeed");

        // Check if the list operation returns correct results
        Main.Page<Main.Record> pageResults = store.list("", 0, 5);
        List<Main.Record> itemList = pageResults.getItems();
        int totalCount = pageResults.getTotal();

        assertTrue(itemList.size() == 1, "Should only have 1 remaining item");
        assertTrue(totalCount == 1, "Should only have 1 total item");
        assertTrue(itemList.stream().anyMatch(r -> "Modified".equals(r.getName())), "Remaining item should have modified name");

        List<Main.AuditEvent> auditEvents = store.audit();
        assertTrue(auditEvents.size() == 4, "Should have 4 audit events");

        assertTrue(auditEvents.get(0).getSeq() == 1,
            String.format("Audit 0 sequence should be 1 but got %d", auditEvents.get(0).getSeq())
        );
        assertTrue(auditEvents.get(0).getType() == Main.EventType.CREATE,
            String.format("Audit 0 type should be CREATE but got %s", auditEvents.get(0).getType())
        );

        assertTrue(auditEvents.get(2).getSeq() == 3,
            String.format("Audit 3 sequence should be 3 but got %d", auditEvents.get(2).getSeq())
        );
        assertTrue(auditEvents.get(2).getType() == Main.EventType.UPDATE,
            String.format("Audit 3 type should be UPDATE but got %s", auditEvents.get(2).getType())
        );

        assertTrue(auditEvents.get(3).getSeq() == 4,
            String.format("Audit 4 sequence should be 4 but got %d", auditEvents.get(3).getSeq())
        );
        assertTrue(auditEvents.get(3).getType() == Main.EventType.DELETE,
            String.format("Audit 4 type should be DELETE but got %s", auditEvents.get(3).getType())
        );

    }
}