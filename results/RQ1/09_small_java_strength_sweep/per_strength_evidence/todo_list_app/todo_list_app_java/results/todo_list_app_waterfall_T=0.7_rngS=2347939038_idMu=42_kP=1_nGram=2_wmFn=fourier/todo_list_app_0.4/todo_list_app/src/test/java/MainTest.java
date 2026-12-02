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
    public void testCreateAndListTasks() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Verify tasks
        assertEquals(2, tasks.size());
        assertEquals(taskId1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("home", tasks.get(0).tagsCsv);
        assertEquals(taskId2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertNull(tasks.get(1).dueIso);
        assertEquals("", tasks.get(1).tagsCsv);
    }

    @Test
    public void testEditTask() {
        // Create a task
        int taskId = Main.API.create("Initial Title", 2, "2024-01-15", "Initial Tag");

        // Edit the task
        Main.API.edit(taskId, "Updated Title", 4, "2024-01-20", "Updated Tag");

        // List tasks to verify update
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(taskId, tasks.get(0).id);
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-01-20", tasks.get(0).dueIso);
        assertEquals("updated tag", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int taskId = Main.API.create("Task to Delete", 1, "2024-01-10");

        // Delete the task
        Main.API.delete(taskId);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompletedAndFilterByCompleted() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10");
        int taskId2 = Main.API.create("Task B", 5, null);

        // Mark one task as completed
        Main.API.setCompleted(taskId1, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId2, incompleteTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List tasks by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Work", workTasks.get(0).tagsCsv);

        List<Main.TaskView> homeTasks = Main.API.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("home", homeTasks.get(0).tagsCsv);
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        Main.API.create("Task A", 1, "2024-01-10");
        Main.API.create("Task B", 3, "2024-01-15");
        Main.API.create("Task C", 5, "2024-01-20");

        // List tasks by priority range
        List<Main.TaskView> priority2to4Tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(1, priority2to4Tasks.size());
        assertEquals(3, priority2to4Tasks.get(0).priority);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10");
        Main.API.create("Task B", 5, "2024-01-15");
        Main.API.create("Task C", 2, "2024-01-20");

        // List tasks by due bounds
        List<Main.TaskView> dueBetween12To18 = Main.API.list(null, null, null, null, "2024-01-18", "2024-01-12", null);
        assertEquals(2, dueBetween12To18.size());
        assertEquals("2024-01-15", dueBetween12To18.get(0).dueIso);
        assertEquals("2024-01-20", dueBetween12To18.get(1).dueIso);
    }

    @Test
    public void testSortTasks() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10");
        Main.API.create("Task B", 5, null);
        Main.API.create("Task C", 3, "2024-01-20");
        Main.API.create("Task D", 1, "2024-01-10");

        // List tasks with default sort order
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals(1, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(1).dueIso);
        assertEquals(3, tasks.get(1).priority);
        assertEquals("2024-01-20", tasks.get(2).dueIso);
        assertNull(tasks.get(3).dueIso);
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|work\n2|Task B|5|null|false|home", summary);
    }

    @Test
    public void testValidation() {
        // Test invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Test invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 6, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Test duplicate tags
        int taskId = Main.API.create("Task A", 3, "2024-01-10", "Duplicate", "duplicate");
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("duplicate", tasks.get(0).tagsCsv);
    }
}