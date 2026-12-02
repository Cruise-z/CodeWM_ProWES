import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut);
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

        // Act and assert
        assertTrue(store.create("ABC", "First").isOk());
        assertEquals(false, store.create("abc", "Second").isOk());
        assertEquals("duplicate", store.create("abc", "Second").getError());
    }

    @Test
    public void test_crud_audit_list() {
        // Arrange
        Main.Store store = new Main.Store();

        // Act and assert create first record
        Main.Result<Main.Record> createResultFirst = store.create("CODE01", "Name01");
        assertTrue(createResultFirst.isOk());
        Main.Record recordFirst = createResultFirst.getValue();

        // Act and assert create second record
        Main.Result<Main.Record> createResultSecond = store.create("CODE02", "Name02");
        assertTrue(createResultSecond.isOk());
        Main.Record recordSecond = createResultSecond.getValue();

        // Act and assert read by id
        Main.Result<Main.Record> readByIdResultFirst = store.readById(recordFirst.getId());
        assertTrue(readByIdResultFirst.isOk());
        assertEquals(recordFirst, readByIdResultFirst.getValue());

        // Act and assert read by code
        Main.Result<Main.Record> readByCodeResultFirst = store.readByCode("CODE01");
        assertTrue(readByCodeResultFirst.isOk());
        assertEquals(recordFirst, readByCodeResultFirst.getValue());

        // Act and assert update name of first record
        Main.Result<Main.Record> updateResultFirst = store.updateName(recordFirst.getId(), "UpdatedName01");
        assertTrue(updateResultFirst.isOk());
        Main.Record updatedRecordFirst = updateResultFirst.getValue();
        assertEquals("UpdatedName01", updatedRecordFirst.getName());

        // Act and assert delete second record
        Main.Result<Boolean> deleteResultSecond = store.delete(recordSecond.getId());
        assertTrue(deleteResultSecond.isOk());
        assertTrue(deleteResultSecond.getValue());

        // Act and assert read by id of deleted record
        Main.Result<Main.Record> readByIdDeleted = store.readById(recordSecond.getId());
        assertEquals(false, readByIdDeleted.isOk());
        assertEquals("not_found", readByIdDeleted.getError());

        // Act and assert read by code of deleted record
        Main.Result<Main.Record> readByCodeDeleted = store.readByCode("CODE02");
        assertEquals(false, readByCodeDeleted.isOk());
        assertEquals("not_found", readByCodeDeleted.getError());

        // Act and assert list with no query, offset 0 and large limit
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(updatedRecordFirst, listResult.getItems().get(0));

        // Act and assert audit event list
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());

        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(recordFirst.getId(), auditEvents.get(0).getRecordId());
        assertEquals(recordFirst.getCode(), auditEvents.get(0).getCode());
        assertEquals(recordFirst.getName(), auditEvents.get(0).getName());
        assertEquals(1, auditEvents.get(0).getSeq());

        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(recordSecond.getId(), auditEvents.get(1).getRecordId());
        assertEquals(recordSecond.getCode(), auditEvents.get(1).getCode());
        assertEquals(recordSecond.getName(), auditEvents.get(1).getName());
        assertEquals(2, auditEvents.get(1).getSeq());

        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(updatedRecordFirst.getId(), auditEvents.get(2).getRecordId());
        assertEquals(updatedRecordFirst.getCode(), auditEvents.get(2).getCode());
        assertEquals(updatedRecordFirst.getName(), auditEvents.get(2).getName());
        assertEquals(3, auditEvents.get(2).getSeq());

        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(recordSecond.getId(), auditEvents.get(3).getRecordId());
        assertEquals(recordSecond.getCode(), auditEvents.get(3).getCode());
        assertEquals(recordSecond.getName(), auditEvents.get(3).getName());
        assertEquals(4, auditEvents.get(3).getSeq());
    }
}