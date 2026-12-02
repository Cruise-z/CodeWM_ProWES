import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        // Redirect System.out to capture output
        final java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        final java.io.PrintStream originalOut = System.out;
        try {
            System.setOut(new java.io.PrintStream(outContent));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", outContent.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());
        assertNotNull(firstCreateResult.getValue());

        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "Name1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Name2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord1 = updateResult.getValue();
        assertEquals("UpdatedName1", updatedRecord1.getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Read the updated first record by id
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        Main.Record readRecord1 = readByIdResult.getValue();
        assertEquals("UpdatedName1", readRecord1.getName());

        // Read the deleted second record by id
        Main.Result<Main.Record> readByIdDeletedResult = store.readById(record2.getId());
        assertFalse(readByIdDeletedResult.isOk());
        assertEquals("not_found", readByIdDeletedResult.getError());

        // Read the second record by code
        Main.Result<Main.Record> readByCodeDeletedResult = store.readByCode("CODE2");
        assertFalse(readByCodeDeletedResult.isOk());
        assertEquals("not_found", readByCodeDeletedResult.getError());

        // List all records with pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("UpdatedName1", listResult.getItems().get(0).getName());

        // List all audit events
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());
        assertEquals(Main.EventType.CREATE, audits.get(0).getType());
        assertEquals(record1.getId(), audits.get(0).getRecordId());
        assertEquals("CODE1", audits.get(0).getCode());
        assertEquals("Name1", audits.get(0).getName());

        assertEquals(Main.EventType.CREATE, audits.get(1).getType());
        assertEquals(record2.getId(), audits.get(1).getRecordId());
        assertEquals("CODE2", audits.get(1).getCode());
        assertEquals("Name2", audits.get(1).getName());

        assertEquals(Main.EventType.UPDATE, audits.get(2).getType());
        assertEquals(record1.getId(), audits.get(2).getRecordId());
        assertEquals("CODE1", audits.get(2).getCode());
        assertEquals("UpdatedName1", audits.get(2).getName());
    }
}