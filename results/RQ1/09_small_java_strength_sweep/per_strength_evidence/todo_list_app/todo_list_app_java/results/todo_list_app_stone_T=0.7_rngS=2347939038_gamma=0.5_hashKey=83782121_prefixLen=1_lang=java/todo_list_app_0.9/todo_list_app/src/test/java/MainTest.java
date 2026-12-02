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
    public void testCreateAndListTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", taskToString(tasks.get(0)));
        assertEquals("2|Task B|5||false|home", taskToString(tasks.get(1)));
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task C", 2, "2023-12-12", "Personal");

        api.edit(taskId, "Updated Task C", 4, "2023-12-15", "Important", "Fun");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("1|Updated Task C|4|2023-12-15|false|fun,important,personal", taskToString(updatedTask));
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task D", 1, "2024-02-20", "Travel");

        api.delete(taskId);

        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task E", 5, "2024-03-15", "Project");

        api.setCompleted(taskId, true);

        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("1|Task E|5|2024-03-15|true|project", taskToString(completedTask));
    }

    @Test
    public void testFilterTasks() {
        api.create("Task F", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task G", 5, "2024-01-11", "Home");
        api.create("Task H", 2, null, "Personal");

        List<Main.TaskView> filteredTasks = api.list(false, 3, 5, "work", "2024-01-11", "2024-01-10", null);

        assertEquals(1, filteredTasks.size());
        assertEquals("1|Task F|3|2024-01-10|false|urgent,work", taskToString(filteredTasks.get(0)));
    }

    @Test
    public void testSortTasks() {
        api.create("Task I", 5, "2024-02-15", "Travel");
        api.create("Task J", 3, "2024-02-15", "Work");
        api.create("Task K", 3, null, "Home");
        api.create("Task L", 1, "2024-02-14", "Personal");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        assertEquals("4|Task L|1|2024-02-14|false|personal", taskToString(sortedTasks.get(0)));
        assertEquals("1|Task I|5|2024-02-15|false|travel", taskToString(sortedTasks.get(1)));
        assertEquals("2|Task J|3|2024-02-15|false|work", taskToString(sortedTasks.get(2)));
        assertEquals("3|Task K|3||false|home", taskToString(sortedTasks.get(3)));
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task M", 4, "2024-01-10", "Work", "Urgent");
        api.create("Task N", 5, "2024-01-11", "Home");
        api.create("Task O", 2, null, "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "3|Task O|2||false|personal\n" +
                               "1|Task M|4|2024-01-10|false|urgent,work\n" +
                               "2|Task N|5|2024-01-11|false|home";

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task P", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Q", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task R", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }

    private String taskToString(Main.TaskView task) {
        return String.format("%d|%s|%d|%s|%s|%s",
                task.id,
                task.title,
                task.priority,
                task.dueIso != null ? task.dueIso : "",
                task.completed ? "true" : "false",
                task.tagsCsv);
    }
}