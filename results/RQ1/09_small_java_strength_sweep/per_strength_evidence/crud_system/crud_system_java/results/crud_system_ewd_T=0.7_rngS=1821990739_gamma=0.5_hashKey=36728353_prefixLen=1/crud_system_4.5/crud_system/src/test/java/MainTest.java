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
        System.setOut(System.out); // reset the standard output stream
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk(), "First record creation should succeed");

        Main.Result<Main.Record> createDuplicateResult = store.create("abc", "Second");
        assertTrue(!createDuplicateResult.isOk(), "Duplicate record creation should fail");
        assertEquals("duplicate", createDuplicateResult.getError(), "Error message should be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        store.create("XYZ", "Item1");
        store.create("LMN", "Item2");

        // Update name of the first record
        store.updateName(1L, "UpdatedItem1");

        // Delete second record
        store.delete(2L);

        // Read and verify the updated record
        Main.Result<Main.Record> readFirstResultAfterUpdate = store.readById(1L);
        assertTrue(readFirstResultAfterUpdate.isOk(), "Read updated record by ID should succeed");
        assertEquals("UpdatedItem1", readFirstResultAfterUpdate.getValue().getName());

        // Read and verify the second record was deleted
        Main.Result<Main.Record> readDeletedResult = store.readById(2L);
        assertTrue(!readDeletedResult.isOk(), "Read non-existent ID should fail");
        assertEquals("not_found", readDeletedResult.getError());

        // Check audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        List<Long> seqs = new ArrayList<>();
        List<Main.EventType> eventTypes = new ArrayList<>();
        List<Long> recordIds = new ArrayList<>();
        List<String> codes = new ArrayList<>();
        List<String> names = new ArrayList<>();

        for (Main.AuditEvent event : auditEvents) {
            seqs.add(event.getSeq());
            eventTypes.add(event.getType());
            recordIds.add(event.getRecordId());
            codes.add(event.getCode());
            names.add(event.getName());
        }

        assertEquals(Long.valueOf(1), seqs.get(0)); assertEquals(Long.valueOf(2), seqs.get(1)); assertEquals(Long.valueOf(3), seqs.get(2));
        assertEquals(Main.EventType.CREATE, eventTypes.get(0)); assertEquals(Main.EventType.UPDATE, eventTypes.get(1)); assertEquals(Main.EventType.DELETE, eventTypes.get(2));
        assertEquals(Long.valueOf(1), recordIds.get(0)); assertEquals(Long.valueOf(1), recordIds.get(1)); assertEquals(Long.valueOf(2), recordIds.get(2));
        assertEquals("XYZ", codes.get(0)); assertEquals("XYZ", codes.get(1)); assertEquals("LMN", codes.get(2));
        assertEquals("Item1", names.get(0)); assertEquals("UpdatedItem1", names.get(1)); assertEquals("Item2", names.get(2));

        // Perform list operation and verify results
        Main.Page<Main.Record> resultList = store.list("", 0, 5);
        assertEquals(1, resultList.getTotal()); // One record left

        List<Main.Record> items = resultList.getItems();
        assertTrue(items.size() <= 5);
        assertTrue(items.size() >= 0);
        assertTrue(resultList.getItems().size() <= 5);
        assertTrue(resultList.getItems().size() >= 0);
    }
}