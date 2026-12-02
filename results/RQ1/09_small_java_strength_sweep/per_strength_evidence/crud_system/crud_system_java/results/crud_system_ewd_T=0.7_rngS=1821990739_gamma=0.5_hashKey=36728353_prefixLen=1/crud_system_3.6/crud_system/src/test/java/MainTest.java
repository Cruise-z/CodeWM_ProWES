import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Store store;

    @BeforeEach
    public void setUp() {
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        Main.main(new String[]{});

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
        System.setOut(System.out);
    }

    @Test
    public void test_duplicate_rejection() {
        // First creation should succeed
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());

        // Second creation with the same normalized code should fail
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());

        // Validate the record was not created
        Main.Result<Main.Record> readResult = store.readByCode("abc");
        assertFalse(readResult.isOk());
        assertEquals("not_found", readResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("code1", "Name1");
        assertTrue(createResult1.isOk());
        long id1 = createResult1.getValue().getId();

        Main.Result<Main.Record> createResult2 = store.create("code2", "Name2");
        assertTrue(createResult2.isOk());
        long id2 = createResult2.getValue().getId();

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "UpdatedName1");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedName1", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());

        // Validate reads reflect state
        Main.Result<Main.Record> readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertEquals("code1", readByIdResult.getValue().getCode());
        assertEquals("UpdatedName1", readByIdResult.getValue().getName());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("code2");
        assertFalse(readByCodeResult.isOk());
        assertEquals("not_found", readByCodeResult.getError());

        // Validate list operation
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertEquals("code1", items.get(0).getCode());
        assertEquals("UpdatedName1", items.get(0).getName());

        // Validate audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(id1, auditEvents.get(0).getRecordId());
        assertEquals("code1", auditEvents.get(0).getCode());
        assertEquals("Name1", auditEvents.get(0).getName());

        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(1).getType());
        assertEquals(id1, auditEvents.get(1).getRecordId());
        assertEquals("code1", auditEvents.get(1).getCode());
        assertEquals("UpdatedName1", auditEvents.get(1).getName());

        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(2).getType());
        assertEquals(id2, auditEvents.get(2).getRecordId());
        assertEquals("code2", auditEvents.get(2).getCode());
        assertEquals("Name2", auditEvents.get(2).getName());
    }
}