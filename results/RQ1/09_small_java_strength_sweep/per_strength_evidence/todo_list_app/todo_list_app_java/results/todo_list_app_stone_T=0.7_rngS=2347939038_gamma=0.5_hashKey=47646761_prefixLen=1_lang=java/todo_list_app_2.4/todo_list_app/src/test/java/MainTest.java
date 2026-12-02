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
    public void testCreateAndRetrieveTask() {
        int taskId = api.create("Sample Task", 3, "2023-10-01", "work", "urgent");
        assertEquals(1, taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Sample Task", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2023-10-01", tasks.get(0).dueIso);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 2, "2023-09-01", "initialTag");
        api.edit(taskId, "Updated Title", 5, "2023-09-15", "updatedTag");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(5, tasks.get(0).priority);
        assertEquals("2023-09-15", tasks.get(0).dueIso);
        assertEquals("initialtag,updatedtag", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("TaskToDelete", 1, "2023-09-01", "deletable");
        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetTaskCompleted() {
        int taskId = api.create("CompleteMe", 4, "2023-09-01", "work");
        api.setCompleted(taskId, true);
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task 1", 3, "2023-09-01", "work");
        api.create("Task 2", 5, "2023-09-01", "urgent");
        api.setCompleted(2, true);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task 1", 3, "2023-09-01", "work", "urgent");
        api.create("Task 2", 5, "2023-09-01", "personal");
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task 1", 3, "2023-09-01", "work");
        api.create("Task 2", 5, "2023-09-01", "urgent");
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task 1", 3, "2023-09-01", "work");
        api.create("Task 2", 5, "2023-09-03", "urgent");
        List<Main.TaskView> dueBetweenTasks = api.list(null, null, null, null, "2023-09-03", "2023-09-01", null);
        assertEquals(2, dueBetweenTasks.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Task 1", 3, "2023-09-01", "work");
        api.create("Task 2", 5, "2023-09-01", "urgent");
        api.create("Task 3", 5, null, "personal");
        api.create("Task 4", 5, null, "leisure");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("urgent,work", tasks.get(0).tagsCsv); // Highest priority, due earliest
        assertEquals("personal,leisure", tasks.get(1).tagsCsv); // Same priority, due null, id earlier
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2023-09-01", "work");
        api.create("Task 2", 5, "2023-09-01", "urgent");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task 1|3|2023-09-01|false|work\n2|Task 2|5|2023-09-01|false|urgent", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "invalid-date", "tag");
        });
        assertTrue(exception.getMessage().startsWith("Title cannot be blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "invalid-date", "tag");
        });
        assertTrue(exception.getMessage().startsWith("Priority must be between 1 and 5"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "tag");
        });
        assertTrue(exception.getMessage().startsWith("Invalid ISO date format"));
    }
}