import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testTaskCreationAndRetrieval() {
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView taskA = findTaskViewById(tasks, id1);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertTrue(taskA.tagsCsv.contains("work"));
        assertTrue(taskA.tagsCsv.contains("urgent"));

        Main.TaskView taskB = findTaskViewById(tasks, id2);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertTrue(taskB.tagsCsv.contains("home"));
    }

    @Test
    public void testTaskEditing() {
        int id = Main.API.create("Task X", 4, "2023-12-01", "Project");

        Main.API.edit(id, "Updated Task", 3, "2023-12-15", "Updated Tag");

        Main.TaskView updatedTask = findTaskViewById(Main.API.list(null, null, null, null, null, null, null), id);

        assertNotNull(updatedTask);
        assertEquals("Updated Task", updatedTask.title);
        assertEquals(3, updatedTask.priority);
        assertEquals("2023-12-15", updatedTask.dueIso);
        assertTrue(updatedTask.tagsCsv.contains("updated tag"));
    }

    @Test
    public void testTaskDeletion() {
        int id = Main.API.create("Task Y", 2, "2023-11-01", "Personal");

        Main.API.delete(id);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertNull(findTaskViewById(tasks, id));
    }

    @Test
    public void testTaskCompletion() {
        int id = Main.API.create("Task Z", 3, "2023-10-01", "School");

        Main.API.setCompleted(id, true);

        Main.TaskView completedTask = findTaskViewById(Main.API.list(true, null, null, null, null, null, null), id);

        assertNotNull(completedTask);
        assertTrue(completedTask.completed);
    }

    @Test
    public void testTaskListingWithFiltersAndSorting() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2023-12-01", "Work", "Personal");

        List<Main.TaskView> tasks = Main.API.list(
                false,
                3,
                5,
                "work",
                "2024-01-15",
                null,
                null
        );

        assertEquals(1, tasks.size());
        Main.TaskView taskA = tasks.get(0);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertTrue(taskA.tagsCsv.contains("work"));
        assertTrue(taskA.tagsCsv.contains("urgent"));
    }

    @Test
    public void testTaskSummarization() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        String summary = Main.API.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Task A|3|2024-01-10|false|work,urgent",
                "2|Task B|5||false|home"
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work");
        });
        assertTrue(exception1.getMessage().contains("Title cannot be blank"));

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task X", 0, "2024-01-10", "Work");
        });
        assertTrue(exception2.getMessage().contains("Priority must be between 1 and 5"));

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task X", 6, "2024-01-10", "Work");
        });
        assertTrue(exception3.getMessage().contains("Priority must be between 1 and 5"));

        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task X", 3, "invalid-date", "Work");
        });
        assertTrue(exception4.getMessage().contains("Invalid date format, expected ISO yyyy-MM-dd"));
    }

    private Main.TaskView findTaskViewById(List<Main.TaskView> tasks, int id) {
        return tasks.stream()
                .filter(task -> task.id == id)
                .findFirst()
                .orElse(null);
    }
}