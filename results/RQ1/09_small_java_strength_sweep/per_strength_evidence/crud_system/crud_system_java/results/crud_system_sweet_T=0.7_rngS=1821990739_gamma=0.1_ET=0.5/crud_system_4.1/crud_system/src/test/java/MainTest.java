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
        Main.Record firstRecord = createFirstResult.getValue();

        Main.Result<Main.Record> createSecondResult = store.create("CODE2", "Second Record");
        assertTrue(createSecondResult.isOk());
        Main.Record secondRecord = createSecondResult.getValue();

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(firstRecord, readByIdResult.getValue());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(firstRecord, readByCodeResult.getValue());

        // Update Name
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertNotNull(updateResult.getValue());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        assertNotNull(deleteResult.getValue());
        assertTrue(deleteResult.getValue());

        // Verify list
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(firstRecord.getId(), listResult.getItems().get(0).getId());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Verify audit
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(firstRecord.getId(), auditEvents.get(0).getRecordId());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("First Record", auditEvents.get(0).getName());

        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(secondRecord.getId(), auditEvents.get(1).getRecordId());
        assertEquals("CODE2", auditEvents.get(1).getCode());
        assertEquals("Second Record", auditEvents.get(1).getName());

        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(firstRecord.getId(), auditEvents.get(2).getRecordId());
        assertEquals("CODE1", auditEvents.get(2).getCode());
        assertEquals("Updated First Record", auditEvents.get(2).getName());

        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(secondRecord.getId(), auditEvents.get(3).getRecordId());
        assertEquals("CODE2", auditEvents.get(3).getCode());
        assertEquals("Second Record", auditEvents.get(3).getName());
    }
}