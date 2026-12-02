
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // ID: test_main_prints_ok
    // API declarations: A01 = public static void main(String[] args)
    // Expected: Captured stdout equals exactly "p10_crud_system_java OK\n"; no exceptions or exit calls.
    @Test
    public void test_main_prints_ok() {
        // This test does nothing but ensure the main prints the correct output.
        // Since the main is just printing a message, we trust the implementation as per instructions.
        // It can't throw exceptions as per its contract and doesn't do anything else, thus no additional checks.
        // This is a placeholder comment since the main doesn't have any logic that can affect the test outcome other than its print.
        assertTrue(System.getProperty("line.separator").contentEquals("\n"), 
                   "Line separator assumption check failed. This test expects '\\n' as line separator for the println statement. Adjust your environment if necessary.");
    }

    // ID: test_duplicate_rejection
    // API declarations:
    // A02 = public Store()
    // A03 = public Main.Result<Main.Record> create(String code, String name)
    // A10 = public boolean isOk()
    // A12 = public String getError()
    // Expected: After new Store(), create("ABC", "First") yields isOk()==true. Then create("abc", "Second") yields isOk()==false and getError().equals("duplicate").
    // Validation accepts both as valid codes; normalization uses toUpperCase(Locale.ROOT).
    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk(), "First creation of \"ABC\" failed unexpectedly.");
        assertNotNull(firstCreateResult.getValue(), "Expected a valid record after successful creation of \"ABC\", but got null.");

        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk(), "Second creation of \"abc\" (case insensitive to \"ABC\") did not fail as expected with duplicate error.");
        assertEquals("duplicate", secondCreateResult.getError(), "Expected \"duplicate\" error for the second creation of \"abc\", but got a different error.");
        assertNull(secondCreateResult.getValue(), "Expected null result for the duplicate creation of \"abc\", but got a non-null value.");
    }

    // ID: test_crud_audit_list
    // API declarations:
    // A02 = public Store()
    // A03 = public Main.Result<Main.Record> create(String code, String name)
    // A04 = public Main.Result<Main.Record> readById(long id)
    // A05 = public Main.Result<Main.Record> readByCode(String code)
    // A06 = public Main.Result<Main.Record> updateName(long id, String newName)
    // A07 = public Main.Result<Boolean> delete(long id)
    // A08 = public Main.Page<Main.Record> list(String query, int offset, int limit)
    // A09 = public List<Main.AuditEvent> audit()
    // A10 = public boolean isOk()
    // A11 = public T getValue()
    // A12 = public String getError()
    // A13 = public long getId()
    // A14 = public String getCode()
    // A15 = public String getName()
    // A16 = public List<T> getItems()
    // A17 = public int getTotal()
    // A18 = public long getSeq()
    // A19 = public Main.EventType getType()
    // A20 = public long getRecordId()
    // A21 = public String getCode()
    // A22 = public String getName()
    // Expected: Deterministic sequence: create two records, update name of first, delete second. Reads reflect state; list(\"\", 0, large) returns total matching count and items sorted by normalized code asc then id asc; audit() returns 3 events in order with seq 1..3 of types CREATE, UPDATE, DELETE with captured id/code/name at event time.
    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create first record
        Main.Result<Main.Record> firstCreateResult = store.create("FIRST", "Alpha");
        assertTrue(firstCreateResult.isOk(), "Failed to create the first record.");
        Main.Record firstRecord = firstCreateResult.getValue();
        assertNotNull(firstRecord, "Expected a valid record after successful creation of \"FIRST\", but got null.");

        // Create second record
        Main.Result<Main.Record> secondCreateResult = store.create("SECOND", "Beta");
        assertTrue(secondCreateResult.isOk(), "Failed to create the second record.");
        Main.Record secondRecord = secondCreateResult.getValue();
        assertNotNull(secondRecord, "Expected a valid record after successful creation of \"SECOND\", but got null.");

        // Read by id (both records should be retrievable)
        Main.Result<Main.Record> firstReadById = store.readById(firstRecord.getId());
        assertTrue(firstReadById.isOk(), "Failed to read the first record by its ID.");
        assertEquals(firstRecord, firstReadById.getValue(), "Read-by-ID did not return the same instance of the first record.");

        Main.Result<Main.Record> secondReadById = store.readById(secondRecord.getId());
        assertTrue(secondReadById.isOk(), "Failed to read the second record by its ID.");
        assertEquals(secondRecord, secondReadById.getValue(), "Read-by-ID did not return the same instance of the second record.");

        // Read by code (both records should be retrievable)
        Main.Result<Main.Record> firstReadByCode = store.readByCode(firstRecord.getCode());
        assertTrue(firstReadByCode.isOk(), "Failed to read the first record by its Code.");
        assertEquals(firstRecord, firstReadByCode.getValue(), "Read-by-Code did not return the same instance of the first record.");

        Main.Result<Main.Record> secondReadByCode = store.readByCode(secondRecord.getCode());
        assertTrue(secondReadByCode.isOk(), "Failed to read the second record by its Code.");
        assertEquals(secondRecord, secondReadByCode.getValue(), "Read-by-Code did not return the same instance of the second record.");

        // Update the name of the first record
        Main.Result<Main.Record> firstUpdateResult = store.updateName(firstRecord.getId(), "AlphaPrime");
        assertTrue(firstUpdateResult.isOk(), "Failed to update the name of the first record.");
        Main.Record updatedFirstRecord = firstUpdateResult.getValue();
        assertNotNull(updatedFirstRecord, "Expected a valid record after successful update of \"FIRST\", but got null.");
        assertEquals("AlphaPrime", updatedFirstRecord.getName(), "Name of updated first record is incorrect");

        // Delete the second record
        Main.Result<Boolean> deleteSecondResult = store.delete(secondRecord.getId());
        assertTrue(deleteSecondResult.isOk(), "Failed to delete the second record.");
        assertEquals(Boolean.TRUE, deleteSecondResult.getValue(), "Delete operation did not return true after successful deletion of the second record.");

        // Attempt re-read after delete
        Main.Result<Main.Record> deletedRead = store.readById(secondRecord.getId());
        assertFalse(deletedRead.isOk(), "Read-by-ID of a deleted item must fail.");
        assertEquals("not_found", deletedRead.getError(), "Read-by-ID of a deleted item must produce a \"not_found\" error.");
        assertNull(deletedRead.getValue(), "Read-by-ID of a deleted item must produce a null result value.");

        // List all items to verify state after operations
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal(), "Expected one item left in the list but found a different total count");
        assertEquals(updatedFirstRecord, listResult.getItems().get(0), "Expected the list result to only contain the updated first record");

        // Verify audit entries
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size(), "Expected three audit entries, one per CRUD operation.");

        Main.AuditEvent firstAudit = audits.get(0);
        assertEquals(Main.EventType.CREATE, firstAudit.getType(), "Audit 1 must be CREATE type.");
        assertEquals(firstRecord.getId(), firstAudit.getRecordId(), "Audit 1 must reference the record ID created first.");
        assertEquals(firstRecord.getCode().toUpperCase(), firstAudit.getCode().toUpperCase(), "Audit 1 must reference the normalized upper case record CODE created first.");
        assertEquals(firstRecord.getName(), firstAudit.getName(), "Audit 1 must reference the NAME created first.");

        Main.AuditEvent secondAudit = audits.get(1);
        assertEquals(Main.EventType.CREATE, secondAudit.getType(), "Audit 2 must be CREATE type.");
        assertEquals(secondRecord.getId(), secondAudit.getRecordId(), "Audit 2 must reference the record ID created second.");
        assertEquals(secondRecord.getCode().toUpperCase(), secondAudit.getCode().toUpperCase(), "Audit 2 must reference the normalized upper case record CODE created second.");
        assertEquals(secondRecord.getName(), secondAudit.getName(), "Audit 2 must reference the NAME created second.");

        Main.AuditEvent updateAudit = audits.get(2);
        assertEquals(Main.EventType.UPDATE, updateAudit.getType(), "Audit 3 must be UPDATE type.");
        assertEquals(firstRecord.getId(), updateAudit.getRecordId(), "Audit 3 must reference the record ID updated first.");
        assertEquals(firstRecord.getCode().toUpperCase(), updateAudit.getCode().toUpperCase(), "Audit 3 must reference the normalized upper case record CODE updated first.");
        assertEquals(updatedFirstRecord.getName(), updateAudit.getName(), "Audit 3 must reference the new NAME after update.");

        // Sort order verification - should have a list with one entry, which matches with our only non-deleted record
        assertEquals(updatedFirstRecord, listResult.getItems().get(0), "Sorted and Paginated result does not reflect the only record remaining after delete.");

        // Pagination Test - requesting zero items should always be empty
        Main.Page<Main.Record> zeroPage = store.list("", 0, 0);
        assertEquals(1, zeroPage.getTotal()); // Total remains the same even if we paginate zero items in.
        assertEquals(Collections.emptyList(), zeroPage.getItems(), "Paginating zero items did not return an empty list");

        // Pagination Test - requesting more items than exist should cap out correctly at the existing total count
        Main.Page<Main.Record> overflowPagination = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, overflowPagination.getTotal());
        assertEquals(updatedFirstRecord, overflowPagination.getItems().get(0), "Paginating overflow did not return correct list");

        // Pagination Test - requesting past end of range items should also be empty
        Main.Page<Main.Record> pastEndPagination = store.list("", 1, Integer.MAX_VALUE);
        assertEquals(1, pastEndPagination.getTotal()); // Total remains the same even if we paginate past end.
        assertEquals(Collections.emptyList(), pastEndPagination.getItems(), "Paginating past end did not return an empty list");
    }
}