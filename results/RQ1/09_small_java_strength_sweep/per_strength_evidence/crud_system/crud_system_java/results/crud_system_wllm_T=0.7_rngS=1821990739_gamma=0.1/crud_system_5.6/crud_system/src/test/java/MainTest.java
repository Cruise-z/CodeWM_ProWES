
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

        // Read by Id & Code
        Main.Result<Main.Record> readByIdResult1 = store.readById(id1);
        assertTrue(readByIdResult1.isOk());
        assertNotNull(readByIdResult1.getValue());
        assertEquals(id1, readByIdResult1.getValue().getId());

        Main.Result<Main.Record> readByCodeResult1 = store.readByCode("CODE1");
        assertTrue(readByCodeResult1.isOk());
        assertNotNull(readByCodeResult1.getValue());
        assertEquals(id1, readByCodeResult1.getValue().getId());

        // Update Name
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated First Record");
        assertTrue(updateResult.isOk());
        assertNotNull(updateResult.getValue());
        assertEquals(id1, updateResult.getValue().getId());
        assertEquals("Updated First Record", updateResult.getValue().getName());

        // Read Updated By Id & Code
        Main.Result<Main.Record> readByIdResult2 = store.readById(id1);
        assertTrue(readByIdResult2.isOk());
        assertNotNull(readByIdResult2.getValue());
        assertEquals(id1, readByIdResult2.getValue().getId());
        assertEquals("Updated First Record", readByIdResult2.getValue().getName());

        Main.Result<Main.Record> readByCodeResult2 = store.readByCode("CODE1");
        assertTrue(readByCodeResult2.isOk());
        assertNotNull(readByCodeResult2.getValue());
        assertEquals(id1, readByCodeResult2.getValue().getId());
        assertEquals("Updated First Record", readByCodeResult2.getValue().getName());

        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertNotNull(deleteResult.getValue());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // Read by Deleted Id & Code
        Main.Result<Main.Record> readByIdResult3 = store.readById(id2);
        assertFalse(readByIdResult3.isOk());
        assertNotNull(readByIdResult3.getError());
        assertEquals("not_found", readByIdResult3.getError());

        Main.Result<Main.Record> readByCodeResult3 = store.readByCode("CODE2");
        assertFalse(readByCodeResult3.isOk());
        assertNotNull(readByCodeResult3.getError());
        assertEquals("not_found", readByCodeResult3.getError());

        // List Records
        Main.Page<Main.Record> listResultEmpty = store.list("", 0, 0);
        assertNotNull(listResultEmpty.getItems());
        assertEquals(0, listResultEmpty.getTotal());

        Main.Page<Main.Record> listResultOne = store.list("", 0, 1);
        assertNotNull(listResultOne.getItems());
        assertEquals(1, listResultOne.getItems().size());
        assertEquals(id1, listResultOne.getItems().get(0).getId());
        assertEquals(1, listResultOne.getTotal());

        Main.Page<Main.Record> listResultMultiple = store.list("", 0, 10);
        assertNotNull(listResultMultiple.getItems());
        assertEquals(1, listResultMultiple.getItems().size());
        assertEquals(id1, listResultMultiple.getItems().get(0).getId());
        assertEquals(1, listResultMultiple.getTotal());

        // Audit Events
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertNotNull(auditEvents);
        assertEquals(3, auditEvents.size());

        Main.AuditEvent auditCreate1 = auditEvents.get(0);
        assertNotNull(auditCreate1);
        assertEquals(Main.EventType.CREATE, auditCreate1.getType());
        assertEquals(id1, auditCreate1.getRecordId());
        assertEquals("CODE1", auditCreate1.getCode());
        assertEquals("First Record", auditCreate1.getName());

        Main.AuditEvent auditUpdate1 = auditEvents.get(1);
        assertNotNull(auditUpdate1);
        assertEquals(Main.EventType.UPDATE, auditUpdate1.getType());
        assertEquals(id1, auditUpdate1.getRecordId());
        assertEquals("CODE1", auditUpdate1.getCode());
        assertEquals("Updated First Record", auditUpdate1.getName());

        Main.AuditEvent auditDelete1 = auditEvents.get(2);
        assertNotNull(auditDelete1);
        assertEquals(Main.EventType.DELETE, auditDelete1.getType());
        assertEquals(id2, auditDelete1.getRecordId());
        assertEquals("CODE2", auditDelete1.getCode());
        assertEquals("Second Record", auditDelete1.getName());
    }
}