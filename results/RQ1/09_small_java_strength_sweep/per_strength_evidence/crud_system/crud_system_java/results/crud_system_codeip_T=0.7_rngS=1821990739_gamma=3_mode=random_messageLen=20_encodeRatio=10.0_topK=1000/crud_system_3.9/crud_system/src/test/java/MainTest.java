import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void test_main_prints_ok() {
        // Redirect System.out to capture output
        StringBuilder output = new StringBuilder();
        PrintStream originalOut = System.out;
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            PrintStream capture = new PrintStream(bos);
            System.setOut(capture);

            Main.main(new String[]{});

            output.append(bos.toString());
        } catch (Exception e) {
            fail("Exception occurred: " + e.getMessage());
        } finally {
            // Reset System.out
            System.setOut(originalOut);
        }

        assertEquals("p10_crud_system_java OK\n", output.toString());
    }

    @Test
    void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());
        assertNotNull(firstCreateResult.getValue());

        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create
        Main.Result<Main.Record> createResult1 = store.create("Code1", "Name1");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("Code2", "Name2");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Read by Id and Code
        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(record1, readByIdResult.getValue());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("Code1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(record1, readByCodeResult.getValue());

        // Update
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "NewName");
        assertTrue(updateResult.isOk());
        Main.Record updatedRecord = updateResult.getValue();
        assertEquals("NewName", updatedRecord.getName());

        // Delete
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // List
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedRecord, listResult.getItems().get(0));

        // Audit
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());

        // Check audit event order
        assertEquals("Code1", auditEvents.get(0).getCode());
        assertEquals("Code2", auditEvents.get(1).getCode());
        assertEquals("Code1", auditEvents.get(2).getCode());
        assertEquals("Code2", auditEvents.get(3).getCode());
    }
}