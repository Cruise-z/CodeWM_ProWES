import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create valid task
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);

        // Create another valid task
        int taskId2 = api.create("Task B", 5, null, "home");
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-01-15", "Work", "Important");
        assertEquals("Updated Task A", api.list(null, null, null, null, null, null, null).get(0).title);
        assertEquals(4, api.list(null, null, null, null, null, null, null).get(0).priority);
        assertEquals("2024-01-15", api.list(null, null, null, null, null, null, null).get(0).dueIso);
        assertEquals("important,work", api.list(null, null, null, null, null, null, null).get(0).tagsCsv);

        // Delete task
        api.delete(taskId2);
        assertEquals(1, api.list(null, null, null, null, null, null, null).size());

        // Validation failures
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-20"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-20"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date"));
    }

    @Test
    void testCompletionAndFilters() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 5, "2024-01-01", "Work", "Personal");

        // Mark tasks as completed
        api.setCompleted(taskId2, true);
        api.setCompleted(taskId3, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());
        assertTrue(completedTasks.stream().allMatch(task -> task.completed));

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Updated Task A", workTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(null, 5, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());
        assertTrue(highPriorityTasks.stream().allMatch(task -> task.priority == 5));

        // Filter by due bounds
        List<Main.TaskView> dueBeforeJan20 = api.list(null, null, null, null, "2024-01-20", null, null);
        assertEquals(3, dueBeforeJan20.size());
    }

    @Test
    void testSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 5, "2024-01-01", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Default sorting: dueDate asc (nulls last), then priority desc, then id asc
        assertEquals(Arrays.asList(
                "3|Task C|5|2024-01-01|false|personal,work",
                "1|Updated Task A|3|2024-01-10|false|important,work",
                "2|Task B|5|null|false|home"
        ), api.summarize(tasks).lines().toList());
    }

    @Test
    void testSummarize() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("1|Task A|3|2024-01-10|false|important,work\n2|Task B|5|null|true|home", api.summarize(tasks));
    }
}