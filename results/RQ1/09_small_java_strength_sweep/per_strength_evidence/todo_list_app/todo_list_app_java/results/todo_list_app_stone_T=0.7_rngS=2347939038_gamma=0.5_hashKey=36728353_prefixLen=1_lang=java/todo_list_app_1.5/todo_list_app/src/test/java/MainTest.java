import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset(); // Ensure a clean state before each test
    }

    @Test
    public void testCreateTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        id = api.create("Task B", 5, null, "Home");
        assertEquals(2, id);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task A", 4, "2024-01-11", "Personal", "Important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2|Updated Task A|4|2024-01-11|false|important,personal", api.summarize(tasks));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("1|Task A|3|2024-01-10|true|urgent,work", api.summarize(tasks));
    }

    @Test
    public void testFilterTasksByCompleted() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", api.summarize(tasks));

        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals("2|Task B|5||true|home", api.summarize(tasks));
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n3|Task C|2|2024-01-09|false|personal,work", api.summarize(tasks));
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals("3|Task C|2|2024-01-09|false|personal,work\n1|Task A|3|2024-01-10|false|urgent,work", api.summarize(tasks));
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, "2024-01-10", "2024-01-09", null);
        assertEquals("3|Task C|2|2024-01-09|false|personal,work", api.summarize(tasks));
    }

    @Test
    public void testDefaultSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("3|Task C|2|2024-01-09|false|personal,work\n1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home", api.summarize(tasks));
    }

    @Test
    public void testValidationRules() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "", null, null, "Tag"));

        int id = api.create("Task A", 3, "2024-01-10", "Work");
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 0, null, "Tag"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 6, null, "Tag"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 3, "invalid-date", "Tag"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 3, "2024-01-10", "Tag "));
    }
}