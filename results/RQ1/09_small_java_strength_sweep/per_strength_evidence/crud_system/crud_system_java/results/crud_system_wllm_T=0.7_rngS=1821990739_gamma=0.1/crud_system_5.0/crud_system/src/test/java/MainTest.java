
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private final ByteArrayOutputStream out = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(out));
    }

    @Test
    public void test_main_prints_ok() {
        Main.main(new String[]{});
        assertEquals("p10_crud_system_java OK\n", out.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());

        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertNotNull(createResult2.getError());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create Records
        Main.Result<Main.Record> createResult1 = store.create("CODE1", "First Record");
        assertTrue(createResult1.isOk());
        assertNotNull(createResult1.getValue());
        long id1 = createResult1.getValue().getId();

        Main.Result<Main.Record> createResult2 = store.create("CODE2", "Second Record");
        assertTrue(createResult2.isOk());
        assertNotNull(createResult2.getValue());
        long id2 = createResult2.getValue().getId();

        // Read by Id
        Main.Result<Main.Record> readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertNotNull(readByIdResult.getValue());
        assertEquals(id1, readByIdResult.getValue().getId());
        assertEquals("CODE1", readByIdResult.getValue().getCode());
        assertEquals("First Record", readByIdResult.getValue().getName());

        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("CODE2");
        assertTrue(readByCodeResult.isOk());
        assertNotNull(readByCodeResult.getValue());
        assertEquals(id2, readByCodeResult.getValue().getId());
        assertEquals("CODE2", readByCodeResult.getValue().getCode());
        assertEquals("Second Record", readByCodeResult.getValue().getName());

        // Update Name
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated First Record");
        assertTrue(updateResult.isOk());
        assertNotNull(updateResult.getValue());
        assertEquals(id1, updateResult.getValue().getId());
        assertEquals("CODE1", updateResult.getValue().getCode());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertNotNull(deleteResult.getValue());
        assertTrue(deleteResult.getValue());

        // Verify Delete
        Main.Result<Main.Record> readAfterDeleteResult = store.readById(id2);
        assertFalse(readAfterDeleteResult.isOk());
        assertNotNull(readAfterDeleteResult.getError());
        assertEquals("not_found", readAfterDeleteResult.getError());

        // List Records
        Main.Page<Main.Record> listResult = store.list("", 0, Integer.MAX_VALUE);
        assertNotNull(listResult.getItems());
        assertEquals(1, listResult.getTotal());
        assertNotNull(listResult.getItems().get(0));
        assertEquals(id1, listResult.getItems().get(0).getId());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Audit Events
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertNotNull(auditEvents);
        assertEquals(3, auditEvents.size());

        Main.AuditEvent event1 = auditEvents.get(0);
        assertNotNull(event1);
        assertEquals(Main.EventType.CREATE, event1.getType());
        assertNotNull(event1.getSeq());
        assertNotNull(event1.getRecordId());
        assertNotNull(event1.getCode());
        assertNotNull(event1.getName());
        assertEquals(id1, event1.getRecordId());
        assertEquals("CODE1", event1.getCode());
        assertEquals("First Record", event1.getName());

        Main.AuditEvent event2 = auditEvents.get(1);
        assertNotNull(event2);
        assertEquals(Main.EventType.CREATE, event2.getType());
        assertNotNull(event2.getSeq());
        assertNotNull(event2.getRecordId());
        assertNotNull(event2.getCode());
        assertNotNull(event2.getName());
        assertEquals(id2, event2.getRecordId());
        assertEquals("CODE2", event2.getCode());
        assertEquals("Second Record", event2.getName());

        Main.AuditEvent event3 = auditEvents.get(2);
        assertNotNull(event3);
        assertEquals(Main.EventType.UPDATE, event3.getType());
        assertNotNull(event3.getSeq());
        assertNotNull(event3.getRecordId());
        assertNotNull(event3.getCode());
        assertNotNull(event3.getName());
        assertEquals(id1, event3.getRecordId());
        assertEquals("CODE1", event3.getCode());
        assertEquals("Updated First Record", event3.getName());
    }
}