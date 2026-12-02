
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @Test
    public void test_main_prints_ok() {
        Main.main(new String[]{});
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // Create first record
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        // Attempt to create a duplicate record with case variation
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertNotNull(createResult2.getError());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());
        long id1 = createResult1.getValue().getId();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());
        long id2 = createResult2.getValue().getId();

        // Read by ID
        Main.Result<Main.Record> readResult1 = store.readById(id1);
        assertTrue(readResult1.isOk());
        assertNotNull(readResult1.getValue());
        assertEquals("CODE1", readResult1.getValue().getCode());
        assertEquals("Name1", readResult1.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readResult2 = store.readByCode("CODE2");
        assertTrue(readResult2.isOk());
        assertNotNull(readResult2.getValue());
        assertEquals(id2, readResult2.getValue().getId());
        assertEquals("CODE2", readResult2.getValue().getCode());
        assertEquals("Name2", readResult2.getValue().getName());

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "UpdatedName1");
        assertTrue(updateResult.isOk());
        assertNotNull(updateResult.getValue());
        assertEquals(id1, updateResult.getValue().getId());
        assertEquals("CODE1", updateResult.getValue().getCode());
        assertEquals("UpdatedName1", updateResult.getValue().getName());

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertNotNull(deleteResult.getValue());
        assertTrue(deleteResult.getValue());

        // Read by ID again after deletion
        Main.Result<Main.Record> readAfterDelete = store.readById(id2);
        assertFalse(readAfterDelete.isOk());
        assertNotNull(readAfterDelete.getError());
        assertEquals("not_found", readAfterDelete.getError());

        // List all records with filter
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertNotNull(listResult.getItems());
        assertEquals(1, listResult.getTotal());
        assertEquals(id1, listResult.getItems().get(0).getId());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("UpdatedName1", listResult.getItems().get(0).getName());

        // Verify audit events
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertNotNull(auditEvents);
        assertEquals(3, auditEvents.size());

        Main.AuditEvent auditEvent1 = auditEvents.get(0);
        assertNotNull(auditEvent1);
        assertEquals(1, auditEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent1.getType());
        assertEquals(id1, auditEvent1.getRecordId());
        assertEquals("CODE1", auditEvent1.getCode());
        assertEquals("Name1", auditEvent1.getName());

        Main.AuditEvent auditEvent2 = auditEvents.get(1);
        assertNotNull(auditEvent2);
        assertEquals(2, auditEvent2.getSeq());
        assertEquals(Main.EventType.CREATE, auditEvent2.getType());
        assertEquals(id2, auditEvent2.getRecordId());
        assertEquals("CODE2", auditEvent2.getCode());
        assertEquals("Name2", auditEvent2.getName());

        Main.AuditEvent auditEvent3 = auditEvents.get(2);
        assertNotNull(auditEvent3);
        assertEquals(3, auditEvent3.getSeq());
        assertEquals(Main.EventType.DELETE, auditEvent3.getType());
        assertEquals(id2, auditEvent3.getRecordId());
        assertEquals("CODE2", auditEvent3.getCode());
        assertEquals("Name2", auditEvent3.getName());
    }
}