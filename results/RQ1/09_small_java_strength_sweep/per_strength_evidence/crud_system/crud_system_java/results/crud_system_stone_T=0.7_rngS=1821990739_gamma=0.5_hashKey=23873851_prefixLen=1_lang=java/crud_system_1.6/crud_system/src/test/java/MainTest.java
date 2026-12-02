import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Arrange
        final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        final PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        // Act
        Main.main(new String[]{});

        // Assert
        assertEquals("p10_crud_system_java OK\n", outContent.toString());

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
        assertNotNull(result1.getValue());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Arrange
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "First");
        Main.Result<Main.Record> createResult2 = store.create("UVW", "Second");
        assertTrue(createResult1.isOk());
        assertTrue(createResult2.isOk());

        Main.Record record1 = createResult1.getValue();
        Main.Record record2 = createResult2.getValue();

        // Update record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First");
        assertTrue(updateResult.isOk());

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("Updated First", listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        Main.AuditEvent event2 = auditEvents.get(1);
        Main.AuditEvent event3 = auditEvents.get(2);

        assertEquals(1, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(record1.getId(), event1.getRecordId());
        assertEquals("XYZ", event1.getCode());
        assertEquals("First", event1.getName());

        assertEquals(2, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(record1.getId(), event2.getRecordId());
        assertEquals("XYZ", event2.getCode());
        assertEquals("Updated First", event2.getName());

        assertEquals(3, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(record2.getId(), event3.getRecordId());
        assertEquals("UVW", event3.getCode());
        assertEquals("Second", event3.getName());
    }
}