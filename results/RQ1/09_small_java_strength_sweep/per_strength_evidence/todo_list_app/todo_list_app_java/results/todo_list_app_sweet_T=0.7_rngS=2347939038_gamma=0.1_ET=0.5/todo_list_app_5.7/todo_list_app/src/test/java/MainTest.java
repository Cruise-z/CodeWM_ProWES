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
        int id = api.create("Schedule meeting", 2, "2023-11-30");
        api.delete(id);

        assertTrue(api.findById(id).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Finish assignment", 4, "2023-11-30");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterTasksByCompletion() {
        int id1 = api.create("Task A", 3, "2023-11-30");
        int id2 = api.create("Task B", 4, "2023-11-30");
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id1, incompleteTasks.get(0).id);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).id);
    }

    @Test
    public void testFilterTasksByTag() {
        int id1 = api.create("Task A", 3, "2023-11-30", "work");
        int id2 = api.create("Task B", 4, "2023-11-30", "home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).id);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(id2, homeTasks.get(0).id);
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        int id1 = api.create("Task A", 2, "2023-11-30");
        int id2 = api.create("Task B", 4, "2023-11-30");
        int id3 = api.create("Task C", 5, "2023-11-30");

        List<Main.TaskView> priority1to3Tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(1, priority1to3Tasks.size());
        assertEquals(id1, priority1to3Tasks.get(0).id);

        List<Main.TaskView> priority4to5Tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, priority4to5Tasks.size());
        assertEquals(id2, priority4to5Tasks.get(0).id);
        assertEquals(id3, priority4to5Tasks.get(1).id);
    }

    @Test
    public void testFilterTasksByDueBounds() {
        int id1 = api.create("Task A", 3, "2023-11-30");
        int id2 = api.create("Task B", 4, "2023-12-01");
        int id3 = api.create("Task C", 5, "2023-12-02");

        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2023-11-30", null, null);
        assertEquals(1, dueBeforeTasks.size());
        assertEquals(id1, dueBeforeTasks.get(0).id);

        List<Main.TaskView> dueAfterTasks = api.list(null, null, null, null, null, "2023-12-01", null);
        assertEquals(2, dueAfterTasks.size());
        assertEquals(id2, dueAfterTasks.get(0).id);
        assertEquals(id3, dueAfterTasks.get(1).id);
    }

    @Test
    public void testSortTasksDefault() {
        int id1 = api.create("Task A", 3, "2023-11-30");
        int id2 = api.create("Task B", 4, "2023-11-30");
        int id3 = api.create("Task C", 4, "2023-11-30");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(id2, tasks.get(0).id); // Higher priority
        assertEquals(id3, tasks.get(1).id); // Same priority, smaller id
        assertEquals(id1, tasks.get(2).id); // Lower priority
    }

    @Test
    public void testSummarizeTasks() {
        int id1 = api.create("Task A", 3, "2023-11-30", "work");
        int id2 = api.create("Task B", 4, "2023-11-30", "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals(
            "2|Task B|4|2023-11-30|false|home\n" +
            "1|Task A|3|2023-11-30|false|work",
            summary
        );
    }

    @Test
    public void testNormalizeTitle() {
        Main.Validator validator = new Main.Validator();
        assertEquals("Walk dog", validator.normalizeTitle("Walk dog       "));
        assertEquals("Walk dog", validator.normalizeTitle("Walk    dog"));
        assertEquals("", validator.normalizeTitle("      "));
        assertEquals("", validator.normalizeTitle("      ").trim());
    }

    @Test
    public void testValidatePriority() {
        Main.Validator validator = new Main.Validator();
        assertThrows(IllegalArgumentException.class, () -> validator.validatePriority(0));
        assertThrows(IllegalArgumentException.class, () -> validator.validatePriority(6));
        assertDoesNotThrow(() -> validator.validatePriority(1));
        assertDoesNotThrow(() -> validator.validatePriority(5));
    }

    @Test
    public void testParseDateOrNull() {
        Main.Validator validator = new Main.Validator();
        assertNull(validator.parseDateOrNull(null));
        assertNull(validator.parseDateOrNull(""));
        assertNotNull(validator.parseDateOrNull("2023-11-30"));
        assertNotNull(validator.parseDateOrNull("      2023-11-30"));
        assertNotNull(validator.parseDateOrNull("2023-11-30      "));
        assertNotNull(validator.parseDateOrNull("      2023-11-30      "));
        assertThrows(IllegalArgumentException.class, () -> validator.parseDateOrNull("31-11-2023"));
        assertThrows(IllegalArgumentException.class, () -> validator.parseDateOrNull("31th Nov 2023"));
    }

    @Test
    public void testNormalizeTags() {
        Main.Validator validator = new Main.Validator();
        assertEquals(
            new TreeSet<>(Arrays.asList("cleaning", "room")),
            validator.normalizeTags("cleaning", "room")
        );
        assertEquals(
            new TreeSet<>(Arrays.asList("cleaning", "room")),
            validator.normalizeTags(" cleaning ", "room")
        );
        assertEquals(
            new TreeSet<>(Arrays.asList("cleaning", "room")),
            validator.normalizeTags("cleaning", "room")
        );
        assertEquals(
            new TreeSet<>(Arrays.asList("cleaning", "room")),
            validator.normalizeTags(" cleaning ", "room")
        );
        assertEquals(
            new TreeSet<>(Arrays.asList("cleaning")),
            validator.normalizeTags(" cleaning ")
        );
        assertEquals(
            new TreeSet<>(Arrays.asList("cleaning")),
            validator.normalizeTags(" cleaning ", "CLEANING") // Duplicate with case variation
        );
        assertEquals(
            new TreeSet<>(Arrays.asList("cleaning")), // Tag after whitespace removed will lead to discard
            validator.normalizeTags(" cleaning ")
        );
    }
}