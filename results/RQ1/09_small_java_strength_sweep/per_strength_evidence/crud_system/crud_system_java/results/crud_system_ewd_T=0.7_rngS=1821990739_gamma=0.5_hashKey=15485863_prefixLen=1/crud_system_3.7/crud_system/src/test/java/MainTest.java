import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    private Main.Store store;

    @BeforeEach
    public void setUp() {
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        final var output = new StringBuilder();
        final var originalOut = System.out;
        try {
            System.setOut(new java.io.PrintStream(
                new java.io.ByteArrayOutputStream() {
                    public void write(byte[] b) {
                        output.append(new String(b));
                    }

                    public void write(byte[] b, int off, int len) {
                        output.append(new String(b, off, len));
                    }

                    public void write(int b) {
                        output.append((char) b);
                    }
                }));
            Main.main(new String[]{});
        } finally {
            System.setOut(originalOut);
        }

        assertEquals("p10_crud_system_java OK\n", output.toString());
    }

    @Test
    public void test_duplicate_rejection() {
        var createResultFirst = store.create("ABC", "First");
        assertTrue(createResultFirst.isOk());

        var createResultSecond = store.create("abc", "Second");
        assertFalse(createResultSecond.isOk());
        assertEquals("duplicate", createResultSecond.getError());
    }

    @Test
    public void test_crud_audit_list() {
        var createResultFirst = store.create("FIRST", "First Record");
        assertTrue(createResultFirst.isOk());
        var recordFirst = createResultFirst.getValue();

        var createResultSecond = store.create("SECOND", "Second Record");
        assertTrue(createResultSecond.isOk());
        var recordSecond = createResultSecond.getValue();

        var readByIdResultFirst = store.readById(recordFirst.getId());
        assertTrue(readByIdResultFirst.isOk());
        assertEquals(recordFirst, readByIdResultFirst.getValue());

        var readByCodeResultFirst = store.readByCode("FIRST");
        assertTrue(readByCodeResultFirst.isOk());
        assertEquals(recordFirst, readByCodeResultFirst.getValue());

        var updateNameResultFirst = store.updateName(recordFirst.getId(), "Updated First Record");
        assertTrue(updateNameResultFirst.isOk());
        var updatedRecordFirst = updateNameResultFirst.getValue();
        assertEquals("Updated First Record", updatedRecordFirst.getName());

        var deleteResultSecond = store.delete(recordSecond.getId());
        assertTrue(deleteResultSecond.isOk());

        var listResultAll = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResultAll.getTotal());
        assertEquals(updatedRecordFirst, listResultAll.getItems().get(0));

        var auditResult = store.audit();
        assertEquals(4, auditResult.size());
        assertEquals(Main.EventType.CREATE, auditResult.get(0).getType());
        assertEquals(Main.EventType.CREATE, auditResult.get(1).getType());
        assertEquals(Main.EventType.UPDATE, auditResult.get(2).getType());
        assertEquals(Main.EventType.DELETE, auditResult.get(3).getType());

        assertEquals(recordFirst.getId(), auditResult.get(2).getRecordId());
        assertEquals("Updated First Record", auditResult.get(2).getName());
    }
}