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

        // Act & Assert - Create "ABC" and check it succeeds
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());

        // Act & Assert - Create "abc" and check it fails due to case-insensitive duplicate
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Arrange
        Main.Store store = new Main.Store();

        // Act & Assert - Create records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();
        assertNotNull(record1);
        assertEquals(1, record1.getId());
        assertEquals("CODE1", record1.getCode());
        assertEquals("First Record", record1.getName());

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();
        assertNotNull(record2);
        assertEquals(2, record2.getId());
        assertEquals("CODE2", record2.getCode());
        assertEquals("Second Record", record2.getName());

        // Act & Assert - Read by id
        Main.Result<Main.Record> readResultById = store.readById(1);
        assertTrue(readResultById.isOk());
        Main.Record readRecordById = readResultById.getValue();
        assertNotNull(readRecordById);
        assertEquals(record1.getId(), readRecordById.getId());
        assertEquals(record1.getCode(), readRecordById.getCode());
        assertEquals(record1.getName(), readRecordById.getName());

        // Act & Assert - Read by code
        Main.Result<Main.Record> readResultByCode = store.readByCode("CODE1");
        assertTrue(readResultByCode.isOk());
        Main.Record readRecordByCode = readResultByCode.getValue();
        assertNotNull(readRecordByCode);
        assertEquals(record1.getId(), readRecordByCode.getId());
        assertEquals(record1.getCode(), readRecordByCode.getCode());
        assertEquals(record1.getName(), readRecordByCode.getName());

        // Act & Assert - Update name
        Main.Result<Main.Record> updateResult = store.updateName(1, "Updated First Record");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord = updateResult.getValue();
        assertNotNull(updatedRecord);
        assertEquals(1, updatedRecord.getId());
        assertEquals("CODE1", updatedRecord.getCode());
        assertEquals("Updated First Record", updatedRecord.getName());

        // Act & Assert - Delete record
        Main.Result<Boolean> deleteResult = store.delete(2);
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // Act & Assert - List all records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertNotNull(listResult);
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        Main.Record listedRecord = items.get(0);
        assertNotNull(listedRecord);
        assertEquals(1, listedRecord.getId());
        assertEquals("CODE1", listedRecord.getCode());
        assertEquals("Updated First Record", listedRecord.getName());
        assertEquals(1, listResult.getTotal());

        // Act & Assert - Audit log
        List<Main.AuditEvent> auditResults = store.audit();
        assertNotNull(auditResults);
        assertEquals(4, auditResults.size());

        Main.AuditEvent auditCreate1 = auditResults.get(0);
        assertNotNull(auditCreate1);
        assertEquals(1, auditCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(1, auditCreate1.getRecordId());
        assertEquals("CODE1", auditCreate1.getCode());
        assertEquals("First Record", auditCreate1.getName());

        Main.AuditEvent auditCreate2 = auditResults.get(1);
        assertNotNull(auditCreate2);
        assertEquals(2, auditCreate2.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate2.getType());
        assertEquals(2, auditCreate2.getRecordId());
        assertEquals("CODE2", auditCreate2.getCode());
        assertEquals("Second Record", auditCreate2.getName());

        Main.AuditEvent auditUpdate = auditResults.get(2);
        assertNotNull(auditUpdate);
        assertEquals(3, auditUpdate.getSeq());
        assertEquals(Main.EventType.UPDATE, auditUpdate.getType());
        assertEquals(1, auditUpdate.getRecordId());
        assertEquals("CODE1", auditUpdate.getCode());
        assertEquals("Updated First Record", auditUpdate.getName());

        Main.AuditEvent auditDelete = auditResults.get(3);
        assertNotNull(auditDelete);
        assertEquals(4, auditDelete.getSeq());
        assertEquals(Main.EventType.DELETE, auditDelete.getType());
        assertEquals(2, auditDelete.getRecordId());
        assertEquals("CODE2", auditDelete.getCode());
        assertEquals("Second Record", auditDelete.getName());
    }
}