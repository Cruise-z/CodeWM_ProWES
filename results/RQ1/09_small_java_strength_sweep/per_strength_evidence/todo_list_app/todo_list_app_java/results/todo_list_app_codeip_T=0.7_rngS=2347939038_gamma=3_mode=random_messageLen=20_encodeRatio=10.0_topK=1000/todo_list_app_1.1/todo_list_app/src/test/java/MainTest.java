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
    public void testCreateTask() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);

        int taskId2 = api.create("Task B", 5, null, "Home");
        assertEquals(2, taskId2);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 2, "2024-02-15", "Tag1");

        // Edit title and priority
        api.edit(taskId, "Updated Title", 4, null, "Tag2");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("tag1,tag2", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 1, "2024-03-20", "Cleanup");

        // Ensure task is present
        assertFalse(api.list(null, null, null, null, null, null, null).isEmpty());

        // Delete task
        api.delete(taskId);

        // Ensure task is deleted
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete Me", 3, "2024-04-25", "Important");

        // Mark task as completed
        api.setCompleted(taskId, true);
        Main.TaskView completedTask = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.completed);

        // Mark task as not completed
        api.setCompleted(taskId, false);
        Main.TaskView incompleteTask = api.list(false, null, null, null, null, null, null).get(0);
        assertFalse(incompleteTask.completed);
    }

    @Test
    public void testListTasksWithFiltersAndSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-03-15", "Home");
        api.create("Task C", 2, "2024-02-15", "Work");
        api.create("Task D", 1, null, "Misc");

        // Filter by tag and sort by default
        List<Main.TaskView> filteredTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, filteredTasks.size());
        assertEquals("Task C", filteredTasks.get(0).title);
        assertEquals("Task A", filteredTasks.get(1).title);

        // Filter by due date range
        List<Main.TaskView> dueRangeTasks = api.list(false, null, null, null, "2024-03-15", "2024-02-15", null);
        assertEquals(1, dueRangeTasks.size());
        assertEquals("Task C", dueRangeTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> priorityRangeTasks = api.list(false, 2, 4, null, null, null, null);
        assertEquals(2, priorityRangeTasks.size());
        assertEquals("Task A", priorityRangeTasks.get(0).title);
        assertEquals("Task C", priorityRangeTasks.get(1).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-03-15", "Home");
        api.setCompleted(1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|true|urgent,work\n2|Task B|5|2024-03-15|false|home", summary);
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority", 6, "2024-01-10", "Tag");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date", 3, "invalid-date", "Tag");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd", exception.getMessage());

        // Blank title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 3, "2024-01-10", "Tag");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }
}