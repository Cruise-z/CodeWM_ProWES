import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Personal");
        api.create("Task D", 1, "2024-01-09", "Work", "Project");
        api.create("Task E", 4, "2024-01-09", "Home", "Chores");
        api.create("Task F", 5, "2024-01-09", "Work", "Meeting");
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[0]);
        // Since Main.main does nothing, we just assert true to confirm it runs without errors.
        assertTrue(true);
    }

    @Test
    public void testCrudOperations() {
        assertEquals(6, api.list(null, null, null, null, null, null, null).size());

        int newTaskId = api.create("Task G", 5, "2024-01-11", "Work", "Research");
        assertEquals(7, api.list(null, null, null, null, null, null, null).size());

        api.edit(newTaskId, "Task G Updated", 4, "2024-01-12", "Work", "Research", "Updated");
        List<Main.TaskView> updatedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, updatedTasks.stream().filter(task -> task.id == newTaskId && task.priority == 4).count());

        api.delete(newTaskId);
        assertEquals(6, api.list(null, null, null, null, null, null, null).size());
    }

    @Test
    public void testCompletionAndFilters() {
        api.setCompleted(2, true);

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(6, allTasks.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(4, workTasks.size());

        List<Main.TaskView> highPriorityTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(4, highPriorityTasks.size());
    }

    @Test
    public void testSorting() {
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        assertEquals(6, sortedTasks.size());
        assertEquals(4, sortedTasks.get(0).id);  // Task D, due 2024-01-09, priority 1
        assertEquals(6, sortedTasks.get(1).id);  // Task F, due 2024-01-09, priority 5
        assertEquals(3, sortedTasks.get(2).id);  // Task C, due 2024-01-09, priority 2
        assertEquals(5, sortedTasks.get(3).id);  // Task E, due 2024-01-09, priority 4
        assertEquals(1, sortedTasks.get(4).id);  // Task A, due 2024-01-10, priority 3
        assertNull(sortedTasks.get(5).dueIso);   // Task B, due null, priority 5
    }

    @Test
    public void testSummarize() {
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.join("\n",
                "1|Task A|3|2024-01-10|false|work,urgent",
                "2|Task B|5|null|true|home",
                "3|Task C|2|2024-01-09|false|work,personal",
                "4|Task D|1|2024-01-09|false|work,project",
                "5|Task E|4|2024-01-09|false|home,chores",
                "6|Task F|5|2024-01-09|false|work,meeting"
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testBoundaryConditionsAndExceptions() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-01");  // Invalid title
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task X", 6, "2024-01-01");  // Invalid priority
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task X", 3, "invalid-date");  // Invalid date
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Task Y", 3, "2024-01-01");  // Non-existent task
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(999, true);  // Non-existent task
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(999);  // Non-existent task
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.update(new Main.Task(999, "Task Y", false, 3, null, new TreeSet<>(Arrays.asList("Tag"))));  // Non-existent task
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.update(new Main.Task(1, "Task A", false, 6, null, new TreeSet<>(Arrays.asList("Tag"))));  // Invalid priority
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.update(new Main.Task(1, "Task A", false, 3, null, new TreeSet<>(Arrays.asList(""))));  // Invalid tag
        });
        assertEquals("Invalid tag format", exception.getMessage());
    }
}