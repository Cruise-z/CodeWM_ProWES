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
        assertEquals(null, create1.getError());

        Main.Result<Main.Record> create2 = store.create("abc", "Second");
        assertTrue(!create2.isOk());
        assertEquals("duplicate", create2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Create Records
        Main.Result<Main.Record> create1 = store.create("CODE001", "Name001");
        assertTrue(create1.isOk());
        Main.Record record1 = create1.getValue();

        Main.Result<Main.Record> create2 = store.create("CODE002", "Name002");
        assertTrue(create2.isOk());
        Main.Record record2 = create2.getValue();

        // Read by ID and Code
        Main.Result<Main.Record> readById1 = store.readById(record1.getId());
        assertTrue(readById1.isOk());
        assertEquals(record1, readById1.getValue());

        Main.Result<Main.Record> readByCode1 = store.readByCode("CODE001");
        assertTrue(readByCode1.isOk());
        assertEquals(record1, readByCode1.getValue());

        // Update Name
        Main.Result<Main.Record> update1 = store.updateName(record1.getId(), "UpdatedName001");
        assertTrue(update1.isOk());
        assertEquals("UpdatedName001", update1.getValue().getName());

        // Delete Record
        Main.Result<Boolean> delete2 = store.delete(record2.getId());
        assertTrue(delete2.isOk());
        assertEquals(Boolean.TRUE, delete2.getValue());

        // List Records
        Main.Page<Main.Record> listPage = store.list("", 0, 20);
        assertEquals(2, listPage.getTotal());
        assertEquals(record1, listPage.getItems().get(0));
        assertEquals(null, listPage.getItems().get(1).getCode()); // This should be an updated record, confirm it's the only one left after deletion

        // Audit Events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals("CODE001", auditEvents.get(0).getCode());
        assertEquals("Name001", auditEvents.get(0).getName());
        
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(record2.getId(), auditEvents.get(1).getRecordId());
        assertEquals("CODE002", auditEvents.get(1).getCode());
        assertEquals("Name002", auditEvents.get(1).getName());
        
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(record1.getId(), auditEvents.get(2).getRecordId());
        assertEquals("CODE001", auditEvents.get(2).getCode());
        assertEquals("UpdatedName001", auditEvents.get(2).getName());
        
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(record2.getId(), auditEvents.get(3).getRecordId());
        assertEquals("CODE002", auditEvents.get(3).getCode());
        assertEquals("Name002", auditEvents.get(3).getName());
    }
}