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
        assertTrue(createResult1.isOk(), "Creating valid code ABC should succeed.");
        
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk(), "Creating case-insensitive duplicate abc after ABC should fail.");
        assertEquals("duplicate", createResult2.getError(), "Error message on duplicte creation should be \"duplicate\"");
        
        assertTrue(store.readByCode("ABC").isOk(), "Reading previously created record with code ABC should succeed.");
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        store.create("XYZ", "Initial");
        store.create("LMN", "Other");
        
        // Update the name of the first record
        store.updateName(1L, "Modified");

        // Delete the second record
        store.delete(2L);

        // Check audit trail
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        assertTrue(audits.stream().anyMatch(a -> 
            a.getSeq() == 1 && a.getType() == Main.EventType.CREATE && a.getRecordId() == 1),
            "Audit should include CREATE event for first record");

        assertTrue(audits.stream().anyMatch(a -> 
            a.getSeq() == 2 && a.getType() == Main.EventType.UPDATE && a.getRecordId() == 1),
            "Audit should include UPDATE event for first record");

        assertTrue(audits.stream().anyMatch(a -> 
            a.getSeq() == 3 && a.getType() == Main.EventType.DELETE && a.getRecordId() == 2),
            "Audit should include DELETE event for second record");

        // Check listing functionality
        Main.Page<Main.Record> listings = store.list("", 0, 5);
        
        List<Main.Record> expectedList = new ArrayList<>();
        expectedList.add(store.readById(1).getValue());
        expectedList = expectedList.stream()
            .sorted(Comparator.comparing((Main.Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparingLong(Main.Record::getId))
            .toList();

        List<Main.Record> resultList = listings.getItems().stream().sorted(Comparator.comparing((Main.Record r) -> 
            r.getCode().toUpperCase(Locale.ROOT)).thenComparingLong(Main.Record::getId))
                .toList();

        assertTrue(resultList.equals(expectedList));

    }
}