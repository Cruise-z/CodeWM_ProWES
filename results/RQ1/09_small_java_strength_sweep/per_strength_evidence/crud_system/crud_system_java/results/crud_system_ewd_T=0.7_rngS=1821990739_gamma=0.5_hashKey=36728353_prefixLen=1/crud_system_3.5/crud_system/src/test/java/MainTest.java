import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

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
    }

    @Test
    public void test_crud_audit_list() {
        // Create two records
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "One");
        assertTrue(createResult1.isOk());
        long id1 = createResult1.getValue().getId();

        Main.Result<Main.Record> createResult2 = store.create("uvw", "Two");
        assertTrue(createResult2.isOk());
        long id2 = createResult2.getValue().getId();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Uno");
        assertTrue(updateResult.isOk());
        assertEquals("Uno", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());

        // Verify audit events in correct order
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent eventCreate1 = auditEvents.get(0);
        assertEquals(1L, eventCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, eventCreate1.getType());
        assertEquals(id1, eventCreate1.getRecordId());
        assertEquals("XYZ", eventCreate1.getCode());
        assertEquals("One", eventCreate1.getName());

        Main.AuditEvent eventUpdate1 = auditEvents.get(1);
        assertEquals(2L, eventUpdate1.getSeq());
        assertEquals(Main.EventType.UPDATE, eventUpdate1.getType());
        assertEquals(id1, eventUpdate1.getRecordId());
        assertEquals("XYZ", eventUpdate1.getCode());
        assertEquals("Uno", eventUpdate1.getName());

        Main.AuditEvent eventDelete1 = auditEvents.get(2);
        assertEquals(3L, eventDelete1.getSeq());
        assertEquals(Main.EventType.DELETE, eventDelete1.getType());
        assertEquals(id2, eventDelete1.getRecordId());
        assertEquals("uvw", eventDelete1.getCode());
        assertEquals("Two", eventDelete1.getName());

        // Verify listing functionality with filtering and pagination
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        List<Main.Record> items = listResult.getItems();
        assertEquals(1, listResult.getTotal());
        assertEquals(1, items.size());

        List<String> itemNames = items.stream().map(Main.Record::getName).collect(Collectors.toList());
        assertTrue(itemNames.contains("Uno"));
        assertFalse(itemNames.contains("Two"));
    }
}