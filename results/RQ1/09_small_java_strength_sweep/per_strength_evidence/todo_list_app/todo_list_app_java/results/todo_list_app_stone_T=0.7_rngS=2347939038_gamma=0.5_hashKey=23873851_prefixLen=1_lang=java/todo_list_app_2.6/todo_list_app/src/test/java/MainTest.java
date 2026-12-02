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
    public void testCreateTask() {
        int taskId = api.create("Write Unit Tests", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Write Unit Tests", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 2, "2024-02-15", "Personal");
        api.edit(taskId, "Updated Title", 4, "2024-02-20", "Home", "Important");
        Main.TaskView task = api.list(false, null, null, null, null, null, null).get(0);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-20", task.dueIso);
        assertEquals("home,important,personal", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 5, null, "Cleanup");
        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete Me", 3, "2024-01-01");
        api.setCompleted(taskId, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        Main.TaskView task = completedTasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testListWithFilters() {
        api.create("High Priority", 5, "2024-01-10", "Work");
        api.create("Low Priority", 1, "2024-02-10", "Home");
        api.create("Medium Priority", 3, null, "Work");

        List<Main.TaskView> highPriorityWorkTasks = api.list(false, 5, 5, "Work", null, null, null);
        assertEquals(1, highPriorityWorkTasks.size());

        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertTrue(completedTasks.isEmpty());

        api.setCompleted(2, true);
        completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> dueBefore = api.list(false, null, null, null, "2024-01-15", null, null);
        assertEquals(2, dueBefore.size());

        List<Main.TaskView> dueAfter = api.list(false, null, null, null, null, "2024-01-10", null);
        assertEquals(2, dueAfter.size());

        List<Main.TaskView> priorityRange = api.list(false, 2, 4, null, null, null, null);
        assertEquals(1, priorityRange.size());

        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView firstTask = sortedTasks.get(0);
        Main.TaskView secondTask = sortedTasks.get(1);
        Main.TaskView thirdTask = sortedTasks.get(2);
        assertNotNull(firstTask.dueIso);
        assertNotNull(secondTask.dueIso);
        assertNull(thirdTask.dueIso);
        assertEquals("High Priority", thirdTask.title); // Null due dates come last
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task One", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task Two", 1, "2024-02-10", "Home");
        api.create("Task Three", 2, null, "Work");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = 
                "1|Task One|3|2024-01-10|false|urgent,work\n" +
                "2|Task Two|1|2024-02-10|true|home\n" +
                "3|Task Three|2||false|work";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationRules() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "Work");
        });
        assertEquals("Due date must be in ISO format yyyy-MM-dd.", exception.getMessage());

        int taskId = api.create("Valid Title", 3, "2024-01-10", "Work");
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "", null, null, "Work");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Valid Title", 0, null, "Work");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Valid Title", 6, null, "Work");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Valid Title", 3, "invalid-date", "Work");
        });
        assertEquals("Due date must be in ISO format yyyy-MM-dd.", exception.getMessage());

        api.create("Valid Title 2", 3, LocalDate.now().plusDays(1).toString());
        api.create("Valid Title 3", 3, LocalDate.now().minusDays(1).toString());
    }
}