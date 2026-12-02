import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setup() {
        Main.main(new String[0]); // Initialize the application context
        this.api = new Main.API(); // Create an instance of the API
        this.api.reset(); // Reset the repository to ensure a clean state
    }

    @Test
    public void testCRUDOperations() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "work", "urgent");
        int taskId2 = api.create("Task 2", 5, null, "home");
        
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());
        
        assertEquals("Task 1", taskViews.get(0).title);
        assertEquals("Task 2", taskViews.get(1).title);
        
        api.edit(taskId1, "Task 1 Edited", 2, "2024-02-10");
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("Task 1 Edited", taskViews.get(0).title);
        assertEquals("2", taskViews.get(0).priority);
        assertEquals("2024-02-10", taskViews.get(0).dueIso);

        assertThrows(IllegalArgumentException.class, () -> api.edit(999, "Should fail", 3, "invalid-date"));

        api.delete(taskId1);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10");
        int taskId2 = api.create("Task 2", 5, null);

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());
        
        api.setCompleted(taskId1, true);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        
        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testFilters() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "work", "urgent");
        int taskId2 = api.create("Task 2", 5, "2024-02-11", "home");
        int taskId3 = api.create("Task 3", 1, "2024-01-11");

        List<Main.TaskView> taskViews;

        taskViews = api.list(false, 3, 5, null, null, null, null);
        assertEquals(2, taskViews.size());
        
        taskViews = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, taskViews.size());
        
        taskViews = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(2, taskViews.size());
        
        taskViews = api.list(false, null, null, null, null, "2024-01-11", null);
        assertEquals(2, taskViews.size());
        
        taskViews = api.list(false, null, null, null, "2024-01-11", "2024-01-11", null);
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10");
        int taskId2 = api.create("Task 2", 5, null);
        int taskId3 = api.create("Task 3", 1, "2024-01-11");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, "dueDateAsc,priorityDesc");

        assertEquals(3, taskViews.size());
        assertEquals("2", taskViews.get(0).id);       // Null dueDate last
        assertEquals("1", taskViews.get(1).id);       // 2024-01-10 before 2024-01-11
        assertEquals("5", taskViews.get(1).priority);
        assertEquals("3", taskViews.get(2).id);
        assertEquals("2024-01-11", taskViews.get(2).dueIso);

        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.get(1).priority);
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "work", "urgent");
        int taskId2 = api.create("Task 2", 5, null, "home");
        int taskId3 = api.create("Task 3", 1, "2024-01-11");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());
        
        String summary = api.summarize(taskViews);
        assertEquals("2|Task 2|5||false|\n1|Task 1|3|2024-01-10|false|urgent,work\n3|Task 3|1|2024-01-11|false|home", summary);

        api.setCompleted(taskId1, true);

        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());
        
        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        
        summary = api.summarize(taskViews);
        assertEquals("1|Task 1|3|2024-01-10|true|urgent,work", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", -1, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "invalid-date"));

        int taskId = api.create("Task 1", 3, "2024-01-10");
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "", 3, "2024-01-11")); 
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task 1 Edited", -2, "2024-01-11")); 
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task 1 Edited", 7, "2024-01-11")); 
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task 1 Edited", 3, "invalid-date"));

        assertThrows(IllegalArgumentException.class, () -> api.parseDateOrNull("invalid-date"));

        taskId = api.create("Task 1", 3, "2024-01-10");
        assertDoesNotThrow(() -> api.delete(taskId)); 
        assertThrows(IllegalArgumentException.class, () -> api.delete(999)); 
        assertDoesNotThrow(() -> api.delete(999)); 

        assertDoesNotThrow(() -> api.parseDateOrNull("2024-01-11")); 
        assertDoesNotThrow(() -> api.parseDateOrNull("")); 
        assertDoesNotThrow(() -> api.parseDateOrNull(null)); 
        assertDoesNotThrow(() -> api.normalizeTags("", "   ")); 
        assertDoesNotThrow(() -> api.normalizeTags("", "work", null, "home")); 
        assertDoesNotThrow(() -> api.normalizeTags("", "WORK", "home")); 
        assertDoesNotThrow(() -> api.normalizeTags("", "home ", " home")); 
        assertDoesNotThrow(() -> api.normalizeTags("", "home")); 
        assertDoesNotThrow(() -> api.normalizeTags("", "")); 
        assertDoesNotThrow(() -> api.normalizeTags("", "   work   ")); 

    }

    // Utility methods can be added here if needed
}