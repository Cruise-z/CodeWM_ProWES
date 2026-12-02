import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setup() {
        Main.main(new String[0]);
        this.api = new Main.API();
        this.api.reset();
    }

    @Test
    public void testCRUD() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task B", tasks.get(1).title);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task  C ", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task  C ", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task  C ", 3, "invalid-date"));

        int taskId = api.create("Task  C ", 3, "2024-01-10");
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "   ", null, null));

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task  A", 3, "2024-01-10");
        List<Main.TaskView> initialTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, initialTasks.size());
        
        api.setCompleted(taskId, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(0, incompleteTasks.size());
    }

    @Test
    public void testFilters() {
        int taskId1 = api.create("Task  A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task  B", 5, "2024-01-11", "Home");

        List<Main.TaskView> filteredByTitle = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, filteredByTitle.size());
        
        List<Main.TaskView> filteredByPriority = api.list(false, 3, 3, null, null, null, null);
        assertEquals(1, filteredByPriority.size());
        
        List<Main.TaskView> filteredByDate = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(1, filteredByDate.size());
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task  C ", 3, "2024-01-11", "Home", "Personal");
        int taskId2 = api.create("Task  A", 5, null, "Work");
        int taskId3 = api.create("Task  B", 3, "2024-01-11");

        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, sortedTasks.indexOf(findTaskById(sortedTasks, taskId3))); // null date first
        assertEquals(2, sortedTasks.indexOf(findTaskById(sortedTasks, taskId1))); // same date, lower priority
        assertEquals(0, sortedTasks.indexOf(findTaskById(sortedTasks, taskId2)));
    }

    @Test
    public void testSummarizer() {
        int taskId1 = api.create("Task A", 3, "2024-01-11", "Home", "Personal");
        int taskId2 = api.create("Task B", 5, null, "Work");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "2|Task B|5|null|false|work\n3|Task A|3|2024-01-11|false|personal,home";
        assertEquals(expectedSummary, summary);
    }

    private Main.TaskView findTaskById(List<Main.TaskView> taskViews, int taskId) {
        return taskViews.stream()
                       .filter(taskView -> taskView.id == taskId)
                       .findFirst()
                       .orElseThrow(() -> new IllegalArgumentException("Task not found"));
    }
}