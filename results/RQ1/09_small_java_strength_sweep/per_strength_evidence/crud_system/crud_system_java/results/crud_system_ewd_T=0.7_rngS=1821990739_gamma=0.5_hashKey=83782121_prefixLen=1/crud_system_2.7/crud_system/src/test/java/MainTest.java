import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Capture the standard output
        final String expectedOutput = "p10_crud_system_java OK\n";
        final var originalOut = System.out;
        try {
            final var outContent = new java.io.ByteArrayOutputStream();
            System.setOut(new java.io.PrintStream(outContent));

            // Call the main method
            Main.main(new String[]{});

            // Reset the standard output and assert the captured output
            assertEquals(expectedOutput, outContent.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // First create should succeed
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());

        // Second create with same code (different case) should fail due to duplication
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Record record1 = store.create("CODE1", "Name1").getValue();
        Main.Record record2 = store.create("code2", "Name2").getValue();

        // Update the name of the first record
        Main.Record updatedRecord1 = store.updateName(record1.getId(), "UpdatedName1").getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete the second record
        assertTrue(store.delete(record2.getId()).isOk());

        // Read the first record by ID after update
        Main.Record readRecord1 = store.readById(record1.getId()).getValue();
        assertEquals(updatedRecord1, readRecord1);

        // Read the first record by normalized code
        Main.Record readRecord1ByCode = store.readByCode("code1").getValue();
        assertEquals(readRecord1, readRecord1ByCode);

        // List all records
        Main.Page<Main.Record> allRecordsPage = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, allRecordsPage.getTotal());
        assertEquals(1, allRecordsPage.getItems().size());

        // List records by name query
        Main.Page<Main.Record> nameQueryPage = store.list("updatedname1", 0, Integer.MAX_VALUE);
        assertEquals(1, nameQueryPage.getTotal());
        assertEquals(1, nameQueryPage.getItems().size());

        // List records by non-matching query should return empty list
        Main.Page<Main.Record> emptyPage = store.list("nonexistent", 0, Integer.MAX_VALUE);
        assertEquals(0, emptyPage.getTotal());
        assertEquals(0, emptyPage.getItems().size());

        // List records with negative offset or limit should return empty items
        Main.Page<Main.Record> invalidPage1 = store.list("", -1, 1);
        assertEquals(1, invalidPage1.getTotal());
        assertEquals(0, invalidPage1.getItems().size());

        Main.Page<Main.Record> invalidPage2 = store.list("", 0, -1);
        assertEquals(1, invalidPage2.getTotal());
        assertEquals(0, invalidPage2.getItems().size());

        // List records with valid range
        Main.Page<Main.Record> validRangePage = store.list("", 0, 1);
        assertEquals(1, validRangePage.getTotal());
        assertEquals(1, validRangePage.getItems().size());

        // Validate audit events in the correct order and with correct types
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        Main.AuditEvent auditCreate1 = audits.get(0);
        assertEquals(1L, auditCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(record1.getId(), auditCreate1.getRecordId());
        assertEquals("CODE1", auditCreate1.getCode());
        assertEquals("Name1", auditCreate1.getName());

        Main.AuditEvent auditCreate2 = audits.get(1);
        assertEquals(2L, auditCreate2.getSeq());
        assertEquals(Main.EventType.CREATE, auditCreate2.getType());
        assertEquals(record2.getId(), auditCreate2.getRecordId());
        assertEquals("code2", auditCreate2.getCode());
        assertEquals("Name2", auditCreate2.getName());

        Main.AuditEvent auditDelete = audits.get(2);
        assertEquals(3L, auditDelete.getSeq());
        assertEquals(Main.EventType.DELETE, auditDelete.getType());
        assertEquals(record2.getId(), auditDelete.getRecordId());
        assertEquals("code2", auditDelete.getCode());
        assertEquals("Name2", auditDelete.getName());

        Main.AuditEvent auditUpdate = null;
        for (Main.AuditEvent event : audits) {
            if (event.getType() == Main.EventType.UPDATE) {
                auditUpdate = event;
                break;
            }
        }
        assertNotNull(auditUpdate);
        assertEquals(2L, auditUpdate.getRecordId());
        assertEquals(record1.getId(), auditUpdate.getRecordId());
        assertEquals("CODE1", auditUpdate.getCode());
        assertEquals("UpdatedName1", auditUpdate.getName());
    }
}