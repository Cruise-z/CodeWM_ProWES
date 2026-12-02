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

        assertTrue(store.readByCode("ABC").isOk());
        assertFalse(store.readByCode("abc").isOk()); // Normalized should be treated as duplicate
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        store.create("XYZ", "Initial");
        store.create("uvw", "Another");
        
        // Update name of first record
        store.updateName(1L, "Modified");

        // Delete second record
        store.delete(2L);

        // Check audit trail
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        assertTrue(audits.stream().anyMatch(a -> 
            a.getType() == Main.EventType.CREATE && a.getRecordId() == 1 && a.getName().equals("Initial")));

        assertTrue(audits.stream().anyMatch(a -> 
            a.getType() == Main.EventType.UPDATE && a.getRecordId() == 1 && a.getName().equals("Modified")));
    
        assertTrue(audits.stream().anyMatch(a -> 
            a.getType() == Main.EventType.DELETE && a.getRecordId() == 2));

        // Check listing functionality
        Main.Page<Main.Record> listings = store.list("", 0, 5);
        assertEquals(1, listings.getTotal()); // One record left

        assertTrue(listings.getItems().stream().anyMatch(r -> 
            r.getId() == 1 && r.getCode().equals("XYZ") && r.getName().equals("Modified")));   
    }
}