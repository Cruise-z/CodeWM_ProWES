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
    public void testCreateTask() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);

        int taskId2 = api.create("Task B", 5, null, "Home");
        assertEquals(2, taskId2);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 2, "2024-02-15", "Tag1");

        // Edit all fields
        api.edit(taskId, "Updated Title", 4, "2024-03-15", "Tag2");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-03-15", updatedTask.dueIso);
        assertEquals("tag2", updatedTask.tagsCsv);

        // Edit partial fields
        api.edit(taskId, null, 3, null, "Tag3");
        updatedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(3, updatedTask.priority);
        assertEquals("2024-03-15", updatedTask.dueIso);
        assertEquals("tag3", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task C", 1, "2024-04-10", "Cleanup");
        assertNotNull(api.findById(taskId));

        api.delete(taskId);
        assertTrue(api.findById(taskId).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task D", 5, null, "Personal");

        api.setCompleted(taskId, true);
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);

        api.setCompleted(taskId, false);
        taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertFalse(taskView.completed);
    }

    @Test
    public void testFiltering() {
        int taskId1 = api.create("Task E", 3, "2024-05-10", "Work", "Important");
        int taskId2 = api.create("Task F", 4, "2024-05-15", "Home");
        int taskId3 = api.create("Task G", 2, null, "Leisure");

        // Filter by completed
        api.setCompleted(taskId2, true);
        List<Main.TaskView> filteredTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals(taskId2, filteredTasks.get(0).id);

        // Filter by tag
        filteredTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals(taskId1, filteredTasks.get(0).id);

        // Filter by priority range
        filteredTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, filteredTasks.size());
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == taskId1));
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == taskId2));

        // Filter by due date bounds
        filteredTasks = api.list(null, null, null, null, "2024-05-15", "2024-05-10", null);
        assertEquals(1, filteredTasks.size());
        assertEquals(taskId2, filteredTasks.get(0).id);
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task H", 3, "2024-06-10", "Work");
        int taskId2 = api.create("Task I", 4, "2024-06-10", "Home");
        int taskId3 = api.create("Task J", 2, null, "Leisure");
        int taskId4 = api.create("Task K", 2, "2024-06-10", "Social");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Default sorting: dueDate asc (nulls last), priority desc, id asc
        assertEquals(taskId3, tasks.get(0).id); // Null dueDate, highest priority
        assertEquals(taskId1, tasks.get(1).id); // Same dueDate, lower priority
        assertEquals(taskId2, tasks.get(2).id); // Same dueDate, lowest priority
        assertEquals(taskId4, tasks.get(3).id); // Same dueDate, middle priority
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("Task L", 3, "2024-07-10", "Work");
        int taskId2 = api.create("Task M", 5, "2024-07-15", "Home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task L|3|2024-07-10|false|work\n2|Task M|5|2024-07-15|true|home", summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-08-10", "Tag");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task N", 6, "2024-08-10", "Tag");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task O", 2, "invalid-date", "Tag");
        });
        assertEquals("Invalid date format. Expected ISO 8601 format (yyyy-MM-dd)", exception.getMessage());
    }

    private Optional<Main.Task> findById(int id) {
        return api.list(null, null, null, null, null, null, null).stream()
                .filter(taskView -> taskView.id == id)
                .findFirst()
                .map(taskView -> new Main.Task(taskView.title, taskView.priority, 
                        taskView.dueIso != null ? LocalDate.parse(taskView.dueIso) : null, 
                        Arrays.stream(taskView.tagsCsv.split(","))
                                .collect(Collectors.toCollection(TreeSet::new))));
    }
}