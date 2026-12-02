import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;

## src/test/java/MainTest.java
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
        System.setOut(System.out);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk(), "Creating first record should be successful");
        assertNotNull(createResult1.getValue(), "Value of first record result should not be null");

        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk(), "Creating second record with duplicate code should fail");
        assertNull(createResult2.getValue(), "Value of second record result should be null");
        assertEquals("duplicate", createResult2.getError(), "Error message should be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        store.create("XYZ", "Initial");
        store.create("LMN", "Another");

        // Update name of first record
        store.updateName(1L, "Modified");

        // Delete second record
        store.delete(2L);

        // Read records to check state
        Main.Result<Main.Record> readResult1 = store.readById(1L);
        assertTrue(readResult1.isOk(), "Reading first record by ID should be successful");
        assertEquals("XYZ", readResult1.getValue().getCode(), "Code of first record should be 'XYZ'");
        assertEquals("Modified", readResult1.getValue().getName(), "Name of first record should be 'Modified'");

        Main.Result<Main.Record> readResult2 = store.readById(2L);
        assertFalse(readResult2.isOk(), "Reading second record by ID should fail");
        assertEquals("not_found", readResult2.getError(), "Error message should be 'not_found'");

        // Check audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size(), "There should be three audit events");

        Main.AuditEvent eventCreate1 = auditEvents.get(0);
        assertEquals(1, eventCreate1.getSeq(), "Create event seq should be 1");
        assertEquals(Main.EventType.CREATE, eventCreate1.getType(), "Create event type should be CREATE");
        assertEquals(1L, eventCreate1.getRecordId(), "Create event record ID should be 1");
        assertEquals("XYZ", eventCreate1.getCode(), "Create event record code should be 'XYZ'");
        assertEquals("Initial", eventCreate1.getName(), "Create event record name should be 'Initial'");

        Main.AuditEvent eventUpdate = auditEvents.get(1);
        assertEquals(2, eventUpdate.getSeq(), "Update event seq should be 2");
        assertEquals(Main.EventType.UPDATE, eventUpdate.getType(), "Update event type should be UPDATE");
        assertEquals(1L, eventUpdate.getRecordId(), "Update event record ID should be 1");
        assertEquals("XYZ", eventUpdate.getCode(), "Update event record code should be 'XYZ'");
        assertEquals("Modified", eventUpdate.getName(), "Update event record name should be 'Modified'");

        Main.AuditEvent eventDelete = auditEvents.get(2);
        assertEquals(3, eventDelete.getSeq(), "Delete event seq should be 3");
        assertEquals(Main.EventType.DELETE, eventDelete.getType(), "Delete event type should be DELETE");
        assertEquals(2L, eventDelete.getRecordId(), "Delete event record ID should be 2");
        assertEquals("LMN", eventDelete.getCode(), "Delete event record code should be 'LMN'");
        assertEquals("Another", eventDelete.getName(), "Delete event record name should be 'Another'");

        // Check listing functionality with query and pagination
        List<Main.Record> expectedList = new ArrayList<>();
        expectedList.add(readResult1.getValue());

        Main.Page<Main.Record> resultList = store.list("", 0, 10);
        assertTrue(resultList.getTotal() == 1, "Total items in paginated list should be 1");
        assertTrue(resultList.getItems().size() == 1, "Number of items in paginated list should be 1");
        assertTrue(resultList.getItems().get(0) == expectedList.get(0), "Items in paginated list should match expected");
    }
}