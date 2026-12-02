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
        assertFalse(store.readByCode("abc").isOk());
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Initial");
        assertTrue(createResult1.isOk());
        long id1 = createResult1.getValue().getId();

        Main.Result<Main.Record> createResult2 = store.create("LMN", "Another");
        assertTrue(createResult2.isOk());
        long id2 = createResult2.getValue().getId();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated");
        assertTrue(updateResult.isOk());
        assertEquals("Updated", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Validate reads reflect state
        assertTrue(store.readById(id1).isOk());
        assertFalse(store.readById(id2).isOk());

        // Validate list behavior with query and pagination
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());

        List<Main.Record> items = listResult.getItems();
        assertEquals(1, items.size());
        assertTrue(store.readByCode("XYZ").isOk());

        // Validate audit order
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        // First event is CREATE of id1
        assertTrue(auditEvents.get(0).getType() == Main.EventType.CREATE);
        assertEquals(1L, auditEvents.get(0).getSeq());
        assertEquals(1L, auditEvents.get(0).getRecordId());
        assertEquals("XYZ", auditEvents.get(0).getCode());
        assertEquals("Initial", auditEvents.get(0).getName());

        // Second event is UPDATE of id1
        assertTrue(auditEvents.get(1).getType() == Main.EventType.UPDATE);
        assertEquals(2L, auditEvents.get(1).getSeq());
        assertEquals(1L, auditEvents.get(1).getRecordId());
        assertEquals("XYZ", auditEvents.get(1).getCode());
        assertEquals("Updated", auditEvents.get(1).getName());

        // Third event is DELETE of id2
        assertTrue(auditEvents.get(2).getType() == Main.EventType.DELETE);
        assertEquals(3L, auditEvents.get(2).getSeq());
        assertEquals(2L, auditEvents.get(2).getRecordId());
        assertEquals("LMN", auditEvents.get(2).getCode());
        assertEquals("Another", auditEvents.get(2).getName());
    }
}