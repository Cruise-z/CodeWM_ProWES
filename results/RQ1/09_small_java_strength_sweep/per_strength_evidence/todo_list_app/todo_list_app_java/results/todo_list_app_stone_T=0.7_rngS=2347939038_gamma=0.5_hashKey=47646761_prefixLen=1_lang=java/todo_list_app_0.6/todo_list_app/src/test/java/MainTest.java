import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-01-15", "Work", "Important");

        // Verify edit
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());
        Main.TaskView updatedTaskA = taskViews.stream().filter(tv -> tv.id == taskId1).findFirst().orElseThrow();
        assertEquals("Updated Task A", updatedTaskA.title);
        assertEquals(4, updatedTaskA.priority);
        assertEquals("2024-01-15", updatedTaskA.dueIso);
        assertEquals("important,work", updatedTaskA.tagsCsv);

        // Delete task
        api.delete(taskId2);
        taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());

        // Verify deletion
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId2, "This should fail", 3, "2024-01-20"));
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-09", "Home", "Personal");

        // Mark tasks as completed
        api.setCompleted(taskId2, true);
        api.setCompleted(taskId3, true);

        // Filter by completion
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());
        assertTrue(completedTasks.stream().allMatch(task -> task.completed));

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Updated Task A", workTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals("Updated Task A", priorityTasks.get(0).title);

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-10", "2024-01-09", null);
        assertEquals(2, dueTasks.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Home", "Personal");

        // List tasks with default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task C", tasks.get(0).title); // due date 2024-01-09
        assertEquals("Task A", tasks.get(1).title); // due date 2024-01-10
        assertEquals("Task B", tasks.get(2).title); // no due date

        // List tasks with custom sorting (ascending by priority)
        tasks = api.list(null, null, null, null, null, null, "priority asc");
        assertEquals(3, tasks.size());
        assertEquals("Task C", tasks.get(0).title); // priority 2
        assertEquals("Task A", tasks.get(1).title); // priority 3
        assertEquals("Task B", tasks.get(2).title); // priority 5
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Home", "Personal");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Updated Task A|4|2024-01-15|false|important,work",
                "2|Task B|5|null|true|home",
                "3|Task C|2|2024-01-09|true|personal,home"
        );
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Test invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-10", "Work", "Urgent"));

        // Test invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work", "Urgent"));

        // Test invalid date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work", "Urgent"));

        // Test tag normalization
        int taskId = api.create("Task A", 3, "2024-01-10", "  Work  ", "  Urgent  ");
        List<Main.TaskView> taskViews = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("work,urgent", taskViews.get(0).tagsCsv);
    }
}