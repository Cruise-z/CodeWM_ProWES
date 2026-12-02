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
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-11-15", taskView.dueIso);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Read book", 2, "2023-11-20", "reading");

        api.edit(id, "Finish reading book", 1, "2023-11-25", "book", "completed");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("Finish reading book", taskView.title);
        assertEquals(1, taskView.priority);
        assertEquals("2023-11-25", taskView.dueIso);
        assertEquals("book,completed", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Clean room", 4, "2023-11-10");
        api.delete(id);
        assertTrue(api.findById(id).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Walk dog", 5, null);
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Task 1", 3, "2023-11-15");
        int id2 = api.create("Task 2", 4, "2023-11-20");

        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(id2, pendingTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        int id1 = api.create("Task 1", 3, "2023-11-15", "work");
        int id2 = api.create("Task 2", 4, "2023-11-20", "home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).id);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(id2, homeTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        int id1 = api.create("Task 1", 1, "2023-11-15");
        int id2 = api.create("Task 2", 3, "2023-11-20");
        int id3 = api.create("Task 3", 5, "2023-11-25");

        List<Main.TaskView> midPriorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, midPriorityTasks.size());
        assertEquals(id2, midPriorityTasks.get(0).id);
    }

    @Test
    public void testFilterByDueBounds() {
        int id1 = api.create("Task 1", 3, "2023-11-15");
        int id2 = api.create("Task 2", 4, "2023-11-20");
        int id3 = api.create("Task 3", 5, "2023-11-25");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2023-11-20", "2023-11-25", null);
        assertEquals(2, tasksBetweenDates.size());
        assertEquals(id2, tasksBetweenDates.get(0).id);
        assertEquals(id3, tasksBetweenDates.get(1).id);
    }

    @Test
    public void testDefaultSorting() {
        int id1 = api.create("Task 1", 3, "2023-11-15");
        int id2 = api.create("Task 2", 4, "2023-11-20");
        int id3 = api.create("Task 3", 5, null);
        int id4 = api.create("Task 4", 1, "2023-11-15");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(id4, tasks.get(0).id); // Highest priority among due dates
        assertEquals(id1, tasks.get(1).id); // Lower priority but same due date
        assertEquals(id2, tasks.get(2).id); // Lower priority but later date
        assertEquals(id3, tasks.get(3).id); // Null due date comes last
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task 1", 3, "2023-11-15", "work");
        int id2 = api.create("Task 2", 4, "2023-11-20", "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("%d|Task 1|3|2023-11-15|false|work\n%d|Task 2|4|2023-11-20|false|home", id1, id2);
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-11-15");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 6, "2023-11-15");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));
    }

    private Optional<Main.Task> findById(int id) {
        return api.repository.findById(id);
    }
}