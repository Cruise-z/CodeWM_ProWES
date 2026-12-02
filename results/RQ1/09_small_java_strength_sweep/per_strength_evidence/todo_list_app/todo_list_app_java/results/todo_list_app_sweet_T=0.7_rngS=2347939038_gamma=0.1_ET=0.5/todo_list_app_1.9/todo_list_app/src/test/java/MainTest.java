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
        int id = api.create("Call dentist", 1, "2023-11-10", "health");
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

        List<Main.TaskView> tasksDueBetween = api.list(null, null, null, null, "2023-11-20", "2023-11-15", null);
        assertEquals(2, tasksDueBetween.size());

        List<Main.TaskView> tasksDueOnOrAfter = api.list(null, null, null, null, null, "2023-11-20", null);
        assertEquals(1, tasksDueOnOrAfter.size());
        assertEquals("2023-11-20", tasksDueOnOrAfter.get(0).dueIso);
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2023-11-15", "work");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 4, "2023-11-15", "health");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("health", sortedTasks.get(0).tagsCsv); // Highest priority
        assertEquals("work", sortedTasks.get(1).tagsCsv); // Same priority, earlier due date
        assertEquals("home", sortedTasks.get(2).tagsCsv); // Null due date, lowest priority

        List<Main.TaskView> reverseSortedTasks = api.list(null, null, null, null, null, null, "priority,asc");
        assertEquals("home", reverseSortedTasks.get(0).tagsCsv); // Lowest priority
        assertEquals("work", reverseSortedTasks.get(1).tagsCsv); // Same priority, earlier due date
        assertEquals("health", reverseSortedTasks.get(2).tagsCsv); // Highest priority
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2023-11-15", "work");
        api.create("Task B", 5, null, "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("3|Task A|3|2023-11-15|false|work\n4|Task B|5||false|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-11-15", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2023-11-15", "home");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 2, "invalid-date", "shopping");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());
    }
}