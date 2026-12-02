import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testCreateTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id1);

        int id2 = api.create("Task B", 5, null, "Home");
        assertEquals(2, id2);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task C", 2, "2024-02-15", "Personal");
        api.edit(id, "Updated Task C", 4, "2024-03-15", "Important");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task C", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-03-15", task.dueIso);
        assertEquals("important", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task D", 1, "2024-04-20", "Shopping");
        api.delete(id);

        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task E", 5, "2024-05-25", "Travel");
        api.setCompleted(id, true);

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testListTasks() {
        api.create("Task F", 3, "2024-06-15", "Work");
        api.create("Task G", 1, "2024-06-14", "Home");
        api.create("Task H", 5, null, "Shopping");

        List<Main.TaskView> tasks = api.list(false, 1, 5, null, "2024-06-16", "2024-06-13", null);
        assertEquals(3, tasks.size());

        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, tasks.size());

        api.setCompleted(1, true);
        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task I", 3, "2024-07-10", "Work");
        api.create("Task J", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task I|3|2024-07-10|false|work\n2|Task J|5||false|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-08-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task K", 0, "2024-08-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task L", 6, "2024-08-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task M", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }

    @Test
    public void testSortTasks() {
        api.create("Task N", 3, "2024-09-10", "Work");
        api.create("Task O", 5, "2024-09-10", "Home");
        api.create("Task P", 1, null, "Shopping");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, "dueIso,priority,id");
        assertEquals("3|Task P|1||false|shopping\n1|Task N|3|2024-09-10|false|work\n2|Task O|5|2024-09-10|false|home", api.summarize(tasks));

        tasks = api.list(null, null, null, null, null, null, "-dueIso,-priority,-id");
        assertEquals("2|Task O|5|2024-09-10|false|home\n1|Task N|3|2024-09-10|false|work\n3|Task P|1||false|shopping", api.summarize(tasks));
    }
}