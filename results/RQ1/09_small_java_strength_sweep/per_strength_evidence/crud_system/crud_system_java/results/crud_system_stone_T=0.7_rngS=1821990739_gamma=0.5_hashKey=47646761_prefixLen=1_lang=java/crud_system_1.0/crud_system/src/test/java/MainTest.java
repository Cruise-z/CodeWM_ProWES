import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture stdout
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        // Call main
        Main.main(new String[]{});

        // Reset stdout
        System.setOut(originalOut);

        // Assert output
        assertEquals("p10_crud_system_java OK\n", outputStream.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());
        assertEquals("ABC", result1.getValue().getCode());
        assertEquals("First", result1.getValue().getName());
        
        // Create second record with duplicate normalized code
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Example1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create second record
        Main.Result<Main.Record> createResult2 = store.create("UVW", "Example2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Read by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(record1.getId());
        assertTrue(readByIdResult1.isOk());
        assertEquals(record1, readByIdResult1.getValue());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("XYZ");
        assertTrue(readByCodeResult1.isOk());
        assertEquals(record1, readByCodeResult1.getValue());

        // Update name
        Main.Result<Main.Record> updateResult1 = store.updateName(record1.getId(), "UpdatedExample1");
        assertTrue(updateResult1.isOk());
        Main.Record updatedRecord1 = updateResult1.getValue();
        assertEquals("UpdatedExample1", updatedRecord1.getName());

        // Delete record
        Main.Result<Boolean> deleteResult2 = store.delete(record2.getId());
        assertTrue(deleteResult2.isOk());
        assertTrue(deleteResult2.getValue());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(updatedRecord1, listResult.getItems().get(0));

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
    }
}