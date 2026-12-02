import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testCreateAndListTasks() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());
        assertEquals(taskId1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertFalse(tasks.get(0).completed);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);

        assertEquals(taskId2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertEquals("", tasks.get(1).dueIso); // null dueDate
        assertFalse(tasks.get(1).completed);
        assertEquals("home", tasks.get(1).tagsCsv);
    }

    @Test
    public void testEditTask() {
        // Create task
        int taskId = api.create("Task C", 2, "2024-02-15", "Personal");

        // Edit task
        api.edit(taskId, "Updated Task C", 4, "2024-03-01", "Important", "Updated");

        // Retrieve and verify updated task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(taskId, updatedTask.id);
        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-03-01", updatedTask.dueIso);
        assertFalse(updatedTask.completed);
        assertEquals("important,updated", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create tasks
        int taskId1 = api.create("Task D", 1, "2024-01-20", "Shopping");
        int taskId2 = api.create("Task E", 5, "2024-02-25", "Travel");

        // Delete a task
        api.delete(taskId1);

        // List tasks and verify deletion
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView remainingTask = tasks.get(0);
        assertEquals(taskId2, remainingTask.id);
    }

    @Test
    public void testSetCompleted() {
        // Create task
        int taskId = api.create("Task F", 3, "2024-03-10", "Work");

        // Mark task as completed
        api.setCompleted(taskId, true);

        // Retrieve and verify completed task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView completedTask = tasks.get(0);
        assertTrue(completedTask.completed);
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        int taskId1 = api.create("Task G", 2, "2024-04-05", "Personal");
        int taskId2 = api.create("Task H", 5, "2024-05-10", "Travel");
        api.setCompleted(taskId1, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId2, incompleteTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        int taskId1 = api.create("Task I", 1, "2024-06-15", "Shopping", "Personal");
        int taskId2 = api.create("Task J", 5, "2024-07-20", "Travel", "Vacation");
        int taskId3 = api.create("Task K", 3, "2024-08-25", "Work", "Personal");

        // List tasks by tag "personal"
        List<Main.TaskView> personalTasks = api.list(null, null, null, "personal", null, null, null);
        assertEquals(2, personalTasks.size());
        assertEquals(taskId1, personalTasks.get(0).id);
        assertEquals(taskId3, personalTasks.get(1).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        int taskId1 = api.create("Task L", 1, "2024-09-01", "Shopping");
        int taskId2 = api.create("Task M", 3, "2024-10-01", "Travel");
        int taskId3 = api.create("Task N", 5, "2024-11-01", "Work");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> filteredTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals(taskId2, filteredTasks.get(0).id);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        int taskId1 = api.create("Task O", 1, "2024-12-01", "Shopping");
        int taskId2 = api.create("Task P", 3, "2025-01-01", "Travel");
        int taskId3 = api.create("Task Q", 5, "2025-02-01", "Work");

        // List tasks due between 2024-12-01 and 2025-01-15
        List<Main.TaskView> filteredTasks = api.list(null, null, null, null, "2025-01-15", "2024-12-01", null);
        assertEquals(2, filteredTasks.size());
        assertEquals(taskId1, filteredTasks.get(0).id);
        assertEquals(taskId2, filteredTasks.get(1).id);
    }

    @Test
    public void testSortTasks() {
        // Create tasks
        api.create("Task R", 3, "2024-12-15", "Personal");
        api.create("Task S", 5, null, "Travel");
        api.create("Task T", 1, "2024-12-10", "Work");

        // List tasks and verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        assertEquals("Task S", tasks.get(0).title); // null dueDate comes first
        assertEquals("Task T", tasks.get(1).title); // earlier dueDate
        assertEquals("Task R", tasks.get(2).title); // later dueDate
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        int taskId1 = api.create("Task U", 2, "2024-12-20", "Shopping", "Personal");
        int taskId2 = api.create("Task V", 5, null, "Travel", "Vacation");
        api.setCompleted(taskId1, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        assertEquals(
                "1|Task U|2|2024-12-20|true|personal,shopping\n" +
                "2|Task V|5||false|travel,vacation", 
                summary
        );
    }

    @Test
    public void testValidationFailureScenarios() {
        // Test invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Test invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task W", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task X", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Y", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}