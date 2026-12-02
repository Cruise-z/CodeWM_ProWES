import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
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
    public void testCreateAndListTasks() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId1 && task.title.equals("Task A") && task.priority == 3 && task.dueIso.equals("2024-01-10") && task.tagsCsv.equals("urgent,work")));
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId2 && task.title.equals("Task B") && task.priority == 5 && task.dueIso == null && task.tagsCsv.equals("home")));
    }

    @Test
    public void testEditTask() {
        // Create a task
        int taskId = api.create("Task C", 2, "2024-02-15", "Personal");

        // Edit the task
        api.edit(taskId, "Updated Task C", 4, "2024-02-20", "Updated", "Important");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(taskId, updatedTask.id);
        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-20", updatedTask.dueIso);
        assertEquals("important,updated", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create tasks
        int taskId1 = api.create("Task D", 1, "2024-03-01", "Shopping");
        int taskId2 = api.create("Task E", 5, null, "Errands");

        // Delete a task
        api.delete(taskId1);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        assertFalse(tasks.stream().anyMatch(task -> task.id == taskId1));
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId2));
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int taskId = api.create("Task F", 3, "2024-04-10", "Work");

        // Set task as completed
        api.setCompleted(taskId, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);

        // Set task as not completed
        api.setCompleted(taskId, false);
        tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertFalse(tasks.get(0).completed);
    }

    @Test
    public void testFilterTasks() {
        // Create tasks
        api.create("Task G", 1, "2024-05-01", "Work");
        api.create("Task H", 2, "2024-05-02", "Work", "Urgent");
        api.create("Task I", 3, "2024-05-03", "Personal");
        api.create("Task J", 4, null, "Personal", "Important");
        api.create("Task K", 5, "2024-05-05", "Work");

        // Filter tasks by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter tasks by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(3, workTasks.size());

        // Filter tasks by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(3, priorityTasks.size());

        // Filter tasks by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-05-03", "2024-05-05", null);
        assertEquals(3, dueTasks.size());

        // Filter tasks by multiple criteria
        List<Main.TaskView> filteredTasks = api.list(null, 2, 4, "work", "2024-05-03", "2024-05-05", null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task H", filteredTasks.get(0).title);
    }

    @Test
    public void testSortTasks() {
        // Create tasks
        api.create("Task L", 1, "2024-06-01", "Work");
        api.create("Task M", 2, "2024-06-02", "Work", "Urgent");
        api.create("Task N", 3, "2024-06-03", "Personal");
        api.create("Task O", 4, null, "Personal", "Important");
        api.create("Task P", 5, "2024-06-05", "Work");

        // List tasks with default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions for default sorting (dueDate asc, nulls last, then priority desc, then id asc)
        assertEquals(5, tasks.size());
        assertEquals("Task L", tasks.get(0).title);
        assertEquals("Task M", tasks.get(1).title);
        assertEquals("Task N", tasks.get(2).title);
        assertEquals("Task P", tasks.get(3).title);
        assertEquals("Task O", tasks.get(4).title);
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task Q", 1, "2024-07-01", "Work");
        api.create("Task R", 2, "2024-07-02", "Work", "Urgent");
        api.create("Task S", 3, "2024-07-03", "Personal");
        api.create("Task T", 4, null, "Personal", "Important");
        api.create("Task U", 5, "2024-07-05", "Work");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Assertions for summary
        String expectedSummary = "1|Task Q|1|2024-07-01|false|\n" +
                               "2|Task R|2|2024-07-02|false|urgent\n" +
                               "3|Task S|3|2024-07-03|false|\n" +
                               "5|Task U|5|2024-07-05|false|\n" +
                               "4|Task T|4|null|false|important";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Test invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-08-01", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Test invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task V", 0, "2024-08-02", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task W", 6, "2024-08-03", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task X", 1, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Test valid input
        int taskId = api.create("Task Y", 5, "2024-08-05", "Work", "Important", "Urgent");
        assertNotNull(taskId);
    }
}