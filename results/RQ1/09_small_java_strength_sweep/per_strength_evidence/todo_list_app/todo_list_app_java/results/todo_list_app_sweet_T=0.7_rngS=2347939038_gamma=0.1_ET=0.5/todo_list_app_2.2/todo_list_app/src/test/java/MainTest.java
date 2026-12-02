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
        int id = api.create("Buy groceries", 3, "2023-11-15", "shopping", "errand");
        assertNotNull(api.findById(id));

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-11-15", taskView.dueIso);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Read book", 4, "2023-11-20", "leisure");
        api.edit(id, "Finish reading book", 5, "2023-11-25", "reading");

        Main.TaskView updatedTaskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, updatedTaskView.id);
        assertEquals("Finish reading book", updatedTaskView.title);
        assertEquals(5, updatedTaskView.priority);
        assertEquals("2023-11-25", updatedTaskView.dueIso);
        assertEquals("reading", updatedTaskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Walk dog", 2, "2023-11-18", "petcare");
        api.delete(id);

        assertTrue(api.findById(id).isEmpty());
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Call dentist", 1, "2023-11-19", "health");
        api.setCompleted(id, true);

        Main.TaskView completedTaskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(completedTaskView.completed);
    }

    @Test
    public void testFilterTasksByCompleted() {
        api.create("Task A", 3, "2023-11-15", "work");
        int idB = api.create("Task B", 5, null, "home");
        api.setCompleted(idB, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertFalse(incompleteTasks.get(0).completed);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Task A", 3, "2023-11-15", "work", "urgent");
        api.create("Task B", 5, null, "home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("work,urgent", workTasks.get(0).tagsCsv);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("home", homeTasks.get(0).tagsCsv);
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("Task A", 3, "2023-11-15", "work");
        api.create("Task B", 5, null, "home");

        List<Main.TaskView> priority3To5Tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3To5Tasks.size());

        List<Main.TaskView> priority4To5Tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, priority4To5Tasks.size());
        assertEquals(5, priority4To5Tasks.get(0).priority);
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task A", 3, "2023-11-15", "work");
        api.create("Task B", 5, "2023-11-20", "home");

        List<Main.TaskView> tasksBefore20231119 = api.list(null, null, null, null, "2023-11-19", null, null);
        assertEquals(1, tasksBefore20231119.size());
        assertEquals("2023-11-15", tasksBefore20231119.get(0).dueIso);

        List<Main.TaskView> tasksAfter20231119 = api.list(null, null, null, null, null, "2023-11-19", null);
        assertEquals(1, tasksAfter20231119.size());
        assertEquals("2023-11-20", tasksAfter20231119.get(0).dueIso);
    }

    @Test
    public void testSortTasksDefaultComparator() {
        api.create("Task A", 3, "2023-11-15", "work");
        api.create("Task B", 5, "2023-11-20", "home");
        api.create("Task C", 4, null, "leisure");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2023-11-15", tasks.get(0).dueIso);
        assertEquals("2023-11-20", tasks.get(1).dueIso);
        assertNull(tasks.get(2).dueIso);
        assertEquals(5, tasks.get(1).priority);
        assertEquals(4, tasks.get(2).priority);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2023-11-15", "work");
        api.create("Task B", 5, null, "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2023-11-15|false|work\n2|Task B|5||false|home", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-11-15", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2023-11-15", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2023-11-15", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());
    }

    private Optional<Main.Task> findById(int id) {
        return api.repository.findById(id);
    }
}