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
        System.setOut(new PrintStream(outContent));

        Main.main(new String[]{});

        assertEquals("p10_crud_system_java OK\n", outContent.toString());
        System.setOut(System.out);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk());

        Main.Result<Main.Record> createSecondResult = store.create("abc", "Second");
        assertFalse(createSecondResult.isOk());
        assertEquals("duplicate", createSecondResult.getError());

        assertTrue(store.readByCode("ABC").isOk());
        assertFalse(store.readByCode("abc").isOk()); // Case-insensitive duplicate check
    }

    @Test
    public void test_crud_audit_list() {
        Main.Result<Main.Record> createFirstResult = store.create("XYZ", "Third");
        assertTrue(createFirstResult.isOk());
        long id1 = createFirstResult.getValue().getId();

        Main.Result<Main.Record> createSecondResult = store.create("LMN", "Fourth");
        assertTrue(createSecondResult.isOk());
        long id2 = createSecondResult.getValue().getId();

        Main.Result<Main.Record> readFirstResult = store.readById(id1);
        assertTrue(readFirstResult.isOk());
        assertEquals("XYZ", readFirstResult.getValue().getCode());
        assertEquals("Third", readFirstResult.getValue().getName());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("LMN");
        assertTrue(readByCodeResult.isOk());
        assertEquals("LMN", readByCodeResult.getValue().getCode());
        assertEquals("Fourth", readByCodeResult.getValue().getName());

        Main.Result<Main.Record> updateFirstResult = store.updateName(id1, "Third Updated");
        assertTrue(updateFirstResult.isOk());
        readFirstResult = store.readById(id1);
        assertTrue(readFirstResult.isOk());
        assertEquals("XYZ", readFirstResult.getValue().getCode());
        assertEquals("Third Updated", readFirstResult.getValue().getName());

        Main.Result<Boolean> deleteSecondResult = store.delete(id2);
        assertTrue(deleteSecondResult.isOk());
        assertFalse(store.readById(id2).isOk());

        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        int index = 0;
        assertTrue(auditEvents.get(index++).getType() == Main.EventType.CREATE && "Third Updated".equals(auditEvents.get(index - 1).getName()));
        assertTrue(auditEvents.get(index++).getType() == Main.EventType.UPDATE && "Third Updated".equals(auditEvents.get(index - 1).getName()));
        assertTrue(auditEvents.get(index++).getType() == Main.EventType.DELETE);

        Main.Page<Main.Record> resultList = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, resultList.getTotal());
        assertTrue(resultList.getItems().size() == 1 && "Third Updated".equals(resultList.getItems().get(0).getName()));

        resultList = store.list("fourth", 0, Integer.MAX_VALUE);
        assertEquals(0, resultList.getTotal());

        resultList = store.list("TH", 0, Integer.MAX_VALUE);
        assertEquals(1, resultList.getTotal());
        assertTrue(resultList.getItems().size() == 1 && "Third Updated".equals(resultList.getItems().get(0).getName()));
    }
}