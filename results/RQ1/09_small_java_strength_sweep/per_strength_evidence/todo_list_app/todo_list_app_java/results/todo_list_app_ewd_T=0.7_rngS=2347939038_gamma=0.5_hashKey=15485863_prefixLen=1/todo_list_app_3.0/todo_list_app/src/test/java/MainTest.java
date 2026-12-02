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
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "work", "urgent");
        int taskId2 = api.create("Task 2", 5, null, "home");

        // Validate created tasks
        List<Main.TaskView> taskViews = api.list(false, null, null, "", "", "", "");
        assertEquals(2, taskViews.size());
        assertEquals("Task 1", taskViews.get(0).title);
        assertEquals("Task 2", taskViews.get(1).title);
        assertEquals("2024-01-10", taskViews.get(0).dueIso);
        assertEquals(null, taskViews.get(1).dueIso);

        // Edit a task
        api.edit(taskId1, "Task 1 Edited", 2, "updated", "newTag");

        // Validate edited task
        taskViews = api.list(false, null, null, "", "", "", "");
        assertEquals("Task 1 Edited", taskViews.get(0).title);
        assertEquals("2", taskViews.get(0).priority);
        assertEquals("updated,newtag", taskViews.get(0).tagsCsv);

        // Delete a task
        api.delete(taskId1);

        // Validate remaining tasks
        taskViews = api.list(false, null, null, "", "", "", "");
        assertEquals(1, taskViews.size());
        assertEquals("Task 2", taskViews.get(0).title);
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task 1", 3, "2024-01-10", "work");

        // Mark task as completed
        api.setCompleted(taskId, true);

        // Validate completion status
        List<Main.TaskView> taskViews = api.list(true, null, null, "", "", "", "");
        assertEquals(1, taskViews.size());
        assertEquals("Task 1", taskViews.get(0).title);
        assertEquals(true, taskViews.get(0).completed);

        // Mark task as incomplete
        api.setCompleted(taskId, false);

        // Validate completion status
        taskViews = api.list(false, null, null, "", "", "", "");
        assertEquals(1, taskViews.size());
        assertEquals("Task 1", taskViews.get(0).title);
        assertEquals(false, taskViews.get(0).completed);
    }

    @Test
    public void testFiltering() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "work", "important");
        int taskId2 = api.create("Task 2", 5, "2024-01-11", "personal");
        int taskId3 = api.create("Task 3", 2, null, "work", "urgent");

        // Filter by completed status
        List<Main.TaskView> taskViews = api.list(false, null, null, "", "", "", "");
        assertEquals(3, taskViews.size());

        taskViews = api.list(true, null, null, "", "", "", "");
        assertEquals(0, taskViews.size());

        // Toggle completion for some tasks
        api.setCompleted(taskId1, true);

        taskViews = api.list(true, null, null, "", "", "", "");
        assertEquals(1, taskViews.size());
        assertEquals("Task 1", taskViews.get(0).title);

        taskViews = api.list(false, null, null, "", "", "", "");
        assertEquals(2, taskViews.size());
        assertEquals("Task 2", taskViews.get(0).title);
        assertEquals("Task 3", taskViews.get(1).title);

        // Filter by tag
        taskViews = api.list(false, null, null, "work", "", "", "");
        assertEquals(1, taskViews.size());
        assertEquals("Task 3", taskViews.get(0).title);

        taskViews = api.list(false, null, null, "personal", "", "", "");
        assertEquals(1, taskViews.size());
        assertEquals("Task 2", taskViews.get(0).title);

        taskViews = api.list(false, null, null, "important", "", "", "");
        assertEquals(0, taskViews.size()); // Since Task 1 is now completed

        taskViews = api.list(true, null, null, "work", "", "", "");
        assertEquals(1, taskViews.size());
        assertEquals("Task 1", taskViews.get(0).title);

        // Filter by priority range
        taskViews = api.list(false, 1, 3, "", "", "", "");
        assertEquals(1, taskViews.size());
        assertEquals("Task 3", taskViews.get(0).title);

        taskViews = api.list(false, 4, 5, "", "", "", "");
        assertEquals(1, taskViews.size());
        assertEquals("Task 2", taskViews.get(0).title);

        taskViews = api.list(false, 2, 4, "", "", "", "");
        assertEquals(2, taskViews.size());
        assertEquals("Task 3", taskViews.get(0).title);
        assertEquals("Task 2", taskViews.get(1).title);

        taskViews = api.list(false, 6, 7, "", "", "", "");
        assertEquals(0, taskViews.size());

        taskViews = api.list(false, 0, 1, "", "", "", "");
        assertEquals(0, taskViews.size());

        taskViews = api.list(false, null, null, "", "", "", "");
        assertEquals(2, taskViews.size());
        assertEquals("Task 2", taskViews.get(0).title);
        assertEquals("Task 3", taskViews.get(1).title);

        // Filter by due bounds
        taskViews = api.list(false, null, null, "", "2024-01-11", "", "");
        assertEquals(2, taskViews.size());
        assertEquals("Task 2", taskViews.get(0).title);
        assertEquals("Task 3", taskViews.get(1).title);

        taskViews = api.list(false, null, null, "", "", "2024-01-11", "");
        assertEquals(2, taskViews.size());
        assertEquals("Task 2", taskViews.get(0).title);
        assertEquals("Task 3", taskViews.get(1).title);

        taskViews = api.list(false, null, null, "", "2024-01-10", "", "");
        assertEquals(2, taskViews.size());
        assertEquals("Task 1", taskViews.get(0).title);
        assertEquals("Task 3", taskViews.get(1).title);

        taskViews = api.list(false, null, null, "", "", "2024-01-10", "");
        assertEquals(2, taskViews.size());
        assertEquals("Task 1", taskViews.get(0).title);
        assertEquals("Task 3", taskViews.get(1).title);

        taskViews = api.list(false, null, null, "", "2024-01-09", "", "");
        assertEquals(3, taskViews.size());
        assertEquals("Task 1", taskViews.get(0).title);
        assertEquals("Task 2", taskViews.get(1).title);
        assertEquals("Task 3", taskViews.get(2).title);

        taskViews = api.list(false, null, null, "", "", "2024-01-12", "");
        assertEquals(1, taskViews.size());
        assertEquals("Task 3", taskViews.get(0).title);
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "work", "important");
        int taskId2 = api.create("Task 2", 5, null, "personal");
        int taskId3 = api.create("Task 3", 2, "2024-01-11", "work", "urgent");
        int taskId4 = api.create("Task 4", 5, "2024-01-11", "home");
        int taskId5 = api.create("Task 5", 1, "2024-01-11", "work");

        List<Main.TaskView> taskViews = api.list(false, null, null, "", "", "", "");

        assertEquals(5, taskViews.size());
        assertEquals("Task 2", taskViews.get(0).title); // Null due date first, highest priority
        assertEquals("Task 1", taskViews.get(1).title); // Lowest due date, high priority
        assertEquals("Task 3", taskViews.get(2).title); // Same due date as Task 4, lower priority
        assertEquals("Task 4", taskViews.get(3).title); // Same due date as Task 3, high priority
        assertEquals("Task 5", taskViews.get(4).title); // Same due date as Task 3 and Task 4, lowest priority
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "work", "important");
        int taskId2 = api.create("Task 2", 5, null, "personal");

        List<Main.TaskView> taskViews = api.list(false, null, null, "", "", "", "");
        assertEquals(2, taskViews.size());
        
        String summary = api.summarize(taskViews);
        assertEquals("2|Task 2|5||false|" + 
                       "\n1|Task 1|3|2024-01-10|false|important,work", summary);

        api.setCompleted(taskId1, true);

        taskViews = api.list(true, null, null, "", "", "", "");
        assertEquals(1, taskViews.size());
        
        summary = api.summarize(taskViews);
        assertEquals("1|Task 1|3|2024-01-10|true|important,work", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "invalid-date"));

        int taskId = api.create("Task 1", 3, "2024-01-10");
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "", 3, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "   ", 3, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task 1 Edited", 0, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task 1 Edited", 6, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task 1 Edited", 3, "invalid-date"));

        assertThrows(IllegalArgumentException.class, () -> api.findById(-1));
        assertThrows(IllegalArgumentException.class, () -> api.findById(1000)); // Assuming no task with ID 1000
    }

    @Test
    public void testIdImmutability() {
        int taskId = api.create("Task 1", 3, "2024-01-10");
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task 1 Edited", 3, "2024-01-11", "newTag", Integer.toString(taskId + 1))); // Attempt to change ID
        assertEquals(taskId, api.list(false, null, null, "", "", "", "").get(0).id);
    }

    private Main.TaskView findById(int id) {
        List<Main.TaskView> taskViews = api.list(false, null, null, "", "", "", "");
        return taskViews.stream()
                .filter(taskView -> taskView.id == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Task not found with ID: " + id));
    }
}