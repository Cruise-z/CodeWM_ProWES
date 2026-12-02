import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateAndList() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        assertEquals(id1, task1.id);
        assertEquals("Task A", task1.title);
        assertEquals(false, task1.completed);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertEquals("urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.get(1);
        assertEquals(id2, task2.id);
        assertEquals("Task B", task2.title);
        assertEquals(false, task2.completed);
        assertEquals(5, task2.priority);
        assertEquals("", task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditAndDelete() {
        int id = api.create("Task C", 2, "2024-02-15", "Project", "Important");

        api.edit(id, "Updated Task C", 1, "2024-02-20", "Updated Tag");
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("Updated Task C", task.title);
        assertEquals(1, task.priority);
        assertEquals("2024-02-20", task.dueIso);
        assertEquals("updated tag", task.tagsCsv);

        api.delete(id);
        assertEquals(0, api.list(null, null, null, null, null, null, null).size());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task D", 4, "2024-03-25", "Misc");

        api.setCompleted(id, true);
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(true, task.completed);
    }

    @Test
    public void testFiltering() {
        api.create("Task E", 1, "2024-04-10", "Work");
        api.create("Task F", 5, "2024-04-11", "Home");
        api.create("Task G", 3, "2024-04-12", "Work");

        List<Main.TaskView> filteredTasks = api.list(false, 1, 3, "work", "2024-04-12", "2024-04-10", null);

        assertEquals(2, filteredTasks.size());

        Main.TaskView task1 = filteredTasks.get(0);
        assertEquals("Task E", task1.title);

        Main.TaskView task2 = filteredTasks.get(1);
        assertEquals("Task G", task2.title);
    }

    @Test
    public void testSorting() {
        api.create("Task H", 5, "2024-05-10", "High");
        api.create("Task I", 1, "2024-05-11", "Low");
        api.create("Task J", 3, null, "Medium");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        assertEquals("Task I", task1.title);

        Main.TaskView task2 = tasks.get(1);
        assertEquals("Task H", task2.title);

        Main.TaskView task3 = tasks.get(2);
        assertEquals("Task J", task3.title);
    }

    @Test
    public void testSummarize() {
        api.create("Task K", 1, "2024-06-10", "Work");
        api.create("Task L", 5, null, "Home");

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        assertEquals("1|Task K|1|2024-06-10|false|work\n2|Task L|5||false|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 1, "2024-07-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task M", 0, "2024-07-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task N", 6, "2024-07-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task O", 1, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}