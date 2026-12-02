import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs are unique and incrementing
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        Main.API.edit(taskId1, "Updated Task A", 2, "2024-01-15", "Personal");

        // Retrieve tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Validate task details after edit
        assertEquals(2, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("2024-01-15", tasks.get(0).dueIso);
        assertEquals("personal", tasks.get(0).tagsCsv);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertNull(tasks.get(1).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);

        // Delete task
        Main.API.delete(taskId1);
        tasks = Main.API.list(null, null, null, null, null, null, null);

        // Validate task is deleted
        assertEquals(1, tasks.size());
        assertEquals("Task B", tasks.get(0).title);

        // Attempt to edit deleted task
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(taskId1, "Should Fail", 3, null, "Failed Tag");
        });
        assertEquals("Task not found", exception.getMessage());

        // Attempt to set completed status for deleted task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.setCompleted(taskId1, true);
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    public void testCompletionToggleAndFiltering() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // Toggle completion
        Main.API.setCompleted(taskId1, true);

        // Filter by completed status
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task A", completedTasks.get(0).title);

        List<Main.TaskView> pendingTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals("Task B", pendingTasks.get(0).title);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task A", workTasks.get(0).title);

        List<Main.TaskView> homeTasks = Main.API.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("Task B", homeTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> priority3to5Tasks = Main.API.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3to5Tasks.size());

        List<Main.TaskView> priority5Tasks = Main.API.list(null, 5, 5, null, null, null, null);
        assertEquals(1, priority5Tasks.size());
        assertEquals("Task B", priority5Tasks.get(0).title);

        // Filter by due bounds
        List<Main.TaskView> dueBefore20240115Tasks = Main.API.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(2, dueBefore20240115Tasks.size());

        List<Main.TaskView> dueAfter20240109Tasks = Main.API.list(null, null, null, null, null, "2024-01-09", null);
        assertEquals(2, dueAfter20240109Tasks.size());

        List<Main.TaskView> specificDueTasks = Main.API.list(null, null, null, null, "2024-01-10", "2024-01-10", null);
        assertEquals(1, specificDueTasks.size());
        assertEquals("Task A", specificDueTasks.get(0).title);
    }

    @Test
    public void testSorting() {
        // Create tasks with varying attributes
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-09", "Personal");
        Main.API.create("Task D", 5, "2024-01-09", "Home");

        // List all tasks with default sorting (dueDate asc, nulls last, priority desc, id asc)
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Validate sorting order
        assertEquals(4, tasks.size());
        assertEquals("Task C", tasks.get(0).title); // earliest due date, highest priority
        assertEquals("Task D", tasks.get(1).title); // same due date, higher priority
        assertEquals("Task A", tasks.get(2).title); // later due date
        assertEquals("Task B", tasks.get(3).title); // no due date, last

        // List all tasks with custom sorting (e.g., by priority desc)
        List<Main.TaskView> tasksByPriority = Main.API.list(null, null, null, null, null, null, "priority desc");

        // Validate custom sorting order
        assertEquals(4, tasksByPriority.size());
        assertEquals("Task B", tasksByPriority.get(0).title); // highest priority
        assertEquals("Task D", tasksByPriority.get(1).title); // second highest priority
        assertEquals("Task A", tasksByPriority.get(2).title); // third highest priority
        assertEquals("Task C", tasksByPriority.get(3).title); // lowest priority
    }

    @Test
    public void testValidation() {
        // Validate invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(null, 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid due date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Validate tag normalization
        int taskId = Main.API.create("Task A", 3, "2024-01-10", " Work ", " URGENT ", "Duplicate", "duplicate");
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals("duplicate,urgent,work", task.tagsCsv);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List tasks and summarize
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        // Validate summary format
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|false|home", summary);
    }
}