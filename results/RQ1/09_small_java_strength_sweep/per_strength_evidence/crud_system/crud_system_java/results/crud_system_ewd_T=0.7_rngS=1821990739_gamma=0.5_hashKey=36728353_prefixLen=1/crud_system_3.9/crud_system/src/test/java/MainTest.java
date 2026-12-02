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
        store.create("XYZ", "Third");
        store.create("LMN", "Fourth");

        // Update the name of the first record
        store.updateName(1L, "ModifiedThird");

        // Delete the second record
        store.delete(2L);

        // Validate reads
        Main.Result<Main.Record> readFirst = store.readById(1L);
        assertTrue(readFirst.isOk());
        assertEquals("XYZ", readFirst.getValue().getCode());
        assertEquals("ModifiedThird", readFirst.getValue().getName());

        assertFalse(store.readById(2L).isOk());

        // Validate list
        Main.Page<Main.Record> page = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, page.getTotal());

        List<Main.Record> items = page.getItems();
        assertTrue(items.size() == 1);
        assertTrue(items.get(0).getId() == 1L);
        assertTrue(items.get(0).getCode().equals("XYZ"));
        assertTrue(items.get(0).getName().equals("ModifiedThird"));

        // Validate audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertTrue(auditEvents.size() == 4);

        assertTrue(auditEvents.get(0).getSeq() == 1);
        assertTrue(auditEvents.get(0).getType() == Main.EventType.CREATE);
        assertTrue(auditEvents.get(0).getRecordId() == 1L);
        assertTrue(auditEvents.get(0).getCode().equals("XYZ"));
        assertTrue(auditEvents.get(0).getName().equals("Third"));

        assertTrue(auditEvents.get(1).getSeq() == 2);
        assertTrue(auditEvents.get(1).getType() == Main.EventType.CREATE);
        assertTrue(auditEvents.get(1).getRecordId() == 2L);
        assertTrue(auditEvents.get(1).getCode().equals("LMN"));
        assertTrue(auditEvents.get(1).getName().equals("Fourth"));

        assertTrue(auditEvents.get(2).getSeq() == 3);
        assertTrue(auditEvents.get(2).getType() == Main.EventType.UPDATE);
        assertTrue(auditEvents.get(2).getRecordId() == 1L);
        assertTrue(auditEvents.get(2).getCode().equals("XYZ"));
        assertTrue(auditEvents.get(2).getName().equals("ModifiedThird"));

        assertTrue(auditEvents.get(3).getSeq() == 4);
        assertTrue(auditEvents.get(3).getType() == Main.EventType.DELETE);
        assertTrue(auditEvents.get(3).getRecordId() == 2L);
        assertTrue(auditEvents.get(3).getCode().equals("LMN"));
        assertTrue(auditEvents.get(3).getName().equals("Fourth"));
    }
}