import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    private final PrintStream standardOut = System.out;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    private final PrintStream printStream = new PrintStream(outputStreamCaptor);
    private Main.Store store;

    @BeforeEach
    public void setUp() {
        System.setOut(printStream);
        store = new Main.Store();
    }

    @AfterEach
    public void tearDown() {
        System.setOut(standardOut);
    }

    @Test
    public void test_main_prints_ok() {
        Main.main(new String[] {});
        assertEquals("p10_crud_system_java OK\n", outputStreamCaptor.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> create1 = store.create("ABC", "First");
        assertTrue(create1.isOk());

        Main.Result<Main.Record> create2 = store.create("abc", "Second");
        assertTrue(!create2.isOk());
        assertEquals("duplicate", create2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create Records
        Main.Result<Main.Record> create1 = store.create("Code1", "NameOne");
        assertTrue(create1.isOk());
        Main.Record record1 = create1.getValue();

        Main.Result<Main.Record> create2 = store.create("Code2", "NameTwo");
        assertTrue(create2.isOk());
        Main.Record record2 = create2.getValue();

        // Read by ID and Code
        Main.Result<Main.Record> readById = store.readById(record1.getId());
        assertTrue(readById.isOk());
        assertEquals(record1, readById.getValue());

        Main.Result<Main.Record> readByCode = store.readByCode("Code1");
        assertTrue(readByCode.isOk());
        assertEquals(record1, readByCode.getValue());

        // Update Name
        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedNameOne");
        assertTrue(updateResult.isOk());
        assertEquals("UpdatedNameOne", updateResult.getValue().getName());
        assertEquals(record1.getId(), updateResult.getValue().getId());

        // Delete a Record
        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());
        assertTrue(store.readById(record2.getId()).getError().equals("not_found"));

        // List Records
        Main.Page<Main.Record> listResult = store.list("Name", 0, 20);
        assertEquals(2, listResult.getTotal());
        assertEquals(record1.getId(), listResult.getItems().get(0).getId());
        assertEquals(record1.getName(), listResult.getItems().get(0).getName());
        assertEquals(record1.getId(), listResult.getItems().get(0).getId());

        // Audit Logs
        Main.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals(record1.getCode(), auditEvents.get(0).getCode());
        assertEquals(record1.getName(), auditEvents.get(0).getName());
        assertEquals(1, auditEvents.get(0).getSeq());

        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(record2.getId(), auditEvents.get(1).getRecordId());
        assertEquals(record2.getCode(), auditEvents.get(1).getCode());
        assertEquals(record2.getName(), auditEvents.get(1).getName());
        assertEquals(2, auditEvents.get(1).getSeq());

        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(record1.getId(), auditEvents.get(2).getRecordId());
        assertEquals(record1.getCode(), auditEvents.get(2).getCode());
        assertEquals(updateResult.getValue().getName(), auditEvents.get(2).getName());
        assertEquals(3, auditEvents.get(2).getSeq());

        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(record2.getId(), auditEvents.get(3).getRecordId());
        assertEquals(record2.getCode(), auditEvents.get(3).getCode());
        assertEquals(record2.getName(), auditEvents.get(3).getName());
        assertEquals(4, auditEvents.get(3).getSeq());
    }
}