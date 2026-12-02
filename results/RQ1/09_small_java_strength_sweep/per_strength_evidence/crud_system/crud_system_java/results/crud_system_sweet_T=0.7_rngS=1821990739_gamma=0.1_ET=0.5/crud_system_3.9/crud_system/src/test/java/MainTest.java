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
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());

        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create Records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        assertTrue(createResult1.isOk());
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        assertTrue(createResult2.isOk());
        Main.Record record2 = createResult2.getValue();

        // Read by ID
        Main.Result<Main.Record> readByIdResult1 = store.readById(record1.getId());
        assertTrue(readByIdResult1.isOk());
        assertEquals("First Record", readByIdResult1.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("CODE2");
        assertTrue(readByCodeResult2.isOk());
        assertEquals("Second Record", readByCodeResult2.getValue().getName());

        // Update Name
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(deleteResult.getValue());

        // Verify list
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Verify audit
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("First Record", auditEvents.get(0).getName());

        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(record2.getId(), auditEvents.get(1).getRecordId());
        assertEquals("CODE2", auditEvents.get(1).getCode());
        assertEquals("Second Record", auditEvents.get(1).getName());

        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(record1.getId(), auditEvents.get(2).getRecordId());
        assertEquals("CODE1", auditEvents.get(2).getCode());
        assertEquals("Updated First Record", auditEvents.get(2).getName());

        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(record2.getId(), auditEvents.get(3).getRecordId());
        assertEquals("CODE2", auditEvents.get(3).getCode());
        assertEquals("Second Record", auditEvents.get(3).getName());
    }
}