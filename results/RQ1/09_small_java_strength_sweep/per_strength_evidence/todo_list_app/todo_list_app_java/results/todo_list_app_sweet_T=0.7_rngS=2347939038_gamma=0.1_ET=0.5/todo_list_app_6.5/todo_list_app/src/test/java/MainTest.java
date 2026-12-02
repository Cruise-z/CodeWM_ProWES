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
        int id = api.create("Example Task", 3, "2023-11-30", "work", "Urgent");
        assertNotNull(api.findById(id));

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.getId());
        assertEquals("Example Task", taskView.getTitle());
        assertEquals(3, taskView.getPriority());
        assertEquals("2023-11-30", taskView.getDueIso());
        assertFalse(taskView.isCompleted());
        assertEquals("urgent,work", taskView.getTagsCsv());
    }

    @Test
    public void testEditTask() {
        int id = api.create("Example Task", 3, "2023-11-30", "work", "Urgent");
        api.edit(id, "Updated Task", 4, "2023-12-31", "Updated", "Normal");
        
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.getId());
        assertEquals("Updated Task", taskView.getTitle());
        assertEquals(4, taskView.getPriority());
        assertEquals("2023-12-31", taskView.getDueIso());
        assertFalse(taskView.isCompleted());
        assertEquals("normal,updated,work", taskView.getTagsCsv());
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Example Task", 3, "2023-11-30", "work", "Urgent");
        api.delete(id);
        assertTrue(api.findById(id).isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Example Task", 3, "2023-11-30", "work", "Urgent");
        api.setCompleted(id, true);
        
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.isCompleted());
    }

    @Test
    public void testFilterTasksByCompletion() {
        api.create("Completed Task", 4, "2023-11-30", "work");
        api.setCompleted(1, true);
        api.create("Active Task", 4, "2023-11-30", "home");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> activeTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, activeTasks.size());
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Example Task1", 4, "2023-11-30", "work", "Urgent");
        api.create("Example Task2", 4, "2023-11-30", "home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("Example Task1", 4, "2023-11-30");
        api.create("Example Task2", 4, "2023-11-30");
        api.create("Example Task3", 4, "2023-11-30");
        api.create("Example Task4", 4, "2023-11-30");

        List<Main.TaskView> priority4Tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(4, priority4Tasks.size());
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Example Task1", 4, "2023-11-30");
        api.create("Example Task2", 4, "2023-12-30");

        List<Main.TaskView> novTasks = api.list(null, null, null, null, "2023-12-31", "2023-11-01", null);
        assertEquals(2, novTasks.size());
    }

    @Test
    public void testSortTasksDefault() {
        api.create("Example Task1", 4, "2023-11-30");
        api.create("Example Task2", 4, "2023-11-30");
        api.create("Example Task3", 4, null);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertNotNull(tasks.get(0).getDueIso()); // Date presence first
        assertNull(tasks.get(2).getDueIso());   // Null comes last
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Example Task1", 4, "2023-11-30", "work", "Urgent");
        api.create("Example Task2", 4, "2023-11-30", "home");

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        assertEquals("1|Example Task1|4|2023-11-30|false|urgent,work\n2|Example Task2|4|2023-11-30|false|home", summary);
    }

    @Test
    public void testValidationPriorityBoundary() {
        Exception exceptionMax = assertThrows(IllegalArgumentException.class, () -> api.create("Example Task", 6, "2023-11-30"));
        assertEquals("Priority must be between 1 and 5", exceptionMax.getMessage());

        Exception exceptionMin = assertThrows(IllegalArgumentException.class, () -> api.create("Example Task", 0, "2023-11-30"));
        assertEquals("Priority must be between 1 and 5", exceptionMin.getMessage());
    }

    @Test
    public void testValidationInvalidDate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Example Task", 4, "invalid-date"));
        assertEquals("Invalid date format, expected isoLocalDate", exception.getMessage());
    }

    @Test
    public void testValidationInvalidTitle() {
        Exception exceptionNull = assertThrows(IllegalArgumentException.class, () -> api.create(null, 4, "2023-11-30"));
        assertEquals("Title cannot be null or blank", exceptionNull.getMessage());

        Exception exceptionBlank = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 4, "2023-11-30"));
        assertEquals("Title cannot be null or blank", exceptionBlank.getMessage());
    }
}