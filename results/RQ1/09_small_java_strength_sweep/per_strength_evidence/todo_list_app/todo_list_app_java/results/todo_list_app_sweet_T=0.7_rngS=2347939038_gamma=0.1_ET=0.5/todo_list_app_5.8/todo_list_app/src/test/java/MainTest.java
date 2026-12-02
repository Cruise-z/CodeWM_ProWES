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
        int id = api.create("Buy groceries", 3, "2023-11-30", "shopping", "errand");
        assertNotNull(api.findById(id));

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.getId());
        assertEquals("Buy groceries", taskView.getTitle());
        assertEquals(3, taskView.getPriority());
        assertEquals("2023-11-30", taskView.getDueIso());
        assertEquals("errand,shopping", taskView.getTagsCsv());
        assertFalse(taskView.isCompleted());
    }

    @Test
    public void testEditTask() {
        int id = api.create("Walk the dog", 4, "2023-12-01", "petcare");
        api.edit(id, "Walk the cats", 4, "2023-12-02", "petcare", "cats");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.getId());
        assertEquals("Walk the cats", taskView.getTitle());
        assertEquals(4, taskView.getPriority());
        assertEquals("2023-12-02", taskView.getDueIso());
        assertEquals("cats,petcare", taskView.getTagsCsv());
        assertFalse(taskView.isCompleted());
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Schedule meeting", 2, "2023-11-30", "work");
        api.delete(id);

        assertTrue(api.findById(id).isEmpty());
        assertEquals(0, api.list(null, null, null, null, null, null, null).size());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Finish assignment", 4, "2023-11-30", "homework");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.isCompleted());
    }

    @Test
    public void testListTasksWithFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> filteredTasks = api.list(false, 3, 5, "work", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task A", filteredTasks.get(0).getTitle());
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 4, "2024-01-09", "Urgent");
        api.create("Task C", 4, "2024-01-09", "Normal");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task B", sortedTasks.get(0).getTitle());
        assertEquals("Task C", sortedTasks.get(1).getTitle());
        assertEquals("Task A", sortedTasks.get(2).getTitle());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 4, null, "Urgent");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|work\n2|Task B|4|null|false|urgent", summary);
    }

    @Test
    public void testValidationFailureForTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-11-30", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testValidationFailureForPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority", 6, "2023-11-30", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testValidationFailureForDate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date", 3, "not-a-date", "work");
        });
        assertEquals("Invalid date format, expected isoLocalDate", exception.getMessage());
    }

    private Optional<Main.Task> findById(int id) {
        return api.repository.findById(id);
    }
}