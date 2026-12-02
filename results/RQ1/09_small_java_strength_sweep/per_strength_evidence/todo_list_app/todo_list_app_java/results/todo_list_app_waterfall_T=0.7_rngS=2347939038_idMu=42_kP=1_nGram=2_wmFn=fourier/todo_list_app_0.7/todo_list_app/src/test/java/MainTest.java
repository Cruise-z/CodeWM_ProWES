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
    public void testSetCompleted() {
        // Create a task
        int taskId = Main.API.create("Task to Complete", 1, "2024-01-10");

        // Mark task as completed
        Main.API.setCompleted(taskId, true);

        // List tasks to verify completion
        List<Main.TaskView> tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);

        // Mark task as incomplete
        Main.API.setCompleted(taskId, false);

        // List tasks to verify incompletion
        tasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertFalse(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.setCompleted(2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertFalse(incompleteTasks.get(0).completed);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List tasks with tag "Work"
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("work,urgent", workTasks.get(0).tagsCsv);

        // List tasks with tag "Home"
        List<Main.TaskView> homeTasks = Main.API.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("home", homeTasks.get(0).tagsCsv);
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10");
        Main.API.create("Task B", 5, null);

        // List tasks with priority between 2 and 4
        List<Main.TaskView> priorityTasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals(3, priorityTasks.get(0).priority);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10");
        Main.API.create("Task B", 5, "2024-01-15");

        // List tasks due between 2024-01-11 and 2024-01-14
        List<Main.TaskView> dueTasks = Main.API.list(null, null, null, null, "2024-01-14", "2024-01-11", null);
        assertTrue(dueTasks.isEmpty());

        // List tasks due between 2024-01-09 and 2024-01-11
        dueTasks = Main.API.list(null, null, null, null, "2024-01-11", "2024-01-09", null);
        assertEquals(1, dueTasks.size());
        assertEquals("2024-01-10", dueTasks.get(0).dueIso);
    }

    @Test
    public void testDefaultSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 1, "2024-01-15", "Personal");

        // List tasks to verify sorting
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-15", tasks.get(1).dueIso);
        assertEquals(1, tasks.get(1).priority);
        assertNull(tasks.get(2).dueIso);
        assertEquals(5, tasks.get(2).priority);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List tasks and summarize
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        // Verify summary
        assertEquals("1|Task A|3|2024-01-10|false|work,urgent\n2|Task B|5||false|home", summary);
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
            Main.API.create("Task A", 0, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 3, "invalid-date");
        });
        assertEquals("Invalid date format, must be ISO yyyy-MM-dd", exception.getMessage());

        // Test tag normalization
        int taskId = Main.API.create("Task A", 3, "2024-01-10", " Work ", " URGENT ");
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("work,urgent", tasks.get(0).tagsCsv);
    }
}