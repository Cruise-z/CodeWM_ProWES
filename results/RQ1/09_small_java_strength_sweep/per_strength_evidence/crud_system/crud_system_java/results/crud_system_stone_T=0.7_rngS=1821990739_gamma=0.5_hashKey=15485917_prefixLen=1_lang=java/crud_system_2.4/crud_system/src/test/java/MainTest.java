import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Arrange
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        // Act
        Main.main(new String[]{});

        // Assert
        assertEquals("p10_crud_system_java OK\n", outputStream.toString());

        // Cleanup
        System.setOut(originalOut);
    }

    @Test
    public void test_duplicate_rejection() {
        // Arrange
        Main.Store store = new Main.Store();

        // Act & Assert
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Arrange
        Main.Store store = new Main.Store();
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "FirstRecord");
        Main.Result<Main.Record> createResult2 = store.create("LMN", "SecondRecord");

        long id1 = createResult1.getValue().getId();
        long id2 = createResult2.getValue().getId();

        // Update Name
        Main.Result<Main.Record> updateResult = store.updateName(id1, "UpdatedFirstRecord");
        assertTrue(updateResult.isOk());

        // Delete
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());

        // Read by Id
        Main.Result<Main.Record> readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertEquals("UpdatedFirstRecord", readByIdResult.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ");
        assertTrue(readByCodeResult.isOk());
        assertEquals("UpdatedFirstRecord", readByCodeResult.getValue().getName());

        // List
        Main.Page<Main.Record> page = store.list("", 0, 10);
        assertEquals(1, page.getTotal());
        assertEquals("XYZ", page.getItems().get(0).getCode());

        // Audit
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
    }
}