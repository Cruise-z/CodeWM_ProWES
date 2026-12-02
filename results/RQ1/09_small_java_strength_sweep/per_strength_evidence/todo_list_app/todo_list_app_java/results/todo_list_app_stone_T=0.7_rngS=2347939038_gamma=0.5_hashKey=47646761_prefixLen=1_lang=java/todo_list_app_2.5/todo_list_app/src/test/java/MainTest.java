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
        api.edit(taskId, "Updated Title", 5, "2023-09-02", "updatedTag");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(5, tasks.get(0).priority);
        assertEquals("2023-09-02", tasks.get(0).dueIso);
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
        api.create("Task 1", 1, "2023-09-01", "work");
        api.create("Task 2", 2, "2023-09-02", "personal");
        api.setCompleted(1, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task 1", 1, "2023-09-01", "work", "urgent");
        api.create("Task 2", 2, "2023-09-02", "personal", "leisure");
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        List<Main.TaskView> personalTasks = api.list(null, null, null, "personal", null, null, null);
        assertEquals(1, personalTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task 1", 1, "2023-09-01", "work");
        api.create("Task 2", 3, "2023-09-02", "personal");
        api.create("Task 3", 5, "2023-09-03", "shopping");
        List<Main.TaskView> priority1to3Tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, priority1to3Tasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task 1", 1, "2023-09-01", "work");
        api.create("Task 2", 2, "2023-09-03", "personal");
        List<Main.TaskView> dueBetweenTasks = api.list(null, null, null, null, "2023-09-03", "2023-09-01", null);
        assertEquals(2, dueBetweenTasks.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Task 1", 1, "2023-09-03", "work");
        api.create("Task 2", 5, "2023-09-01", "personal");
        api.create("Task 3", 5, null, "shopping");
        api.create("Task 4", 5, "2023-09-01", "shopping");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task 2", tasks.get(0).title); // Higher priority and earlier due date
        assertEquals("Task 4", tasks.get(1).title); // Same priority and due date, lower id
        assertEquals("Task 1", tasks.get(2).title); // Same priority, later due date
        assertEquals("Task 3", tasks.get(3).title); // Same priority, null due date
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 1, "2023-09-01", "work");
        api.create("Task 2", 5, "2023-09-03", "personal", "fun");
        api.setCompleted(2, true);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task 1|1|2023-09-01|false|work\n2|Task 2|5|2023-09-03|true|fun,personal", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-09-01", "work");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2023-09-01", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "work");
        });
        assertEquals("Invalid ISO date format: invalid-date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Nonexistent Task", 5, "2023-09-01", "work");
        });
        assertEquals("Task not found with id: 999", exception.getMessage());
    }
}