import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        Main.main(new String[]{});

        // Assert that the output is exactly "p10_crud_system_java OK\n"
        assertEquals("p10_crud_system_java OK\n", outContent.toString());

        // Reset System.out
        System.setOut(System.out);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // First create should succeed
        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());

        // Second create with duplicate code should fail
        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "First Record");
        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Second Record");

        assertTrue(firstCreateResult.isOk());
        assertTrue(secondCreateResult.isOk());

        Main.Record firstRecord = firstCreateResult.getValue();
        Main.Record secondRecord = secondCreateResult.getValue();

        // Read by id should work
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(firstRecord, readByIdResult.getValue());

        // Read by code should work
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(firstRecord, readByCodeResult.getValue());

        // Update the first record's name
        Main.Result<Main.Record> updateNameResult = store.updateName(firstRecord.getId(), "Updated First Record");
        assertTrue(updateNameResult.isOk());
        assertEquals("Updated First Record", updateNameResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Audit should have 3 events: CREATE, UPDATE, DELETE
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent firstAuditEvent = auditEvents.get(0);
        Main.AuditEvent secondAuditEvent = auditEvents.get(1);
        Main.AuditEvent thirdAuditEvent = auditEvents.get(2);

        assertEquals(1L, firstAuditEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstAuditEvent.getType());
        assertEquals(firstRecord.getId(), firstAuditEvent.getRecordId());
        assertEquals("CODE1", firstAuditEvent.getCode());
        assertEquals("First Record", firstAuditEvent.getName());

        assertEquals(2L, secondAuditEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, secondAuditEvent.getType());
        assertEquals(firstRecord.getId(), secondAuditEvent.getRecordId());
        assertEquals("CODE1", secondAuditEvent.getCode());
        assertEquals("Updated First Record", secondAuditEvent.getName());

        assertEquals(3L, thirdAuditEvent.getSeq());
        assertEquals(Main.EventType.DELETE, thirdAuditEvent.getType());
        assertEquals(secondRecord.getId(), thirdAuditEvent.getRecordId());
        assertEquals("CODE2", thirdAuditEvent.getCode());
        assertEquals("Second Record", thirdAuditEvent.getName());
    }
}