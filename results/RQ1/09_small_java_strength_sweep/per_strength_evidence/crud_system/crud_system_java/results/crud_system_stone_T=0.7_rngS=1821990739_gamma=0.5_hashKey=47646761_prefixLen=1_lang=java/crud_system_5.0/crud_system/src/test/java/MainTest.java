import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Store store;

    @BeforeEach
    public void setUp() {
        store = new Main.Store();
    }

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream stdout = System.out;
        try {
            System.setOut(new PrintStream(baos));

            Main.main(new String[]{});
            
            assertEquals("p10_crud_system_java OK\n", baos.toString("UTF-8"));
        } catch (Exception e) {
            fail("Test case threw an exception", e);
        } finally {
            System.setOut(stdout);
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Result<Main.Record> createFirst = store.create("ABC", "First");

        assertNotNull(createFirst);
        assertTrue(createFirst.isOk());
        assertNull(createFirst.getError());

        assertNotNull(createFirst.getValue());

        assertEquals(1L, createFirst.getValue().getId());
        assertEquals("ABC", createFirst.getValue().getCode());
        assertEquals("First", createFirst.getValue().getName());

        Main.Result<Main.Record> createDuplicate = store.create("abc", "Second");

        assertNotNull(createDuplicate);
        assertFalse(createDuplicate.isOk());
        assertNotNull(createDuplicate.getError());
        assertEquals("duplicate", createDuplicate.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Result<Main.Record> createFirst = store.create("ABC", "First");

        assertNotNull(createFirst);
        assertTrue(createFirst.isOk());
        assertNull(createFirst.getError());

        assertNotNull(createFirst.getValue());

        assertEquals(1L, createFirst.getValue().getId());
        assertEquals("ABC", createFirst.getValue().getCode());
        assertEquals("First", createFirst.getValue().getName());

        Main.Result<Main.Record> createSecond = store.create("XYZ", "Second");

        assertNotNull(createSecond);
        assertTrue(createSecond.isOk());
        assertNull(createSecond.getError());

        assertNotNull(createSecond.getValue());

        assertEquals(2L, createSecond.getValue().getId());
        assertEquals("XYZ", createSecond.getValue().getCode());
        assertEquals("Second", createSecond.getValue().getName());

        Main.Result<Main.Record> updateFirst = store.updateName(1L, "Updated");

        assertNotNull(updateFirst);
        assertTrue(updateFirst.isOk());
        assertNull(updateFirst.getError());

        assertNotNull(updateFirst.getValue());

        assertEquals(1L, updateFirst.getValue().getId());
        assertEquals("ABC", updateFirst.getValue().getCode());
        assertEquals("Updated", updateFirst.getValue().getName());

        Main.Result<Void> deleteSecond = store.delete(2L);

        assertNotNull(deleteSecond);
        assertTrue(deleteSecond.isOk());
        assertNull(deleteSecond.getError());
        assertEquals(true, deleteSecond.getValue());

        assertNull(store.readById(2L));

        assertEquals("not_found", store.readById(2L).getError());
        assertEquals("not_found", store.readByCode("XYZ").getError());

        assertEquals("Updated", store.readByName("Updated", 0, 10).getItems().get(0).getName());
        assertEquals("ABC", store.readByName("Updated", 0, 10).getItems().get(0).getCode());
        assertEquals(0, store.readByName("XYZ", 0, 10).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
        assertEquals(0, store.readByName("Updated", 5, 5).getTotal());
    }

    private Main.Page<Main.Record> readByName(final String name, final int offset, final int limit) {
        return store.list(name, offset, limit);
    }
}