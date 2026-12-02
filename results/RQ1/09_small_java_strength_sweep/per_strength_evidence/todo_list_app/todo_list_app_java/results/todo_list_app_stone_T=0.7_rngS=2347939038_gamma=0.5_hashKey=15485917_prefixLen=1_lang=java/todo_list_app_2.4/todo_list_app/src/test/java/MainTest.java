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
        int id = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        Main.API.edit(id, "Updated Task A", 4, "2024-02-01", "Updated Work");

        Main.TaskView updatedTask = findTaskViewById(Main.API.list(null, null, null, null, null, null, null), id);
        assertNotNull(updatedTask);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-01", updatedTask.dueIso);
        assertTrue(updatedTask.tagsCsv.contains("updated work"));
    }

    @Test
    public void testTaskDeletion() {
        int id = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        Main.API.delete(id);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertNull(findTaskViewById(tasks, id));
    }

    @Test
    public void testTaskCompletion() {
        int id = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        Main.API.setCompleted(id, true);

        Main.TaskView completedTask = findTaskViewById(Main.API.list(true, null, null, null, null, null, null), id);
        assertNotNull(completedTask);
        assertTrue(completedTask.completed);
    }

    @Test
    public void testTaskListingWithFilters() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, "2024-02-01", "Home");
        Main.API.create("Task C", 4, "2024-02-01", "Work", "Personal");

        List<Main.TaskView> filteredTasks = Main.API.list(
                false,
                3,
                5,
                "work",
                "2024-02-01",
                "2024-01-01",
                null
        );

        assertEquals(1, filteredTasks.size());
        Main.TaskView taskA = filteredTasks.get(0);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.title);
        assertFalse(taskA.completed);
    }

    @Test
    public void testTaskListingWithSort() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 4, "2024-02-01", "Work", "Personal");

        List<Main.TaskView> sortedTasks = Main.API.list(
                null,
                null,
                null,
                null,
                null,
                null,
                null
        );

        assertEquals(3, sortedTasks.size());
        assertEquals("Task B", sortedTasks.get(0).title); // Null due date last
        assertEquals("Task A", sortedTasks.get(1).title); // Lower priority
        assertEquals("Task C", sortedTasks.get(2).title); // Higher priority
    }

    @Test
    public void testTaskSummary() {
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
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be blank", e.getMessage());

        e = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", e.getMessage());

        e = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", e.getMessage());

        e = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(e.getMessage().contains("Invalid date format, expected ISO yyyy-MM-dd"));

        e = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(1, "", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Task not found", e.getMessage());
    }

    private Main.TaskView findTaskViewById(List<Main.TaskView> tasks, int id) {
        for (Main.TaskView task : tasks) {
            if (task.id == id) {
                return task;
            }
        }
        return null;
    }
}