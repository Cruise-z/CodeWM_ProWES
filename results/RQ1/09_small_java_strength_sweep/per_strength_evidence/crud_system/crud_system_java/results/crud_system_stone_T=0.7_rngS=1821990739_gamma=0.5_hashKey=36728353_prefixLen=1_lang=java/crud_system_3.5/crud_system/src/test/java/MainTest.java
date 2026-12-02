import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        StringBuilder capturedOutput = new StringBuilder();
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) throws java.io.IOException {
                capturedOutput.append((char) b);
            }
        }));

        Main.main(new String[]{});
        assertEquals("p10_crud_system_java OK\n", capturedOutput.toString());
        System.setOut(System.out); // reset the standard output
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk(), "First record creation should be successful");
        assertNotNull(result1.getValue(), "First record should have a value");
        assertEquals("ABC", result1.getValue().getCode());
        assertEquals("First", result1.getValue().getName());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk(), "Second record creation should fail");
        assertNull(result2.getValue(), "Second record should have no value");
        assertNotNull(result2.getError(), "Error message should be present");
        assertEquals("duplicate", result2.getError(), "Error message should be 'duplicate'");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Initial");
        assertTrue(createResult1.isOk(), "Create operation should be successful");
        Main.Record record1 = createResult1.getValue();

        Main.Result<Main.Record> createResult2 = store.create("LMN", "Another");
        assertTrue(createResult2.isOk(), "Create operation should be successful");
        Main.Record record2 = createResult2.getValue();

        Main.Result<Main.Record> readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk(), "Read by ID should be successful");
        assertEquals("XYZ", readByIdResult.getValue().getCode());
        assertEquals("Initial", readByIdResult.getValue().getName());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("LMN");
        assertTrue(readByCodeResult.isOk(), "Read by Code should be successful");
        assertEquals("LMN", readByCodeResult.getValue().getCode());
        assertEquals("Another", readByCodeResult.getValue().getName());

        Main.Result<Main.Record> updateResult = store.updateName(record1.getId(), "UpdatedInitial");
        assertTrue(updateResult.isOk(), "Update operation should be successful");
        assertEquals("UpdatedInitial", updateResult.getValue().getName());

        Main.Result<Boolean> deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk(), "Delete operation should be successful");
        assertTrue(deleteResult.getValue(), "Delete operation should return true");

        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size(), "Audit should have 4 events");

        Main.AuditEvent event1 = auditEvents.get(0);
        assertEquals(1L, event1.getSeq(), "First event seq should be 1");
        assertEquals(Main.EventType.CREATE, event1.getType(), "First event should be CREATE");
        assertEquals("XYZ", event1.getCode(), "First event should have code XYZ");

        Main.AuditEvent event2 = auditEvents.get(1);
        assertEquals(2L, event2.getSeq(), "Second event seq should be 2");
        assertEquals(Main.EventType.CREATE, event2.getType(), "Second event should be CREATE");
        assertEquals("LMN", event2.getCode(), "Second event should have code LMN");

        Main.AuditEvent event3 = auditEvents.get(2);
        assertEquals(3L, event3.getSeq(), "Third event seq should be 3");
        assertEquals(Main.EventType.UPDATE, event3.getType(), "Third event should be UPDATE");
        assertEquals("XYZ", event3.getCode(), "Third event should have code XYZ");

        Main.AuditEvent event4 = auditEvents.get(3);
        assertEquals(4L, event4.getSeq(), "Fourth event seq should be 4");
        assertEquals(Main.EventType.DELETE, event4.getType(), "Fourth event should be DELETE");
        assertEquals("LMN", event4.getCode(), "Fourth event should have code LMN");

        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal(), "List should have 1 total item");
        assertEquals(1, listResult.getItems().size(), "List should have 1 paginated item");
        assertEquals("XYZ", listResult.getItems().get(0).getCode());
        assertEquals("UpdatedInitial", listResult.getItems().get(0).getName());

        listResult = store.list("ini", 0, 10);
        assertEquals(1, listResult.getTotal(), "Filtering by 'ini' should have 1 total item");
        assertEquals(1, listResult.getItems().size(), "Filtering by 'ini' should have 1 paginated item");
        assertEquals("XYZ", listResult.getItems().get(0).getCode());
        assertEquals("UpdatedInitial", listResult.getItems().get(0).getName());

        listResult = store.list("xyz", 0, 10);
        assertEquals(1, listResult.getTotal(), "Filtering by 'xyz' should have 1 total item");
        assertEquals(1, listResult.getItems().size(), "Filtering by 'xyz' should have 1 paginated item");
        assertEquals("XYZ", listResult.getItems().get(0).getCode());
        assertEquals("UpdatedInitial", listResult.getItems().get(0).getName());

        listResult = store.list("another", 0, 10);
        assertEquals(0, listResult.getTotal(), "Filtering by deleted 'another' should have 0 total items");
        assertEquals(0, listResult.getItems().size(), "Filtering by deleted 'another' should have 0 paginated items");
    }
}