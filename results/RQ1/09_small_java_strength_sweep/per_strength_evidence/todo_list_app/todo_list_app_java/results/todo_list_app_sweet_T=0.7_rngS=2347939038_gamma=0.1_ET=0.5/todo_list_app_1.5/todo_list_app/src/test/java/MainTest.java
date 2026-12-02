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
        assertEquals("Buy groceries", taskView.getTitle());
        assertEquals(3, taskView.getPriority());
        assertEquals("2023-11-15", taskView.getDueIso());
        assertTrue(taskView.getTagsCsv().contains("shopping"));
        assertTrue(taskView.getTagsCsv().contains("errand"));
    }

    @Test
    public void testEditTask() {
        int id = api.create("Read book", 2, "2023-11-20", "reading");
        api.edit(id, "Finish reading book", 1, "2023-11-25", "finished");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Finish reading book", taskView.getTitle());
        assertEquals(1, taskView.getPriority());
        assertEquals("2023-11-25", taskView.getDueIso());
        assertTrue(taskView.getTagsCsv().contains("finished"));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Go to gym", 4, null, "fitness");
        api.delete(id);

        assertTrue(api.findById(id).isEmpty());
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Pay bills", 5, "2023-11-10", "finance");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.isCompleted());
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Walk dog", 3, "2023-11-11", "pet");
        int id = api.create("Feed cat", 2, "2023-11-12", "pet");
        api.setCompleted(id, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertFalse(incompleteTasks.get(0).isCompleted());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).isCompleted());
    }

    @Test
    public void testFilterByTag() {
        api.create("Write report", 4, "2023-11-13", "work");
        api.create("Call client", 5, "2023-11-14", "work", "call");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        List<Main.TaskView> callTasks = api.list(null, null, null, "call", null, null, null);
        assertEquals(1, callTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 1, "2023-11-15", "low");
        api.create("Task B", 3, "2023-11-16", "medium");
        api.create("Task C", 5, "2023-11-17", "high");

        List<Main.TaskView> mediumHighTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, mediumHighTasks.size());

        List<Main.TaskView> lowTasks = api.list(null, 1, 1, null, null, null, null);
        assertEquals(1, lowTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 2, "2023-11-15", "mid");
        api.create("Task B", 3, "2023-11-16", "mid");
        api.create("Task C", 4, "2023-11-17", "late");

        List<Main.TaskView> midTasks = api.list(null, null, null, null, "2023-11-16", "2023-11-16", null);
        assertEquals(1, midTasks.size());

        List<Main.TaskView> allTasks = api.list(null, null, null, null, "2023-11-17", "2023-11-15", null);
        assertEquals(3, allTasks.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2023-11-15", "a");
        api.create("Task B", 5, null, "b");
        api.create("Task C", 2, "2023-11-15", "c");
        api.create("Task D", 4, "2023-11-14", "d");
        api.create("Task E", 1, "2023-11-15", "e");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task D", tasks.get(0).getTitle()); // Due date: 2023-11-14
        assertEquals("Task E", tasks.get(1).getTitle()); // Due date: 2023-11-15, Priority: 1
        assertEquals("Task A", tasks.get(2).getTitle()); // Due date: 2023-11-15, Priority: 3
        assertEquals("Task C", tasks.get(3).getTitle()); // Due date: 2023-11-15, Priority: 2
        assertEquals("Task B", tasks.get(4).getTitle()); // No due date
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2023-11-15", "work");
        api.create("Task B", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2023-11-15|false|work\n2|Task B|5|null|true|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-11-15", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 0, "2023-11-15", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 6, "2023-11-15", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task E", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd", exception.getMessage());
    }
}