import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.ArrayList;

import java.lang.System;

## src/test/java/MainTest.java
public class MainTest {
    
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    public void test_main_prints_ok() {
        Main.main(new String[]{});
        assertEquals("p10_crud_system_java OK\n", outContent.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk(), "Creating the first record should succeed.");
        
        Main.Result<Main.Record> createSecondResult = store.create("abc", "Second");
        assertTrue(!createSecondResult.isOk(), "Creating the second record with a case-insensitive duplicate code should fail.");
        assertEquals("duplicate", createSecondResult.getError(), "Error message should be 'duplicate'.");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create two records
        Main.Result<Main.Record> createFirstResult = store.create("XYZ", "One");
        assertTrue(createFirstResult.isOk(), "Creating the first record should succeed.");
        
        Main.Result<Main.Record> createSecondResult = store.create("123", "Two");
        assertTrue(createSecondResult.isOk(), "Creating the second record should succeed.");
        
        long id1 = createFirstResult.getValue().getId();
        long id2 = createSecondResult.getValue().getId();

        // Update the name of the first record
        Main.Result<Main.Record> updateFirstResult = store.updateName(id1, "One Updated");
        assertTrue(updateFirstResult.isOk(), "Updating the first record should succeed.");
        
        // Delete the second record
        Main.Result<Boolean> deleteSecondResult = store.delete(id2);
        assertTrue(deleteSecondResult.isOk(), "Deleting the second record should succeed.");
        
        // Validate reads
        Main.Result<Main.Record> readFirstResultAfterUpdate = store.readById(id1);
        assertTrue(readFirstResultAfterUpdate.isOk(), "Reading the updated record by ID should succeed.");
        assertEquals("One Updated", readFirstResultAfterUpdate.getValue().getName());

        Main.Result<Main.Record> readFirstResultByCode = store.readByCode("XYZ");
        assertTrue(readFirstResultByCode.isOk(), "Reading the updated record by code should succeed.");
        assertEquals("One Updated", readFirstResultByCode.getValue().getName());

        Main.Result<Main.Record> readSecondResultAfterDelete = store.readById(id2);
        assertTrue(!readSecondResultAfterDelete.isOk(), "Reading the deleted record by ID should fail.");
        
        Main.Result<Main.Record> readSecondResultByCode = store.readByCode("123");
        assertTrue(!readSecondResultByCode.isOk(), "Reading the deleted record by code should fail.");
        
        // Validate list
        Main.Page<Main.Record> listResults = store.list("", 0, 10);
        List<Main.Record> items = listResults.getItems();
        assertTrue(listResults.getTotal() == 1, "List should have 1 total item.");
        
        assertTrue(items.size() == 1, "Paginated list should have 1 item.");
        assertTrue(items.get(0).getId() == id1, "Paginated list should have correct record ID.");
        assertTrue(items.get(0).getName().equals("One Updated"), "Paginated list should have correct record name.");
        
        // Validate audit trail
        List<Main.AuditEvent> auditEvents = store.audit();
        assertTrue(auditEvents.size() == 3, "Audit should have 3 entries.");

        assertTrue(auditEvents.get(0).getSeq() == 1, "First audit event should have seq=1.");
        assertTrue(auditEvents.get(0).getType() == Main.EventType.CREATE, "First audit event should be CREATE.");
        assertTrue(auditEvents.get(0).getRecordId() == id1, "First audit event should have correct record ID.");
        assertTrue(auditEvents.get(0).getCode().equals("XYZ"), "First audit event should have correct record code.");
        assertTrue(auditEvents.get(0).getName().equals("One"), "First audit event should have correct record name.");
        
        assertTrue(auditEvents.get(1).getSeq() == 2, "Second audit event should have seq=2.");
        assertTrue(auditEvents.get(1).getType() == Main.EventType.UPDATE, "Second audit event should be UPDATE.");
        assertTrue(auditEvents.get(1).getRecordId() == id1, "Second audit event should have correct record ID.");
        assertTrue(auditEvents.get(1).getCode().equals("XYZ"), "Second audit event should have correct record code.");
        assertTrue(auditEvents.get(1).getName().equals("One Updated"), "Second audit event should have correct record name.");
        
        assertTrue(auditEvents.get(2).getSeq() == 3, "Third audit event should have seq=3.");
        assertTrue(auditEvents.get(2).getType() == Main.EventType.DELETE, "Third audit event should be DELETE.");
        assertTrue(auditEvents.get(2).getRecordId() == id2, "Third audit event should have correct record ID.");
        assertTrue(auditEvents.get(2).getCode().equals("123"), "Third audit event should have correct record code.");
        assertTrue(auditEvents.get(2).getName().equals("Two"), "Third audit event should have correct record name.");
    }
}