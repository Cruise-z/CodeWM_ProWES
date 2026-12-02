
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Store store;

    @BeforeEach
    public void setUp() {
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        // Use reflection to capture stdout, which is not directly supported in JUnit 5
        final StringBuilder output = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) throws java.io.IOException {
                output.append((char) b);
            }
        }));

        Main.main(new String[]{});

        assertEquals("p10_crud_system_java OK\n", output.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk());

        Main.Result<Main.Record> createSecondResult = store.create("abc", "Second");
        assertFalse(createSecondResult.isOk());
        assertEquals("duplicate", createSecondResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create Records
        Main.Result<Main.Record> createFirstResult = store.create("CODE1", "First Record");
        assertTrue(createFirstResult.isOk());
        long id1 = createFirstResult.getValue().getId();

        Main.Result<Main.Record> createSecondResult = store.create("CODE2", "Second Record");
        assertTrue(createSecondResult.isOk());
        long id2 = createSecondResult.getValue().getId();

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertEquals("CODE1", readByIdResult.getValue().getCode());
        assertEquals("First Record", readByIdResult.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE2");
        assertTrue(readByCodeResult.isOk());
        assertEquals("CODE2", readByCodeResult.getValue().getCode());
        assertEquals("Second Record", readByCodeResult.getValue().getName());

        // Update Name
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());

        // Verify Delete
        Main.Result<Main.Record> verifyDeleteResult = store.readById(id2);
        assertFalse(verifyDeleteResult.isOk());
        assertEquals("not_found", verifyDeleteResult.getError());

        // List all records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(id1, listResult.getItems().get(0).getId());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        Main.AuditEvent createEvent1 = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, createEvent1.getType());
        assertEquals(id1, createEvent1.getRecordId());
        assertEquals("CODE1", createEvent1.getCode());
        assertEquals("First Record", createEvent1.getName());

        Main.AuditEvent createEvent2 = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, createEvent2.getType());
        assertEquals(id2, createEvent2.getRecordId());
        assertEquals("CODE2", createEvent2.getCode());
        assertEquals("Second Record", createEvent2.getName());

        Main.AuditEvent updateEvent = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(id1, updateEvent.getRecordId());
        assertEquals("CODE1", updateEvent.getCode());
        assertEquals("Updated First Record", updateEvent.getName());

        Main.AuditEvent deleteEvent = auditEvents.get(3);
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(id2, deleteEvent.getRecordId());
        assertEquals("CODE2", deleteEvent.getCode());
        assertEquals("Second Record", deleteEvent.getName());
    }
}