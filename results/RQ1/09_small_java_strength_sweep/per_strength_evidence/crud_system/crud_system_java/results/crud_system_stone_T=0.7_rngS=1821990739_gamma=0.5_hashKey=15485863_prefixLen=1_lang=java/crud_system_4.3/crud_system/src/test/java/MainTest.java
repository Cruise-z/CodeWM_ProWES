import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @Test
    public void test_main_prints_ok() {
        // Act
        Main.main(new String[]{});

        // Assert
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        // Arrange
        Main.Store store = new Main.Store();

        // Act & Assert for first create
        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertNotNull(result1.getValue());
        assertEquals("First", result1.getValue().getName());
        assertEquals("ABC", result1.getValue().getCode());

        // Act & Assert for duplicate create
        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertNull(result2.getValue());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Arrange
        Main.Store store = new Main.Store();

        // Create records
        Main.Result<Main.Record> result1 = store.create("abc_1", "First Record");
        assertTrue(result1.isOk());
        long id1 = result1.getValue().getId();

        Main.Result<Main.Record> result2 = store.create("abc_2", "Second Record");
        assertTrue(result2.isOk());
        long id2 = result2.getValue().getId();

        // Update name of the first record
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Updated First Record");
        assertTrue(updateResult.isOk());
        assertEquals("Updated First Record", updateResult.getValue().getName());
        assertEquals(id1, updateResult.getValue().getId());

        // Delete the second record
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        assertEquals(Boolean.TRUE, deleteResult.getValue());

        // Read records
        Main.Result<Main.Record> readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertEquals(id1, readByIdResult.getValue().getId());

        Main.Result<Main.Record> readByIdNotFoundResult = store.readById(id2);
        assertFalse(readByIdNotFoundResult.isOk());
        assertEquals("not_found", readByIdNotFoundResult.getError());

        Main.Result<Main.Record> readByCodeResult = store.readByCode("abc_1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(id1, readByCodeResult.getValue().getId());

        Main.Result<Main.Record> readByCodeNotFoundResult = store.readByCode("abc_2");
        assertFalse(readByCodeNotFoundResult.isOk());
        assertEquals("not_found", readByCodeNotFoundResult.getError());

        // List records
        Main.Page<Main.Record> listPage = store.list("", 0, 10);
        assertEquals(1, listPage.getTotal());
        assertEquals(1, listPage.getItems().size());
        assertEquals(id1, listPage.getItems().get(0).getId());

        // Audit events
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        
        assertEquals(1L, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(id1, auditEvents.get(0).getRecordId());
        assertEquals("abc_1", auditEvents.get(0).getCode());
        assertEquals("First Record", auditEvents.get(0).getName());
        
        assertEquals(2L, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(id2, auditEvents.get(1).getRecordId());
        assertEquals("abc_2", auditEvents.get(1).getCode());
        assertEquals("Second Record", auditEvents.get(1).getName());
        
        assertEquals(3L, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(id1, auditEvents.get(2).getRecordId());
        assertEquals("abc_1", auditEvents.get(2).getCode());
        assertEquals("Updated First Record", auditEvents.get(2).getName());
        
        assertEquals(4L, auditEvents.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(id2, auditEvents.get(3).getRecordId());
        assertEquals("abc_2", auditEvents.get(3).getCode());
        assertEquals("Second Record", auditEvents.get(3).getName());
    }
}