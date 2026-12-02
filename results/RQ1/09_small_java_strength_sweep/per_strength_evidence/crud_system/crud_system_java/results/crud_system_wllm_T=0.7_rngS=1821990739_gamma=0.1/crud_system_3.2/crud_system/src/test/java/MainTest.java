
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Use ByteArrayOutputStream to capture stdout
        final java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream oldOut = System.out;
        try {
            System.setOut(new java.io.PrintStream(out));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", out.toString());
        } finally {
            System.setOut(oldOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        // First create is successful
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());
        assertNull(result1.getError());
        
        // Second create with duplicate normalized code is rejected
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertNotNull(result2.getError());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());
        
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());

        long id1 = createResult1.getValue().getId();
        long id2 = createResult2.getValue().getId();

        // Read by ID and Code for both records
        Main.Result<Main.Record> readResultById1 = store.readById(id1);
        assertTrue(readResultById1.isOk());
        assertNotNull(readResultById1.getValue());
        assertEquals(id1, readResultById1.getValue().getId());
        assertEquals("CODE1", readResultById1.getValue().getCode());
        assertEquals("Name1", readResultById1.getValue().getName());

        Main.Result<Main.Record> readResultByCode1 = store.readByCode("CODE1");
        assertTrue(readResultByCode1.isOk());
        assertNotNull(readResultByCode1.getValue());
        assertEquals(id1, readResultByCode1.getValue().getId());
        assertEquals("CODE1", readResultByCode1.getValue().getCode());
        assertEquals("Name1", readResultByCode1.getValue().getName());

        Main.Result<Main.Record> readResultById2 = store.readById(id2);
        assertTrue(readResultById2.isOk());
        assertNotNull(readResultById2.getValue());
        assertEquals(id2, readResultById2.getValue().getId());
        assertEquals("CODE2", readResultById2.getValue().getCode());
        assertEquals("Name2", readResultById2.getValue().getName());

        Main.Result<Main.Record> readResultByCode2 = store.readByCode("CODE2");
        assertTrue(readResultByCode2.isOk());
        assertNotNull(readResultByCode2.getValue());
        assertEquals(id2, readResultByCode2.getValue().getId());
        assertEquals("CODE2", readResultByCode2.getValue().getCode());
        assertEquals("Name2", readResultByCode2.getValue().getName());

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "UpdatedName1");
        assertTrue(updateResult.isOk());
        assertNotNull(updateResult.getValue());
        assertEquals(id1, updateResult.getValue().getId());
        assertEquals("CODE1", updateResult.getValue().getCode());
        assertEquals("UpdatedName1", updateResult.getValue().getName());

        // Read by ID again to check the updated name
        Main.Result<Main.Record> readResultById1Updated = store.readById(id1);
        assertTrue(readResultById1Updated.isOk());
        assertNotNull(readResultById1Updated.getValue());
        assertEquals(id1, readResultById1Updated.getValue().getId());
        assertEquals("CODE1", readResultById1Updated.getValue().getCode());
        assertEquals("UpdatedName1", readResultById1Updated.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertNotNull(deleteResult.getValue());
        assertTrue(deleteResult.getValue());

        // Read by ID again to check deletion
        Main.Result<Main.Record> readResultById2Deleted = store.readById(id2);
        assertFalse(readResultById2Deleted.isOk());
        assertNull(readResultById2Deleted.getValue());
        assertNotNull(readResultById2Deleted.getError());
        assertEquals("not_found", readResultById2Deleted.getError());

        // List all records with empty query
        Main.Page<Main.Record> listResultEmptyQuery = store.list("", 0, 10);
        assertNotNull(listResultEmptyQuery.getItems());
        assertEquals(1, listResultEmptyQuery.getTotal());
        assertEquals(id1, listResultEmptyQuery.getItems().get(0).getId());
        assertEquals("CODE1", listResultEmptyQuery.getItems().get(0).getCode());
        assertEquals("UpdatedName1", listResultEmptyQuery.getItems().get(0).getName());

        // List all records with query matching part of the name
        Main.Page<Main.Record> listResultPartialNameMatch = store.list("tedNa", 0, 10);
        assertNotNull(listResultPartialNameMatch.getItems());
        assertEquals(1, listResultPartialNameMatch.getTotal());
        assertEquals(id1, listResultPartialNameMatch.getItems().get(0).getId());
        assertEquals("CODE1", listResultPartialNameMatch.getItems().get(0).getCode());
        assertEquals("UpdatedName1", listResultPartialNameMatch.getItems().get(0).getName());

        // List all records with query not matching anything
        Main.Page<Main.Record> listResultNoMatch = store.list("NonExistent", 0, 10);
        assertNotNull(listResultNoMatch.getItems());
        assertEquals(0, listResultNoMatch.getTotal());
        assertTrue(listResultNoMatch.getItems().isEmpty());

        // Verify audit events in correct order and content
        List<Main.AuditEvent> auditEvents = store.audit();
        assertNotNull(auditEvents);
        assertEquals(3, auditEvents.size());

        Main.AuditEvent createEvent1 = auditEvents.get(0);
        assertNotNull(createEvent1);
        assertEquals(1L, createEvent1.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(id1, createEvent1.getRecordId());
        assertEquals("CODE1", createEvent1.getCode());
        assertEquals("Name1", createEvent1.getName());

        Main.AuditEvent createEvent2 = auditEvents.get(1);
        assertNotNull(createEvent2);
        assertEquals(2L, createEvent2.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent2.getType());
        assertEquals(id2, createEvent2.getRecordId());
        assertEquals("CODE2", createEvent2.getCode());
        assertEquals("Name2", createEvent2.getName());

        Main.AuditEvent updateEvent = auditEvents.get(2);
        assertNotNull(updateEvent);
        assertEquals(3L, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(id1, updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("UpdatedName1", updateEvent.getName());
    }
}