import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Arrange & Act & Assert
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        Main.main(new String[]{});

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
        System.setOut(System.out); // Reset to standard output
    }

    @Test
    public void test_duplicate_rejection() {
        // Arrange
        Main.Store store = new Main.Store();

        // Act & Assert - Create "ABC" should succeed
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Act & Assert - Create "abc" should be rejected due to case-insensitive duplicate
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Arrange
        Main.Store store = new Main.Store();

        // Act & Assert - Create records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "First");
        Main.Result<Main.Record> createResult2 = store.create("uvw", "Second");
        assertTrue(createResult1.isOk());
        assertTrue(createResult2.isOk());

        Main.Record record1 = createResult1.getValue();
        Main.Record record2 = createResult2.getValue();
        assertNotNull(record1);
        assertNotNull(record2);

        // Act & Assert - Read by Id and Code
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        Main.Result<Main.Record> readByCodeResult = store.readByCode("xyz");
        assertTrue(readByIdResult.isOk());
        assertTrue(readByCodeResult.isOk());
        assertEquals(record1, readByIdResult.getValue());
        assertEquals(record1, readByCodeResult.getValue());

        // Act & Assert - Update name
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord = updateResult.getValue();
        assertNotNull(updatedRecord);
        assertEquals("Updated First", updatedRecord.getName());

        // Act & Assert - Delete record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Act & Assert - List records
        Main.Page<Main.Record> page = store.list("", 0, 100);
        List<Main.Record> items = page.getItems();
        assertEquals(1, page.getTotal());
        assertEquals(1, items.size());
        assertEquals(updatedRecord, items.get(0));

        // Act & Assert - Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        Main.AuditEvent auditCreate1 = auditEvents.get(0);
        Main.AuditEvent auditCreate2 = auditEvents.get(1);
        Main.AuditEvent auditUpdate = auditEvents.get(2);
        Main.AuditEvent auditDelete = auditEvents.get(3);

        assertEquals(1, auditCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(record1.getId(), auditCreate1.getRecordId());
        assertEquals("XYZ", auditCreate1.getCode());
        assertEquals("First", auditCreate1.getName());

        assertEquals(2, auditCreate2.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate2.getType());
        assertEquals(record2.getId(), auditCreate2.getRecordId());
        assertEquals("uvw", auditCreate2.getCode());
        assertEquals("Second", auditCreate2.getName());

        assertEquals(3, auditUpdate.getSeq());
        assertEquals(Main.EventType.UPDATE, auditUpdate.getType());
        assertEquals(record1.getId(), auditUpdate.getRecordId());
        assertEquals("XYZ", auditUpdate.getCode());
        assertEquals("Updated First", auditUpdate.getName());

        assertEquals(4, auditDelete.getSeq());
        assertEquals(Main.EventType.DELETE, auditDelete.getType());
        assertEquals(record2.getId(), auditDelete.getRecordId());
        assertEquals("uvw", auditDelete.getCode());
        assertEquals("Second", auditDelete.getName());
    }
}