import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final StringBuilder outContent = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) {
                outContent.append((char) b);
            }
        }));

        // Call the main method
        Main.main(new String[0]);

        // Reset System.out
        System.setOut(System.out);

        // Assert the output
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstResult = store.create("ABC", "First");
        assertTrue(firstResult.isOk());
        assertNotNull(firstResult.getValue());

        // Attempt to create a duplicate record with different case
        Main.Result<Main.Record> secondResult = store.create("abc", "Second");
        assertFalse(secondResult.isOk());
        assertNull(secondResult.getValue());
        assertEquals("duplicate", secondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstCreateResult = store.create("CODE1", "Name1");
        assertTrue(firstCreateResult.isOk());
        Main.Record firstRecord = firstCreateResult.getValue();

        // Create second record
        Main.Result<Main.Record> secondCreateResult = store.create("CODE2", "Name2");
        assertTrue(secondCreateResult.isOk());
        Main.Record secondRecord = secondCreateResult.getValue();

        // Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedFirstRecord = updateResult.getValue();

        // Delete second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read updated first record
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readByIdRecord = readByIdResult.getValue();
        assertEquals("UpdatedName1", readByIdRecord.getName());

        // Read by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        Main.Record readByCodeRecord = readByCodeResult.getValue();
        assertEquals(firstRecord.getId(), readByCodeRecord.getId());

        // List records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals(firstRecord.getId(), items.get(0).getId());
        assertEquals("UpdatedName1", items.get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent firstAuditEvent = auditEvents.get(0);
        assertEquals(1L, firstAuditEvent.getSeq());
        assertEquals(Main.EventType.CREATE, firstAuditEvent.getType());
        assertEquals(firstRecord.getId(), firstAuditEvent.getRecordId());
        assertEquals("CODE1", firstAuditEvent.getCode());
        assertEquals("Name1", firstAuditEvent.getName());

        Main.AuditEvent secondAuditEvent = auditEvents.get(1);
        assertEquals(2L, secondAuditEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, secondAuditEvent.getType());
        assertEquals(firstRecord.getId(), secondAuditEvent.getRecordId());
        assertEquals("CODE1", secondAuditEvent.getCode());
        assertEquals("UpdatedName1", secondAuditEvent.getName());

        Main.AuditEvent thirdAuditEvent = auditEvents.get(2);
        assertEquals(3L, thirdAuditEvent.getSeq());
        assertEquals(Main.EventType.DELETE, thirdAuditEvent.getType());
        assertEquals(secondRecord.getId(), thirdAuditEvent.getRecordId());
        assertEquals("CODE2", thirdAuditEvent.getCode());
        assertEquals("Name2", thirdAuditEvent.getName());
    }
}