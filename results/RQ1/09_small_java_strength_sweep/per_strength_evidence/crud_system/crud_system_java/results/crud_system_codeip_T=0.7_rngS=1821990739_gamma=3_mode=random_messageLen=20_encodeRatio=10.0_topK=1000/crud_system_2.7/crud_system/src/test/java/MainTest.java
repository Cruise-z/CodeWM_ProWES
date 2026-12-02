import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect System.out to capture output
        final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        final PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(outContent));

            Main.main(new String[]{});

            assertEquals("p10_crud_system_java OK\n", outContent.toString());
        } finally {
            // Restore System.out to its original stream
            System.setOut(originalOut);
        }
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        // Create first record with code "ABC"
        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());

        // Attempt to create second record with duplicate code "abc"
        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record with code "CODE1" and name "Name1"
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        // Create second record with code "CODE2" and name "Name2"
        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "NewName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        // Verify audit log
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());
        assertEquals(Main.EventType.CREATE, audits.get(0).getType());
        assertEquals(record1.getId(), audits.get(0).getRecordId());
        assertEquals("CODE1", audits.get(0).getCode());
        assertEquals("Name1", audits.get(0).getName());

        assertEquals(Main.EventType.UPDATE, audits.get(1).getType());
        assertEquals(updatedRecord1.getId(), audits.get(1).getRecordId());
        assertEquals("CODE1", audits.get(1).getCode());
        assertEquals("NewName1", audits.get(1).getName());

        assertEquals(Main.EventType.DELETE, audits.get(2).getType());
        assertEquals(record2.getId(), audits.get(2).getRecordId());
        assertEquals("CODE2", audits.get(2).getCode());
        assertEquals("Name2", audits.get(2).getName());

        // Verify list functionality with query ""
        Main.Page<Main.Record> pageResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, pageResult.getTotal());
        assertEquals("NewName1", pageResult.getItems().get(0).getName());

        // Verify list functionality with query "Name"
        Main.Page<Main.Record> pageResultWithQuery = store.list("Name", 0, Integer.MAX_VALUE);
        assertEquals(1, pageResultWithQuery.getTotal());
        assertEquals("NewName1", pageResultWithQuery.getItems().get(0).getName());

        // Verify list pagination
        Main.Page<Main.Record> pageResultPaginated = store.list("", 0, 1);
        assertEquals(1, pageResultPaginated.getTotal());
        assertEquals(1, pageResultPaginated.getItems().size());
        assertEquals("NewName1", pageResultPaginated.getItems().get(0).getName());

        // Verify list pagination with out-of-range offset/limit
        Main.Page<Main.Record> pageResultOutOfRange = store.list("", 1, Integer.MAX_VALUE);
        assertEquals(1, pageResultOutOfRange.getTotal());
        assertEquals(0, pageResultOutOfRange.getItems().size());
    }
}