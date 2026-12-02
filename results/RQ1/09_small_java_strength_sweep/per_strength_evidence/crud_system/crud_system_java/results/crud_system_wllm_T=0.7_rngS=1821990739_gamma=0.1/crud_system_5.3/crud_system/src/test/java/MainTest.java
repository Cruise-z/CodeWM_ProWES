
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

        // Read Updated Record
        Main.Result<Main.Record> readByIdResult2 = store.readById(id1);
        assertTrue(readByIdResult2.isOk());
        assertNotNull(readByIdResult2.getValue());
        assertEquals(id1, readByIdResult2.getValue().getId());
        assertEquals("Updated First Record", readByIdResult2.getValue().getName());

        // Delete Record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertNotNull(deleteResult.getValue());
        assertTrue(deleteResult.getValue());

        // Read Deleted Record Should Fail
        Main.Result<Main.Record> readByIdResult3 = store.readById(id2);
        assertFalse(readByIdResult3.isOk());
        assertNotNull(readByIdResult3.getError());
        assertEquals("not_found", readByIdResult3.getError());

        // Read Remaining Record Should Pass
        Main.Result<Main.Record> readByIdResult4 = store.readById(id1);
        assertTrue(readByIdResult4.isOk());
        assertNotNull(readByIdResult4.getValue());
        assertEquals(id1, readByIdResult4.getValue().getId());

        // List All Records
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertNotNull(listResult.getItems());
        assertNotNull(listResult.getTotal());
        assertEquals(1, listResult.getTotal());
        assertNotNull(listResult.getItems().get(0));
        assertNotNull(listResult.getItems().get(0).getId());
        assertNotNull(listResult.getItems().get(0).getCode());
        assertNotNull(listResult.getItems().get(0).getName());
        assertEquals(id1, listResult.getItems().get(0).getId());
        assertEquals("CODE1", listResult.getItems().get(0).getCode());
        assertEquals("Updated First Record", listResult.getItems().get(0).getName());

        // Verify Audit History
        java.util.List<Main.AuditEvent> auditEvents = store.audit();
        assertNotNull(auditEvents);
        assertNotNull(auditEvents.get(0));
        assertNotNull(auditEvents.get(1));
        assertNotNull(auditEvents.get(2));
        assertNotNull(auditEvents.get(0).getSeq());
        assertNotNull(auditEvents.get(0).getType());
        assertNotNull(auditEvents.get(0).getRecordId());
        assertNotNull(auditEvents.get(0).getCode());
        assertNotNull(auditEvents.get(0).getName());
        assertNotNull(auditEvents.get(1).getSeq());
        assertNotNull(auditEvents.get(1).getType());
        assertNotNull(auditEvents.get(1).getRecordId());
        assertNotNull(auditEvents.get(1).getCode());
        assertNotNull(auditEvents.get(1).getName());
        assertNotNull(auditEvents.get(2).getSeq());
        assertNotNull(auditEvents.get(2).getType());
        assertNotNull(auditEvents.get(2).getRecordId());
        assertNotNull(auditEvents.get(2).getCode());
        assertNotNull(auditEvents.get(2).getName());
        assertNotNull(auditEvents.get(0).getSeq(), 1L);
        assertNotNull(auditEvents.get(1).getSeq(), 2L);
        assertNotNull(auditEvents.get(2).getSeq(), 3L);
        assertNotNull(auditEvents.get(0).getType(), Main.EventType.CREATE);
        assertNotNull(auditEvents.get(1).getType(), Main.EventType.UPDATE);
        assertNotNull(auditEvents.get(2).getType(), Main.EventType.DELETE);
        assertNotNull(auditEvents.get(0).getRecordId(), id1);
        assertNotNull(auditEvents.get(1).getRecordId(), id1);
        assertNotNull(auditEvents.get(2).getRecordId(), id2);

        assertNotNull(System.out);
    }
}