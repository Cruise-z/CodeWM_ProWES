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
        assertEquals(id, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-11-30", taskView.dueIso);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Walk dog", 4, "2023-12-01", "petcare");
        api.edit(id, "Walk cat", 5, "2023-12-02", "petcare", "urgent");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Walk cat", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2023-12-02", taskView.dueIso);
        assertEquals("petcare,urgent", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Clean room", 2, null, "chores");
        api.delete(id);
        assertFalse(api.findById(id).isPresent());

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Finish assignment", 4, "2023-11-30", "school");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterTasks() {
        api.create("Read book", 4, "2023-11-30", "reading", "hobby");
        api.create("Walk dog", 4, "2023-11-30", "petcare");
        api.create("Walk cat", 4, "2023-11-30", "petcare", "urgent");

        List<Main.TaskView> filteredTasks = api.list(null, 4, 4, "petcare", null, null, null);
        assertEquals(2, filteredTasks.size());
        assertTrue(filteredTasks.stream().anyMatch(task -> task.title.equals("Walk dog")));
        assertTrue(filteredTasks.stream().anyMatch(task -> task.title.equals("Walk cat")));
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 4, "2023-11-30", "A");
        api.create("Task B", 4, "2023-11-29", "B");
        api.create("Task C", 4, null, "C");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2023-11-29", sortedTasks.get(0).dueIso);
        assertEquals("2023-11-30", sortedTasks.get(1).dueIso);
        assertNull(sortedTasks.get(2).dueIso);
    }

    @Test
    public void testSummarizeTasks() {
        int id1 = api.create("Task 1", 4, "2023-11-30", "A");
        int id2 = api.create("Task 2", 4, null, "B");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals(String.format("%d|Task 1|4|2023-11-30|false|a%n%d|Task 2|4||false|b", id1, id2), summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 4, "2023-11-30"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Walk dog", 6, "2023-11-30"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Walk dog", 4, "invalid-date"));
    }

    @Test
    public void testNormalizeTags() {
        int id = api.create("Walk dog", 4, "2023-11-30", " PetCare ", "petcare", " Exercise ", "exercise ");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("exercise,petcare", taskView.tagsCsv);
    }

    @Test
    public void testInclusiveDateFilters() {
        api.create("Task 1", 4, "2023-11-30");
        api.create("Task 2", 4, "2023-11-29");
        api.create("Task 3", 4, "2023-11-31");

        List<Main.TaskView> filteredTasks = api.list(null, null, null, null, "2023-11-30", "2023-11-30", null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task 1", filteredTasks.get(0).title);
    }
}