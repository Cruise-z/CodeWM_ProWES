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
        var createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());

        var createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        var createResult1 = store.create("Code1", "Name1");
        assertTrue(createResult1.isOk());
        var record1 = createResult1.getValue();

        var createResult2 = store.create("Code2", "Name2");
        assertTrue(createResult2.isOk());
        var record2 = createResult2.getValue();

        var readByIdResult = store.readById(record1.getId());
        assertTrue(readByIdResult.isOk());
        assertEquals(record1, readByIdResult.getValue());

        var readByCodeResult = store.readByCode("Code1");
        assertTrue(readByCodeResult.isOk());
        assertEquals(record1, readByCodeResult.getValue());

        var updateNameResult = store.updateName(record1.getId(), "UpdatedName1");
        assertTrue(updateNameResult.isOk());
        assertEquals("UpdatedName1", readByIdResult.getValue().getName());

        var deleteResult = store.delete(record2.getId());
        assertTrue(deleteResult.isOk());

        var listResult = store.list("", 0, Integer.MAX_VALUE);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals(record1.getId(), listResult.getItems().get(0).getId());

        var auditResult = store.audit();
        assertEquals(4, auditResult.size());
        assertEquals(Main.EventType.CREATE, auditResult.get(0).getType());
        assertEquals(Main.EventType.CREATE, auditResult.get(1).getType());
        assertEquals(Main.EventType.UPDATE, auditResult.get(2).getType());
        assertEquals(Main.EventType.DELETE, auditResult.get(3).getType());

        assertEquals("Code1", auditResult.get(2).getCode());
        assertEquals("UpdatedName1", auditResult.get(2).getName());
    }
}