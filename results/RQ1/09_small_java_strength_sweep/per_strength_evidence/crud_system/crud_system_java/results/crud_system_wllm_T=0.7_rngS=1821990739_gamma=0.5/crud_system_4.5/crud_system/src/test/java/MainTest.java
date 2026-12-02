import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import java.nio.charset.StandardCharsets;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

class MainTest {
    private final PrintStream standardOut = System.out;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    private final PrintStream captor = new PrintStream(outputStreamCaptor, true, StandardCharsets.UTF_8.name());

    @BeforeEach
    public void setUp() {
        System.setOut(captor);
    }

    @Test
    public void test_main_prints_ok() {
        Main.main(new String[] {});
        assertEquals("p10_crud_system_java OK\n", outputStreamCaptor.toString(StandardCharsets.UTF_8.name()));
        System.setOut(standardOut);
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk());
        
        Main.Result<Main.Record> createDuplicateResult = store.create("abc", "Second");
        assertFalse(createDuplicateResult.isOk());
        assertEquals("duplicate", createDuplicateResult.getError());
    }
    
    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        // Create Records
        Main.Result<Main.Record> createOneResult = store.create("CODE001", "First Item");
        assertTrue(createOneResult.isOk());
        Main.Record recordOne = createOneResult.getValue();

        Main.Result<Main.Record> createTwoResult = store.create("CODE002", "Second Item");
        assertTrue(createTwoResult.isOk());
        Main.Record recordTwo = createTwoResult.getValue();

        // Read Records
        Main.Result<Main.Record> readByIdResultOne = store.readById(recordOne.getId());
        assertTrue(readByIdResultOne.isOk());
        assertEquals(recordOne.getId(), readByIdResultOne.getValue().getId());
        assertEquals(recordOne.getCode(), readByIdResultOne.getValue().getCode());
        assertEquals(recordOne.getName(), readByIdResultOne.getValue().getName());
        
        Main.Result<Main.Record> readByIdResultTwo = store.readById(recordTwo.getId());
        assertTrue(readByIdResultTwo.isOk());
        assertEquals(recordTwo.getId(), readByIdResultTwo.getValue().getId());
        assertEquals(recordTwo.getCode(), readByIdResultTwo.getValue().getCode());
        assertEquals(recordTwo.getName(), readByIdResultTwo.getValue().getName());
        
        Main.Result<Main.Record> readByCodeResultOne = store.readByCode("CODE001");
        assertTrue(readByCodeResultOne.isOk());
        assertEquals(recordOne.getId(), readByCodeResultOne.getValue().getId());
        assertEquals(recordOne.getCode(), readByCodeResultOne.getValue().getCode());
        assertEquals(recordOne.getName(), readByCodeResultOne.getValue().getName());
        
        Main.Result<Main.Record> readByCodeResultTwo = store.readByCode("CODE002");
        assertTrue(readByCodeResultTwo.isOk());
        assertEquals(recordTwo.getId(), readByCodeResultTwo.getValue().getId());
        assertEquals(recordTwo.getCode(), readByCodeResultTwo.getValue().getCode());
        assertEquals(recordTwo.getName(), readByCodeResultTwo.getValue().getName());
        
        // Update Name of first Record
        Main.Result<Main.Record> updateResultOne = store.updateName(recordOne.getId(), "Updated First Item");
        assertTrue(updateResultOne.isOk());
        assertEquals(recordOne.getId(), updateResultOne.getValue().getId());
        assertEquals(recordOne.getCode(), updateResultOne.getValue().getCode());
        assertEquals("Updated First Item", updateResultOne.getValue().getName());
        
        // Read updated Record to verify changes
        Main.Result<Main.Record> readByIdAfterUpdate = store.readById(recordOne.getId());
        assertTrue(readByIdAfterUpdate.isOk());
        assertEquals(recordOne.getId(), readByIdAfterUpdate.getValue().getId());
        assertEquals(recordOne.getCode(), readByIdAfterUpdate.getValue().getCode());
        assertEquals("Updated First Item", readByIdAfterUpdate.getValue().getName());
        
        // Delete Second Record and verify deletion
        Main.Result<Boolean> deleteResultTwo = store.delete(recordTwo.getId());
        assertTrue(deleteResultTwo.isOk());
        assertTrue(deleteResultTwo.getValue());
        
        Main.Result<Main.Record> readByIdAfterDeletion = store.readById(recordTwo.getId());
        assertFalse(readByIdAfterDeletion.isOk());
        assertEquals("not_found", readByIdAfterDeletion.getError());

        // List Records
        Main.Page<Main.Record> listPageOneToTenResult = store.list("", 0, 20);
        assertEquals(2, listPageOneToTenResult.getTotal());
        List<Main.Record> listPageOneToTenItems = listPageOneToTenResult.getItems();
        assertEquals(recordOne.getId(), listPageOneToTenItems.get(0).getId());
        assertEquals(recordOne.getCode(), listPageOneToTenItems.get(0).getCode());
        assertEquals(recordOne.getName(), listPageOneToTenItems.get(0).getName());
        assertEquals(recordTwo.getId(), listPageOneToTenItems.get(1).getId() + 1); // Since we removed recordOne and got nextId
        
        // Audit
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        Main.AuditEvent createEventOne = auditEvents.get(0);
        assertEquals(Main.EventType.CREATE, createEventOne.getType());
        assertEquals(recordOne.getId(), createEventOne.getRecordId());
        assertEquals(recordOne.getCode(), createEventOne.getCode());
        assertEquals(recordOne.getName(), createEventOne.getName());

        Main.AuditEvent createEventTwo = auditEvents.get(1);
        assertEquals(Main.EventType.CREATE, createEventTwo.getType());
        assertEquals(recordTwo.getId(), createEventTwo.getRecordId());
        assertEquals(recordTwo.getCode(), createEventTwo.getCode());
        assertEquals(recordTwo.getName(), createEventTwo.getName());

        Main.AuditEvent updateEventOne = auditEvents.get(2);
        assertEquals(Main.EventType.UPDATE, updateEventOne.getType());
        assertEquals(recordOne.getId(), updateEventOne.getRecordId());
        assertEquals(recordOne.getCode(), updateEventOne.getCode());
        assertEquals(updateResultOne.getValue().getName(), updateEventOne.getName());

        Main.AuditEvent deleteEventTwo = auditEvents.get(3);
        assertEquals(Main.EventType.DELETE, deleteEventTwo.getType());
        assertEquals(recordTwo.getId(), deleteEventTwo.getRecordId());
        assertEquals(recordTwo.getCode(), deleteEventTwo.getCode());
        assertEquals(recordTwo.getName(), deleteEventTwo.getName());
    }
}