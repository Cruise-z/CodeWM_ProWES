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

        // Invoke main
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

        // Attempt to create duplicate record with different case
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create records
        Main.Result<Main.Record> resultCreate1 = store.create("ABC", "First");
        Main.Result<Main.Record> resultCreate2 = store.create("DEF", "Second");
        
        // Update name of first record
        Main.Result<Main.Record> resultUpdate = store.updateName(resultCreate1.getValue().getId(), "Updated First");
        
        // Delete second record
        Main.Result<Boolean> resultDelete = store.delete(resultCreate2.getValue().getId());
        
        // Verify CRUD operations
        assertTrue(resultCreate1.isOk());
        assertTrue(resultCreate2.isOk());
        assertTrue(resultUpdate.isOk());
        assertTrue(resultDelete.isOk());

        // Verify audit log
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
        
        // Verify list with filtering and pagination
        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal());
        assertEquals(1, page.getItems().size());
        assertEquals("Updated First", page.getItems().get(0).getName());

        // Verify read operations
        Main.Result<Main.Record> resultReadById = store.readById(resultCreate1.getValue().getId());
        Main.Result<Main.Record> resultReadByCode = store.readByCode("ABC");

        assertTrue(resultReadById.isOk());
        assertTrue(resultReadByCode.isOk());
        assertEquals("Updated First", resultReadById.getValue().getName());
        assertEquals("Updated First", resultReadByCode.getValue().getName());

        // Verify non-existent read
        Main.Result<Main.Record> resultReadByIdNotFound = store.readById(999L);
        Main.Result<Main.Record> resultReadByCodeNotFound = store.readByCode("XYZ");
        
        assertFalse(resultReadByIdNotFound.isOk());
        assertFalse(resultReadByCodeNotFound.isOk());
        assertEquals("not_found", resultReadByIdNotFound.getError());
        assertEquals("not_found", resultReadByCodeNotFound.getError());
    }
}