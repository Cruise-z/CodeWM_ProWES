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
        assertEquals(1, listResult.getTotal());
        List<Main.Record> listedRecords = listResult.getItems();
        assertNotNull(listedRecords);
        assertEquals(1, listedRecords.size());
        Main.Record listedRecord = listedRecords.get(0);
        assertNotNull(listedRecord);
        assertEquals(1, listedRecord.getId());
        assertEquals("CODE1", listedRecord.getCode());
        assertEquals("Updated First Record", listedRecord.getName());

        // Act & Assert - Audit
        List<Main.AuditEvent> auditEvents = store.audit();
        assertNotNull(auditEvents);
        assertEquals(4, auditEvents.size());

        Main.AuditEvent auditEvent1 = auditEvents.get(0);
        assertNotNull(auditEvent1);
        assertEquals(1, auditEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent1.getType());
        assertEquals(1, auditEvent1.getRecordId());
        assertEquals("CODE1", auditEvent1.getCode());
        assertEquals("First Record", auditEvent1.getName());

        Main.AuditEvent auditEvent2 = auditEvents.get(1);
        assertNotNull(auditEvent2);
        assertEquals(2, auditEvent2.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent2.getType());
        assertEquals(2, auditEvent2.getRecordId());
        assertEquals("CODE2", auditEvent2.getCode());
        assertEquals("Second Record", auditEvent2.getName());

        Main.AuditEvent auditEvent3 = auditEvents.get(2);
        assertNotNull(auditEvent3);
        assertEquals(3, auditEvent3.getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvent3.getType());
        assertEquals(1, auditEvent3.getRecordId());
        assertEquals("CODE1", auditEvent3.getCode());
        assertEquals("Updated First Record", auditEvent3.getName());

        Main.AuditEvent auditEvent4 = auditEvents.get(3);
        assertNotNull(auditEvent4);
        assertEquals(4, auditEvent4.getSeq());
        assertEquals(Main.EventType.DELETE, auditEvent4.getType());
        assertEquals(2, auditEvent4.getRecordId());
        assertEquals("CODE2", auditEvent4.getCode());
        assertEquals("Second Record", auditEvent4.getName());
    }
}