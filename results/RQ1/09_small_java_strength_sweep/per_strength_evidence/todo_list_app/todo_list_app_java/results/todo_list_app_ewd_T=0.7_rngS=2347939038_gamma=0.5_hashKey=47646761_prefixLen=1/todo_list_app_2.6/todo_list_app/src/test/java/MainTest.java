import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
    public void testCrudOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId2, "Task B Updated", 4, null, "Housework");

        // Verify edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task B Updated", tasks.get(1).title);
        assertEquals(4, tasks.get(1).priority);
        assertEquals("housework", tasks.get(1).tagsCsv);

        // Delete task
        api.delete(taskId1);

        // Verify deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-09", "Home");
        int taskId3 = api.create("Task C", 5, "2024-01-09", "Work", "Housework");

        // Mark tasks as completed
        api.setCompleted(taskId2, true);
        api.setCompleted(taskId3, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task A", workTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBefore = api.list(null, null, null, null, "2024-01-09", null, null);
        assertEquals(2, dueBefore.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-09", "Home");
        api.create("Task C", 5, null, "Work", "Housework");
        api.create("Task D", 5, "2024-01-09", "Work", "Housework");
        api.create("Task E", 5, "2024-01-09", "Work", "Housework");

        // List tasks with default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(5, tasks.size());
        assertEquals("Task C", tasks.get(0).title); // Null dueDate comes first
        assertEquals("Task D", tasks.get(1).title); // Same priority, lower id comes first
        assertEquals("Task E", tasks.get(2).title); // Same priority, lower id comes first
        assertEquals("Task B", tasks.get(3).title); // Same priority, lower id comes first
        assertEquals("Task A", tasks.get(4).title); // Latest dueDate
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 5, "2024-01-09", "Work", "Housework");

        // List tasks with default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        assertEquals("2|Task B|5|null|false|home\n3|Task C|5|2024-01-09|false|housework\n1|Task A|3|2024-01-10|false|work,urgent", summary);
    }
}