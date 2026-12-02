
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Store store;

    @BeforeEach
    public void setUp() {
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream stdout = System.out;
        try {
            System.setOut(new PrintStream(baos));

            Main.main(new String[]{});
            
            assertEquals("p10_crud_system_java OK\n", baos.toString("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            fail("UTF-8 encoding not supported");
        } finally {
            System.setOut(stdout);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> createFirst = store.create("ABC", "First");
        assertTrue(createFirst.isOk());

        Main.Result<Main.Record> createSecond = store.create("abc", "Second");
        assertFalse(createSecond.isOk());
        assertEquals("duplicate", createSecond.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        store.create("ABC", "First").getValue();
        store.create("XYZ", "Second").getValue();

        // Read by ID and Code
        assertEquals("First", store.readById(1).getValue().getName());
        assertEquals("Second", store.readByCode("XYZ").getValue().getName());

        // Update name
        store.updateName(1, "UpdatedFirst").getValue();
        assertEquals("UpdatedFirst", store.readById(1).getValue().getName());

        // Delete the second record
        store.delete(2).getValue();

        // Verify the remaining state via list
        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal());
        assertEquals("UpdatedFirst", page.getItems().get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(4, audits.size());
        assertEquals(1, audits.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, audits.get(0).getType());
        assertEquals(1, audits.get(0).getRecordId());
        assertEquals("ABC", audits.get(0).getCode());
        assertEquals("First", audits.get(0).getName());
        
        assertEquals(2, audits.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, audits.get(1).getType());
        assertEquals(2, audits.get(1).getRecordId());
        assertEquals("XYZ", audits.get(1).getCode());
        assertEquals("Second", audits.get(1).getName());
        
        assertEquals(3, audits.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, audits.get(2).getType());
        assertEquals(1, audits.get(2).getRecordId());
        assertEquals("ABC", audits.get(2).getCode());
        assertEquals("UpdatedFirst", audits.get(2).getName());
        
        assertEquals(4, audits.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, audits.get(3).getType());
        assertEquals(2, audits.get(3).getRecordId());
        assertEquals("XYZ", audits.get(3).getCode());
        assertEquals("Second", audits.get(3).getName());
    }
}