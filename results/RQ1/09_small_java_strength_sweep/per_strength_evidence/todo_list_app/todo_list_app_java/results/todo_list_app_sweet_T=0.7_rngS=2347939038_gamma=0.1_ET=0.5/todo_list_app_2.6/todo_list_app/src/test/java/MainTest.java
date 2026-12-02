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
        assertEquals(id, taskView.getId());
        assertEquals("Buy groceries", taskView.getTitle());
        assertEquals(3, taskView.getPriority());
        assertEquals("2023-11-15", taskView.getDueIso());
        assertFalse(taskView.isCompleted());
        assertEquals("errand,shopping", taskView.getTagsCsv());
    }

    @Test
    public void testEditTask() {
        int id = api.create("Walk the dog", 4, "2023-11-20", "petcare");
        api.edit(id, "Walk the cat", 5, "2023-11-21", "petcare", "fun");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.getId());
        assertEquals("Walk the cat", taskView.getTitle());
        assertEquals(5, taskView.getPriority());
        assertEquals("2023-11-21", taskView.getDueIso());
        assertFalse(taskView.isCompleted());
        assertEquals("fun,petcare", taskView.getTagsCsv());
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Read a book", 2, "2023-11-15", "leisure");
        api.delete(id);
        assertTrue(api.findById(id).isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Finish assignment", 1, "2023-11-10", "work");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.isCompleted());
    }

    @Test
    public void testListWithFilters() {
        api.create("Buy groceries", 3, "2023-11-15", "shopping", "errand");
        api.create("Walk the dog", 4, "2023-11-20", "petcare");
        api.create("Read a book", 2, "2023-11-15", "leisure");

        List<Main.TaskView> filteredTasks = api.list(false, 2, 4, "petcare", "2023-11-30", "2023-11-15", null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Walk the dog", filteredTasks.get(0).getTitle());
    }

    @Test
    public void testSortTasks() {
        api.create("Task 1", 3, "2023-11-20", "tag1");
        api.create("Task 2", 4, "2023-11-15", "tag2");
        api.create("Task 3", 4, "2023-11-15", "tag3");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task 2", sortedTasks.get(0).getTitle());
        assertEquals("Task 3", sortedTasks.get(1).getTitle());
        assertEquals("Task 1", sortedTasks.get(2).getTitle());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2023-11-15", "work", "urgent");
        api.create("Task B", 5, null, "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2023-11-15|false|urgent,work\n2|Task B|5|null|false|home", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-11-15", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2023-11-15", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage());
    }
}