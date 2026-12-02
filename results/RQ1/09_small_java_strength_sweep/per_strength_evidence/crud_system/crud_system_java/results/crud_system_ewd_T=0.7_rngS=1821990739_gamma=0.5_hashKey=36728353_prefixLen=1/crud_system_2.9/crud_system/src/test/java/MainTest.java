import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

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
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(outContent));
            Main.main(new String[]{});
            assertEquals("p10_crud_system_java OK\n", outContent.toString());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        // Create the first record with code "ABC"
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertEquals("ABC", result1.getValue().getCode());
        assertEquals("First", result1.getValue().getName());

        // Try to create a second record with the duplicate code "abc"
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create the first record with code "ABC"
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        long id1 = createResult1.getValue().getId();

        // Create the second record with code "DEF"
        Main.Result<Main.Record> createResult2 = store.create("DEF", "Second");
        assertTrue(createResult2.isOk());
        long id2 = createResult2.getValue().getId();

        // Update the name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "UpdatedFirst");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedFirst", updateResult.getValue().getName());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Verify the audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1L, event1.getSeq());
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertEquals(id1, event1.getRecordId());
        assertEquals("ABC", event1.getCode());
        assertEquals("First", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2L, event2.getSeq());
        assertEquals(Main.EventType.UPDATE, event2.getType());
        assertEquals(id1, event2.getRecordId());
        assertEquals("ABC", event2.getCode());
        assertEquals("UpdatedFirst", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq());
        assertEquals(Main.EventType.DELETE, event3.getType());
        assertEquals(id2, event3.getRecordId());
        assertEquals("DEF", event3.getCode());
        assertEquals("Second", event3.getName());

        // Perform list operations
        Main.Page<Main.Record> listResult1 = store.list("", 0, 5);
        assertEquals(1, listResult1.getTotal());
        assertEquals(1, listResult1.getItems().size());
        assertEquals("ABC", listResult1.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", listResult1.getItems().get(0).getName());

        Main.Page<Main.Record> listResult2 = store.list("first", 0, 5);
        assertEquals(1, listResult2.getTotal());
        assertEquals(1, listResult2.getItems().size());
        assertEquals("ABC", listResult2.getItems().get(0).getCode());
        assertEquals("UpdatedFirst", listResult2.getItems().get(0).getName());

        Main.Page<Main.Record> listResult3 = store.list("xyz", 0, 5);
        assertEquals(0, listResult3.getTotal());
        assertEquals(0, listResult3.getItems().size());

        Main.Page<Main.Record> listResult4 = store.list("", 0, 0);
        assertEquals(1, listResult4.getTotal());
        assertEquals(0, listResult4.getItems().size());

        Main.Page<Main.Record> listResult5 = store.list("", 5, 5);
        assertEquals(1, listResult5.getTotal());
        assertEquals(0, listResult5.getItems().size());

        Main.Page<Main.Record> listResult6 = store.list("", 0, 1);
        assertEquals(1, listResult6.getTotal());
        assertEquals(1, listResult6.getItems().size());

        Main.Page<Main.Record> listResult7 = store.list("", 1, 1);
        assertEquals(1, listResult7.getTotal());
        assertEquals(0, listResult7.getItems().size());
    }
}