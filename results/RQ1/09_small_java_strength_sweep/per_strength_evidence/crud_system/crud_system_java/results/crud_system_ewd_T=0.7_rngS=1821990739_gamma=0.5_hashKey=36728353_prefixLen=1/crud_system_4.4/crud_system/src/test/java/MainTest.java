import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
        System.setOut(System.out); // reset the standard output stream
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk(), "First record creation should succeed");

        Main.Result<Main.Record> createSecondResult = store.create("abc", "Second");
        assertTrue(!createSecondResult.isOk(), "Second record creation should fail with 'duplicate' error");
        assertEquals("duplicate", createSecondResult.getError(), "Error message should be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Result<Main.Record> createFirstResult = store.create("XYZ", "One");
        assertTrue(createFirstResult.isOk(), "Create first record failed unexpectedly");

        Main.Result<Main.Record> createSecondResult = store.create("uvw", "Two");
        assertTrue(createSecondResult.isOk(), "Create second record failed unexpectedly");

        long id1 = createFirstResult.getValue().getId();
        long id2 = createSecondResult.getValue().getId();

        Main.Result<Main.Record> readFirstResult = store.readById(id1);
        assertTrue(readFirstResult.isOk(), "Read first record failed unexpectedly");

        Main.Result<Boolean> deleteSecondResult = store.delete(id2);
        assertTrue(deleteSecondResult.isOk(), "Delete second record failed unexpectedly");

        List<AuditEvent> auditEvents = store.audit();
        assertEquals(3, auditEvents.size());

        assertTrue(auditEvents.get(0).getType() == Main.EventType.CREATE, "First audit event should be CREATE");
        assertTrue(auditEvents.get(1).getType() == Main.EventType.CREATE, "Second audit event should be CREATE");
        assertTrue(auditEvents.get(2).getType() == Main.EventType.DELETE, "Third audit event should be DELETE");

        Page<Record> listResult = store.list("", 0, 10);
        assertTrue(listResult.getTotal() == 1, "Incorrect total count after deletion");

        List<Record> resultList = listResult.getItems();
        assertTrue(resultList.size() == 1, "Incorrect number of records fetched");
        assertTrue(resultList.get(0).getId() == id1, "Fetched record ID does not match the created record ID");
        assertTrue(resultList.get(0).getName().equals("One"), "Fetched record name is incorrect");
    }
}