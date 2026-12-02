import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setup() {
        Main.main(new String[0]); // Initialize the application
        api = new Main.API(); // Get the API instance
        api.reset(); // Reset the repository to ensure a clean state
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate created tasks
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());
        
        // Edit a task
        api.edit(taskId1, "Task A Updated", 2, "2024-01-11", "Work", "Personal");
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("Task A Updated", taskViews.get(0).title);
        assertEquals(2, taskViews.get(0).priority);
        assertEquals("2024-01-11", taskViews.get(0).dueIso);

        // Delete a task
        api.delete(taskId1);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testCompletionToggle() {
        int taskId = api.create("Task C", 4, "2024-01-15");

        // Initially not completed
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(false, taskViews.get(0).completed);

        // Toggle completion
        api.setCompleted(taskId, true);
        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(true, taskViews.get(0).completed);

        // Toggle back to incomplete
        api.setCompleted(taskId, false);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(false, taskViews.get(0).completed);
    }

    @Test
    public void testFiltering() {
        int taskId1 = api.create("Task D", 3, "2024-01-16", "Work");
        int taskId2 = api.create("Task E", 2, "2024-01-17", "Home", "Important");
        int taskId3 = api.create("Task F", 5, null, "Work");

        // Filter by completed
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());

        // Filter by tag
        taskViews = api.list(false, null, null, "home", null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(taskId2, taskViews.get(0).id);

        // Filter by priority range
        taskViews = api.list(false, 2, 4, null, null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals(List.of(taskId1, taskId2), taskViews.stream().map(task -> task.id).collect(Collectors.toList()));

        // Filter by due bounds
        taskViews = api.list(false, null, null, null, "2024-01-16", "2024-01-16", null);
        assertEquals(1, taskViews.size());
        assertEquals(taskId1, taskViews.get(0).id);
    }

    @Test
    public void testSorting() {
        api.create("Task G", 3, "2024-01-18", "Work");
        api.create("Task H", 5, null, "Home", "Important");
        api.create("Task I", 2, "2024-01-18", "Work");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());
        
        assertEquals(List.of(5, 7, 6), taskViews.stream().map(task -> task.id).collect(Collectors.toList()));

        taskViews = api.list(false, null, null, null, null, null, "dueDate,priority,id");
        assertEquals(List.of(5, 7, 6), taskViews.stream().map(task -> task.id).collect(Collectors.toList()));

        taskViews = api.list(false, null, null, null, null, null, "-dueDate,priority,-id");
        assertEquals(List.of(6, 7, 5), taskViews.stream().map(task -> task.id).collect(Collectors.toList()));
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task K", 3, "2024-01-19", "Work");
        int taskId2 = api.create("Task L", 5, null, "Home", "Important");
        
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        assertEquals("2|Task L|5||false|important,home\n3|Task K|3|2024-01-19|false|work", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task M", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task N", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task O", 3, "invalid-date"));

        int taskId = api.create("Task P", 3, "2024-01-10");
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "", 3, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task Q", 0, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task R", 6, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task S", 3, "invalid-date"));

        assertThrows(IllegalArgumentException.class, () -> api.findById(-1));
        assertThrows(IllegalArgumentException.class, () -> api.delete(-1));
        assertThrows(IllegalArgumentException.class, () -> api.setCompleted(-1, true));
    }
}