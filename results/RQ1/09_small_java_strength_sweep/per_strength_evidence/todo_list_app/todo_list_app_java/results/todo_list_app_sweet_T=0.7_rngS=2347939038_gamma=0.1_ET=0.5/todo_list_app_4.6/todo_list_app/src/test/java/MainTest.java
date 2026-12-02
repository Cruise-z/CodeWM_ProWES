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
    public void testCreateAndRetrieveTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Task A", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertFalse(task.completed);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task A", 4, "2024-02-10", "Updated Work", "Updated Urgent");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Updated Task A", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-10", task.dueIso);
        assertEquals("updated urgent,updated work", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 4, "2024-02-10", "Home", "Normal");
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id1, incompleteTasks.get(0).id);

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
        assertEquals(id2, completeTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 4, "2024-02-10", "Home", "Normal");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 4, "2024-02-10", "Home", "Normal");
        api.create("Task C", 5, "2024-03-10", "Study", "Urgent");

        List<Main.TaskView> midPriorityTasks = api.list(null, 3, 4, null, null, null, null);
        assertEquals(2, midPriorityTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 4, "2024-02-10", "Home", "Normal");
        api.create("Task C", 5, "2024-03-10", "Study", "Urgent");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2024-02-15", "2024-02-09", null);
        assertEquals(1, tasksBetweenDates.size());
        assertEquals("Task B", tasksBetweenDates.get(0).title);
    }

    @Test
    public void testSortingTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 4, null, "Home", "Normal");
        api.create("Task C", 4, "2024-02-10", "Study", "Urgent");
        api.create("Task D", 4, "2024-02-10", "Travel", "Normal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals("Task B", tasks.get(0).title);
        assertEquals("Task A", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);
        assertEquals("Task D", tasks.get(3).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 4, null, "Home", "Normal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n" +
                                "2|Task B|4|null|false|home,normal";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailure() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 6, "invalid-date", "Invalid Tag");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank") ||
                   exception.getMessage().contains("Priority must be between 1 and 5") ||
                   exception.getMessage().contains("Invalid date format, expected yyyy-MM-dd"));
    }
}