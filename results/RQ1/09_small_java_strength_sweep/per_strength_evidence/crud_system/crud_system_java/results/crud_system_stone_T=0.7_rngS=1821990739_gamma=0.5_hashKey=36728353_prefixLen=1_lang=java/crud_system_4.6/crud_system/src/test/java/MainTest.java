import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Store store;

    @BeforeEach
    public void setUp() {
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        final PrintStream originalOut = System.out;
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
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());

        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Test1");
        assertTrue(createResult1.isOk());
        long id1 = createResult1.getValue().getId();

        Main.Result<Main.Record> createResult2 = store.create("uvw", "Test2");
        assertTrue(createResult2.isOk());
        long id2 = createResult2.getValue().getId();

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated Test1");
        assertTrue(updateResult.isOk());
        assertEquals("Updated Test1", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Check audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent eventCreate1 = auditEvents.get(0);
        assertEquals(1L, eventCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, eventCreate1.getType());
        assertEquals("XYZ", eventCreate1.getCode());
        assertEquals("Test1", eventCreate1.getName());

        Main.AuditEvent eventUpdate1 = auditEvents.get(1);
        assertEquals(2L, eventUpdate1.getSeq());
        assertEquals(Main.EventType.UPDATE, eventUpdate1.getType());
        assertEquals("XYZ", eventUpdate1.getCode());
        assertEquals("Test1", eventUpdate1.getName()); // Name before update

        Main.AuditEvent eventDelete2 = auditEvents.get(2);
        assertEquals(3L, eventDelete2.getSeq());
        assertEquals(Main.EventType.DELETE, eventDelete2.getType());
        assertEquals("uvw", eventDelete2.getCode());
        assertEquals("Test2", eventDelete2.getName());

        // Check listing functionality
        Main.Page<Main.Record> resultList = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, resultList.getTotal()); // One record left

        List<Main.Record> recordList = resultList.getItems();
        assertEquals(1, recordList.size());

        Main.Record record = recordList.get(0);
        assertEquals("XYZ", record.getCode());
        assertEquals("Updated Test1", record.getName());
        assertEquals(1L, record.getId());
    }
}