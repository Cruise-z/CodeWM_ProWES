import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture stdout
        final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        final PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        // Execute main method
        Main.main(new String[]{});

        // Reset stdout
        System.setOut(originalOut);

        // Verify the output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Attempt to create a duplicate record (case-insensitive)
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Example");
        Main.Result<Main.Record> createResult2 = store.create("UVW", "Test");

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(createResult1.getValue().getId(), "Updated Example");

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(createResult2.getValue().getId());

        // Verify audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // Verify audit event types and sequences
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(1L, auditEvents.get(0).getSeq());

        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(2L, auditEvents.get(1).getSeq());

        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(3L, auditEvents.get(2).getSeq());

        // Verify list method
        Main.Page<Main.Record> listPage = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(2, listPage.getTotal());

        // Verify list ordering and contents
        List<Main.Record> records = listPage.getItems();
        assertEquals(2, records.size());

        // Verify the order of records by normalized code then by id
        assertEquals("TEST", records.get(0).getCode().toUpperCase(Locale.ROOT));
        assertEquals("Updated Example", records.get(1).getName());

        // Verify reading by ID
        Main.Result<Main.Record> readResult1 = store.readById(createResult1.getValue().getId());
        Main.Result<Main.Record> readResult2 = store.readById(createResult2.getValue().getId());

        assertNotNull(readResult1.getValue());
        assertNull(readResult2.getValue());

        // Verify reading by code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("XYZ");
        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("uvw");
        
        assertNotNull(readByCodeResult1.getValue());
        assertNotNull(readByCodeResult2.getValue());

        // Verify deletion
        assertTrue(deleteResult.getValue());
    }

}