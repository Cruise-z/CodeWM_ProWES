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
        assertEquals(false, create2.isOk());
        assertEquals("duplicate", create2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Result<Main.Record> create1 = store.create("CODE1", "Name1");
        assertTrue(create1.isOk());
        Main.Record record1 = create1.getValue();

        Main.Result<Main.Record> create2 = store.create("CODE2", "Name2");
        assertTrue(create2.isOk());
        Main.Record record2 = create2.getValue();

        Main.Result<Main.Record> read1ById = store.readById(record1.getId());
        assertTrue(read1ById.isOk());
        assertEquals(record1, read1ById.getValue());

        Main.Result<Main.Record> read1ByCode = store.readByCode("CODE1");
        assertTrue(read1ByCode.isOk());
        assertEquals(record1, read1ByCode.getValue());

        Main.Result<Main.Record> read2ById = store.readById(record2.getId());
        assertTrue(read2ById.isOk());
        assertEquals(record2, read2ById.getValue());

        Main.Result<Main.Record> read2ByCode = store.readByCode("CODE2");
        assertTrue(read2ByCode.isOk());
        assertEquals(record2, read2ByCode.getValue());

        Main.Result<Main.Record> update1 = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(update1.isOk());
        Main.Record updatedRecord1 = update1.getValue();

        Main.Result<Boolean> delete2 = store.delete(record2.getId());
        assertTrue(delete2.isOk());

        Main.Page<Main.Record> listPage = store.list("", 0, 20);
        assertEquals(2, listPage.getTotal());
        assertEquals(updatedRecord1, listPage.getItems().get(0));

        Main.List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(record1.getId(), auditEvents.get(0).getRecordId());
        assertEquals("CODE1", auditEvents.get(0).getCode());
        assertEquals("Name1", auditEvents.get(0).getName());

        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(record2.getId(), auditEvents.get(1).getRecordId());
        assertEquals("CODE2", auditEvents.get(1).getCode());
        assertEquals("Name2", auditEvents.get(1).getName());

        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(record1.getId(), auditEvents.get(2).getRecordId());
        assertEquals("CODE1", auditEvents.get(2).getCode());
        assertEquals("UpdatedName1", auditEvents.get(2).getName());

        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(record2.getId(), auditEvents.get(3).getRecordId());
        assertEquals("CODE2", auditEvents.get(3).getCode());
        assertEquals("Name2", auditEvents.get(3).getName());
    }
}