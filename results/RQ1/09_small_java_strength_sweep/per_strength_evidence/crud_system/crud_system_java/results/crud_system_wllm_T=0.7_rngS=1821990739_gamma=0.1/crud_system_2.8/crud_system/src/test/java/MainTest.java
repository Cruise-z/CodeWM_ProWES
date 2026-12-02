
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        // Execute main
        Main.main(new String[]{});

        // Restore standard out
        System.setOut(originalOut);

        // Verify output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());

        // Attempt to create duplicate record with case variation
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        long id1 = createResult1.getValue().getId();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult2.isOk());
        long id2 = createResult2.getValue().getId();

        // Read by ID
        Main.Result<Main.Record> readResultById1 = store.readById(id1);
        assertTrue(readResultById1.isOk());
        assertEquals("CODE1", readResultById1.getValue().getCode());
        assertEquals("Name1", readResultById1.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readResultByCode1 = store.readByCode("CODE1");
        assertTrue(readResultByCode1.isOk());
        assertEquals(id1, readResultByCode1.getValue().getId());

        // Update name
        Main.Result<Main.Record> updateResult = store.updateName(id1, "UpdatedName1");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedName1", updateResult.getValue().getName());

        // Read updated record by ID
        Main.Result<Main.Record> readResultByIdAfterUpdate = store.readById(id1);
        assertTrue(readResultByIdAfterUpdate.isOk());
        assertEquals("UpdatedName1", readResultByIdAfterUpdate.getValue().getName());

        // Delete record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());

        // Read deleted record by ID
        Main.Result<Main.Record> readDeletedResultById = store.readById(id2);
        assertFalse(readDeletedResultById.isOk());
        assertEquals("not_found", readDeletedResultById.getError());

        // Read deleted record by Code
        Main.Result<Main.Record> readDeletedResultByCode = store.readByCode("CODE2");
        assertFalse(readDeletedResultByCode.isOk());
        assertEquals("not_found", readDeletedResultByCode.getError());

        // List all records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(id1, listResult.getItems().get(0).getId());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("UpdatedName1", listResult.getItems().get(0).getName());

        // Verify audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(id1, auditEvents.get(0).getRecordId());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("Name1", auditEvents.get(0).getName());

        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(id2, auditEvents.get(1).getRecordId());
        assertEquals("CODE2", auditEvents.get(1).getCode());
        assertEquals("Name2", auditEvents.get(1).getName());

        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(id1, auditEvents.get(2).getRecordId());
        assertEquals("CODE1", auditEvents.get(2).getCode());
        assertEquals("UpdatedName1", auditEvents.get(2).getName());

        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(id2, auditEvents.get(3).getRecordId());
        assertEquals("CODE2", auditEvents.get(3).getCode());
        assertEquals("Name2", auditEvents.get(3).getName());
    }
}