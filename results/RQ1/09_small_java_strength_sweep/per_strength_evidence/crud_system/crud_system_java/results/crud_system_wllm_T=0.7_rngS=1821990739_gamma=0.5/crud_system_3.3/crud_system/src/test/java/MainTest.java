import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import java.nio.charset.StandardCharsets;

import java.util.List;

import java.util.Locale;

import java.util.Map;

import java.util.ArrayList;

import java.util.HashMap;

import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;


class MainTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    public void test_main_prints_ok() {
        // A01: Test that main method prints the expected output
        Main.main(new String[]{});
        assertEquals("p10_crud_system_java OK\n", outContent.toString(StandardCharsets.UTF_8));
    }

    @Test
    public void test_duplicate_rejection() {
        // A02, A03: Create a new Store
        Main.Store store = new Main.Store();

        // A03: Create a record with code "ABC"
        Main.Result<Main.Record> firstCreateResult = store.create("ABC", "First");
        assertTrue(firstCreateResult.isOk());
        assertNotNull(firstCreateResult.getValue());
        assertNull(firstCreateResult.getError());

        // A03: Attempt to create a record with the duplicate normalized code "abc"
        Main.Result<Main.Record> secondCreateResult = store.create("abc", "Second");
        assertFalse(secondCreateResult.isOk());
        assertNull(secondCreateResult.getValue());
        assertNotNull(secondCreateResult.getError());
        assertEquals("duplicate", secondCreateResult.getError());
    }

    @Test
    public void test_crud_audit_list() {
        // A02: Create a new Store
        Main.Store store = new Main.Store();

        // A03: Create first record
        Main.Result<Main.Record> firstCreateResult = store.create("CODE_A", "Name A");
        assertTrue(firstCreateResult.isOk());
        assertNotNull(firstCreateResult.getValue());
        assertNull(firstCreateResult.getError());
        Main.Record firstRecord = firstCreateResult.getValue();

        // A04: Read first record by ID
        Main.Result<Main.Record> readByIdResult = store.readById(firstRecord.getId());
        assertTrue(readByIdResult.isOk());
        assertNotNull(readByIdResult.getValue());
        assertEquals(firstRecord, readByIdResult.getValue());
        assertNull(readByIdResult.getError());

        // A05: Read first record by code
        Main.Result<Main.Record> readByCodeResult = store.readByCode(firstRecord.getCode());
        assertTrue(readByCodeResult.isOk());
        assertNotNull(readByCodeResult.getValue());
        assertEquals(firstRecord, readByCodeResult.getValue());
        assertNull(readByCodeResult.getError());

        // A06: Create second record
        Main.Result<Main.Record> secondCreateResult = store.create("CODE_B", "Name B");
        assertTrue(secondCreateResult.isOk());
        assertNotNull(secondCreateResult.getValue());
        assertNull(secondCreateResult.getError());
        Main.Record secondRecord = secondCreateResult.getValue();

        // A06: Update name of first record
        Main.Result<Main.Record> updateResult = store.updateName(firstRecord.getId(), "Updated Name A");
        assertTrue(updateResult.isOk());
        assertNotNull(updateResult.getValue());
        assertEquals(firstRecord.getId(), updateResult.getValue().getId());
        assertEquals(firstRecord.getCode(), updateResult.getValue().getCode());
        assertEquals("Updated Name A", updateResult.getValue().getName());
        assertNull(updateResult.getError());

        // A04: Read updated first record by ID
        Main.Result<Main.Record> readByIdAfterUpdate = store.readById(firstRecord.getId());
        assertTrue(readByIdAfterUpdate.isOk());
        assertNotNull(readByIdAfterUpdate.getValue());
        assertEquals(firstRecord.getId(), readByIdAfterUpdate.getValue().getId());
        assertEquals(firstRecord.getCode(), readByIdAfterUpdate.getValue().getCode());
        assertEquals("Updated Name A", readByIdAfterUpdate.getValue().getName());
        assertNull(readByIdAfterUpdate.getError());

        // A07: Delete second record
        Main.Result<Boolean> deleteResult = store.delete(secondRecord.getId());
        assertTrue(deleteResult.isOk());
        assertTrue(Boolean.TRUE.equals(deleteResult.getValue()));
        assertNull(deleteResult.getError());

        // A04: Attempt to read deleted record by ID
        Main.Result<Main.Record> readByIdAfterDelete = store.readById(secondRecord.getId());
        assertFalse(readByIdAfterDelete.isOk());
        assertNull(readByIdAfterDelete.getValue());
        assertNotNull(readByIdAfterDelete.getError());
        assertEquals("not_found", readByIdAfterDelete.getError());

        // A04: Attempt to read deleted record by code
        Main.Result<Main.Record> readByCodeAfterDelete = store.readByCode(secondRecord.getCode());
        assertFalse(readByCodeAfterDelete.isOk());
        assertNull(readByCodeAfterDelete.getValue());
        assertNotNull(readByCodeAfterDelete.getError());
        assertEquals("not_found", readByCodeAfterDelete.getError());

        // A08: List records with pagination, query all
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(firstRecord.getId(), listResult.getItems().get(0).getId());
        assertEquals(firstRecord.getCode(), listResult.getItems().get(0).getCode());
        assertEquals("Updated Name A", listResult.getItems().get(0).getName());

        // A09: Check audit log order and contents
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        Main.AuditEvent createEvent = auditEvents.get(0);
        assertEquals(1, createEvent.getSeq());
        assertEquals(Main.EventType.CREATE, createEvent.getType());
        assertEquals(firstRecord.getId(), createEvent.getRecordId());
        assertEquals(firstRecord.getCode().toUpperCase(Locale.ROOT), createEvent.getCode());
        assertEquals(firstRecord.getName(), createEvent.getName());

        Main.AuditEvent createEventSecond = auditEvents.get(1);
        assertEquals(2, createEventSecond.getSeq());
        assertEquals(Main.EventType.CREATE, createEventSecond.getType());
        assertEquals(secondRecord.getId(), createEventSecond.getRecordId());
        assertEquals(secondRecord.getCode().toUpperCase(Locale.ROOT), createEventSecond.getCode());
        assertEquals(secondRecord.getName(), createEventSecond.getName());

        Main.AuditEvent updateEvent = auditEvents.get(2);
        assertEquals(3, updateEvent.getSeq());
        assertEquals(Main.EventType.UPDATE, updateEvent.getType());
        assertEquals(firstRecord.getId(), updateEvent.getRecordId());
        assertEquals(firstRecord.getCode().toUpperCase(Locale.ROOT), updateEvent.getCode());
        assertEquals("Updated Name A", updateEvent.getName());

        Main.AuditEvent deleteEvent = auditEvents.get(3);
        assertEquals(4, deleteEvent.getSeq());
        assertEquals(Main.EventType.DELETE, deleteEvent.getType());
        assertEquals(secondRecord.getId(), deleteEvent.getRecordId());
        assertEquals(secondRecord.getCode().toUpperCase(Locale.ROOT), deleteEvent.getCode());
        assertEquals(secondRecord.getName(), deleteEvent.getName());

        // A08: Test listing with query
        Main.Page<Main.Record> queryResult = store.list("updated", 0, 2);
        assertEquals(1, queryResult.getTotal());
        assertEquals(firstRecord.getId(), queryResult.getItems().get(0).getId());
        assertEquals(firstRecord.getCode(), queryResult.getItems().get(0).getCode());
        assertEquals("Updated Name A", queryResult.getItems().get(0).getName());
    }
}