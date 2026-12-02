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
        assertFalse(taskView.completed);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Walk dog", 4, null, "pet");

        api.edit(id, "Feed dog", 4, null, "petcare");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(id, taskView.id);
        assertEquals("Feed dog", taskView.title);
        assertEquals(4, taskView.priority);
        assertNull(taskView.dueIso);
        assertEquals("petcare", taskView.tagsCsv);
        assertFalse(taskView.completed);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Schedule meeting", 2, "2023-12-01", "work");
        api.delete(id);

        assertTrue(api.findById(id).isEmpty());
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Finish assignment", 5, "2023-11-30", "school");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterTasksByCompletion() {
        api.create("Wash dishes", 4, null, "chores");
        api.create("Wear mask", 4, null, "health").setId(2);
        api.setCompleted(2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Wash dishes", incompleteTasks.get(0).title);

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
        assertEquals("Wear mask", completeTasks.get(0).title);
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Walk cat", 4, "2023-11-30", "pet");
        api.create("Walk dog", 4, "2023-11-30", "pet");

        List<Main.TaskView> petTasks = api.list(null, null, null, "pet", null, null, null);
        assertEquals(2, petTasks.size());

        List<Main.TaskView> nonPetTasks = api.list(null, null, null, "petcare", null, null, null);
        assertEquals(0, nonPetTasks.size());
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("High Priority", 5, null, "urgent");
        api.create("Medium Priority", 3, null, "mid");
        api.create("Low Priority", 1, null, "low");

        List<Main.TaskView> midToHighPriTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, midToHighPriTasks.size());

        List<Main.TaskView> lowPriTasks = api.list(null, 1, 1, null, null, null, null);
        assertEquals(1, lowPriTasks.size());
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task 1", 4, "2023-11-30", "mid");
        api.create("Task 2", 4, "2023-12-01", "mid");
        api.create("Task 3", 4, "2023-12-02", "mid");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2023-12-01", "2023-12-01", null);
        assertEquals(1, tasksBetweenDates.size());
        assertEquals("Task 2", tasksBetweenDates.get(0).title);
    }

    @Test
    public void testSortTasksDefault() {
        api.create("Mid Task", 3, "2023-12-02", "mid");
        api.create("High Task", 5, "2023-11-30", "high");
        api.create("Low Task", 1, "2023-12-02", "low");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("High Task", tasks.get(0).title); // High priority
        assertEquals("Mid Task", tasks.get(1).title);  // Middle priority but comes second chronologically
        assertEquals("Low Task", tasks.get(2).title);   // Low priority but comes second chronologically
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Mid Task", 3, "2023-12-02", "mid");
        api.create("High Task", 5, "2023-11-30", "high");
        api.create("Low Task", 1, "2023-12-02", "low");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals(
            "2|High Task|5|2023-11-30||false|high\n" +
            "1|Mid Task|3|2023-12-02||false|mid\n" +
            "3|Low Task|1|2023-12-02||false|low", 
            summary
        );
    }

    @Test
    public void testNormalizeTitleValid() {
        String originalTitle = " Clean Living space ";
        String expectedTitle = "Clean Living space";
        assertNotNull(assertEquals(expectedTitle, new Main.Validator().normalizeTitle(originalTitle)));
    }

    @Test
    public void testNormalizeTitleInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Main.Validator().normalizeTitle(" ");
        });
    }

    @Test
    public void testValidatePriorityWithinRange() {
        new Main.Validator().validatePriority(3);
    }

    @Test
    public void testValidatePriorityOutOfLowerBound() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Main.Validator().validatePriority(0);
        });
    }

    @Test
    public void testValidatePriorityOutOfUpperBound() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Main.Validator().validatePriority(6);
        });
    }

    @Test
    public void testParseDateNull() {
        assertNull(new Main.Validator().parseDateOrNull(null));
    }

    @Test
    public void testParseDateCorrectFormat() {
        assertNotNull(new Main.Validator().parseDateOrNull("2023-11-30"));
    }

    @Test
    public void testParseDateWrongFormat() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Main.Validator().parseDateOrNull("30-11-2023");
        });
    }

    @Test
    public void testNormalizeTags() {
        String[] tags = {" Food ", " Exercise ", " food  "};
        assertNotNull(assertEquals("[exercise, food]", new Main.Validator().normalizeTags(tags).toString()));
    }
}