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
    public void testFilterByCompleted() {
        int id1 = api.create("Task 1", 3, "2023-11-15", "work");
        int id2 = api.create("Task 2", 2, "2023-11-16", "home");

        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id1, incompleteTasks.get(0).id);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        int id1 = api.create("Task 1", 3, "2023-11-15", "work");
        int id2 = api.create("Task 2", 2, "2023-11-16", "home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).id);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(id2, homeTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task 1", 1, "2023-11-15", "low");
        api.create("Task 2", 3, "2023-11-16", "medium");
        api.create("Task 3", 5, "2023-11-17", "high");

        List<Main.TaskView> mediumHighTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, mediumHighTasks.size());
        assertEquals(3, mediumHighTasks.get(0).priority);
        assertEquals(5, mediumHighTasks.get(1).priority);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task 1", 3, "2023-11-15", "work");
        api.create("Task 2", 2, "2023-11-16", "home");
        api.create("Task 3", 4, "2023-11-17", "shopping");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2023-11-16", "2023-11-17", null);
        assertEquals(2, tasksBetweenDates.size());
        assertEquals("2023-11-16", tasksBetweenDates.get(0).dueIso);
        assertEquals("2023-11-17", tasksBetweenDates.get(1).dueIso);
    }

    @Test
    public void testDefaultSorting() {
        api.create("Task 1", 3, "2023-11-15", "work");
        api.create("Task 2", 2, null, "home");
        api.create("Task 3", 4, "2023-11-15", "shopping");
        api.create("Task 4", 5, "2023-11-15", "leisure");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task 4", tasks.get(0).title); // Highest priority
        assertEquals("Task 3", tasks.get(1).title); // Same priority as Task 4, but lower ID
        assertEquals("Task 1", tasks.get(2).title); // Same due date as Task 3, but lower priority
        assertEquals("Task 2", tasks.get(3).title); // Null due date, comes last
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2023-11-15", "work");
        api.create("Task 2", 2, null, "home");

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        String expectedSummary = 
            "1|Task 1|3|2023-11-15|false|work\n" +
            "2|Task 2|2||false|home";

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailure() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 6, "invalid-date", "invalid-tag");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank") ||
                   exception.getMessage().contains("Priority must be between 1 and 5") ||
                   exception.getMessage().contains("Invalid date format"));
    }
}