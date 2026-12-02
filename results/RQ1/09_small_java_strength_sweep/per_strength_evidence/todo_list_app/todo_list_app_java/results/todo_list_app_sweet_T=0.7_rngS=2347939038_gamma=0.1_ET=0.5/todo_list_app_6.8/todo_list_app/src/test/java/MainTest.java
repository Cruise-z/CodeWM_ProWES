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
        int id = api.create("Example Task", 3, "2023-11-30", "Urgent", "Study");
        assertNotNull(api.findById(id));

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Example Task", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-11-30", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("study,urgent", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Example Task", 3, "2023-11-30", "Urgent", "Study");
        api.edit(id, "Updated Task", 4, "2023-12-31", "Updated Tag");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Updated Task", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-12-31", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("updated tag", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Example Task", 3, "2023-11-30", "Urgent", "Study");
        api.delete(id);
        assertTrue(api.findById(id).isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Example Task", 3, "2023-11-30", "Urgent", "Study");
        api.setCompleted(id, true);
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterTasks() {
        api.create("Task 1", 4, "2023-11-30", "Urgent", "Study");
        api.create("Task 2", 4, "2023-11-30", "Normal", "Study");
        api.create("Task 3", 4, "2023-11-30", "Normal", "Chores");

        List<Main.TaskView> filteredTasks = api.list(null, 4, 4, "Study", "2023-11-30", "2023-11-30", null);
        assertEquals(2, filteredTasks.size());

        filteredTasks.forEach(task -> assertEquals("Study", task.tagsCsv));
    }

    @Test
    public void testSortTasks() {
        api.create("Task 1", 4, "2023-11-30", "Urgent", "Study");
        api.create("Task 2", 4, "2023-11-30", "Normal", "Study");
        api.create("Task 3", 4, null, "Normal", "Chores");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("3|Task 3|4|null|false|Normal-Chores", createSummary(sortedTasks.get(0)));
        assertEquals("1|Task 1|4|2023-11-30|false|Normal-Urgent", createSummary(sortedTasks.get(1)));
        assertEquals("2|Task 2|4|2023-11-30|false|Normal-Study", createSummary(sortedTasks.get(2)));
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 4, "2023-11-30", "Urgent", "Study");
        api.create("Task 2", 4, "2023-11-30", "Normal", "Study");
        api.create("Task 3", 4, null, "Normal", "Chores");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals(
            "3|Task 3|4|null|false|Normal-Chores\n" +
            "1|Task 1|4|2023-11-30|false|Normal-Urgent\n" +
            "2|Task 2|4|2023-11-30|false|Normal-Study",
            summary
        );
    }

    private String createSummary(Main.TaskView taskView) {
        return String.format("%d|%s|%d|%s|%s|%s",
            taskView.id, taskView.title, taskView.priority,
            taskView.dueIso != null ? taskView.dueIso : "?",
            taskView.completed ? "T" : "F",
            taskView.tagsCsv.replace(", ", "-"));
    }
}