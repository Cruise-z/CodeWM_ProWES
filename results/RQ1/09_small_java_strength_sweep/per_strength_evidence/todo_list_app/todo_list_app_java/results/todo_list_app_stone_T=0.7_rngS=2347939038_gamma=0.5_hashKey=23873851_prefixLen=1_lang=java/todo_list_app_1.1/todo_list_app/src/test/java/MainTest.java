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
    public void testCreateAndRetrieveTask() {
        int taskId = api.create("Buy groceries", 3, "2023-10-15", "shopping", "home");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-10-15", taskView.dueIso);
        assertEquals("home,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Read book", 2, "2023-10-20", "reading");
        api.edit(taskId, "Finish reading book", 1, "2023-10-25", "book", "completed");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Finish reading book", taskView.title);
        assertEquals(1, taskView.priority);
        assertEquals("2023-10-25", taskView.dueIso);
        assertEquals("book,completed", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Watch movie", 4, "2023-10-21", "entertainment");
        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int taskId = api.create("Go for walk", 5, "2023-10-22", "health");
        api.setCompleted(taskId, true);
        Main.TaskView taskView = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterTasksByPriority() {
        api.create("High priority task", 5, "2023-10-10", "important");
        api.create("Low priority task", 1, "2023-10-11", "low");
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals("High priority task", highPriorityTasks.get(0).title);
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Meeting", 3, "2023-10-12", "meeting", "work");
        api.create("Shopping", 2, "2023-10-13", "shopping");
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Meeting", workTasks.get(0).title);
    }

    @Test
    public void testSortTasksDefaultOrder() {
        api.create("Task C", 3, "2023-10-14", "c");
        api.create("Task A", 5, "2023-10-12", "a");
        api.create("Task B", 3, "2023-10-13", "b");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2023-10-14", "tag1");
        api.create("Task 2", 2, "2023-10-13", "tag2");
        api.create("Task 3", 1, null, "tag3");
        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        assertEquals("1|Task 1|3|2023-10-14|false|tag1\n" +
                     "2|Task 2|2|2023-10-13|false|tag2\n" +
                     "3|Task 3|1|null|false|tag3", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-10-14", "tag");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2023-10-14", "tag");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "tag");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}