import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setup() {
        Main.main(new String[0]); // Initialize the application without side effects
        api = new Main.API();
        api.reset(); // Reset the repository to ensure a clean state
    }

    @Test
    public void testCrudOperations() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        List<Main.TaskView> taskViews = api.list(false, null, null, "", "", "", "");
        assertEquals(2, taskViews.size());
        
        api.edit(taskId1, "Updated Task A", null, "2024-02-10");
        taskViews = api.list(false, null, null, "", "", "", "");
        assertEquals("Updated Task A", taskViews.get(0).title);
        assertEquals("2024-02-10", taskViews.get(0).dueIso);

        api.delete(taskId1);
        taskViews = api.list(false, null, null, "", "", "", "");
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, 
                     () -> api.create("", 3, "2024-01-10"));

        assertThrows(IllegalArgumentException.class, 
                     () -> api.create("Task C", 0, "2024-01-10"));

        assertThrows(IllegalArgumentException.class, 
                     () -> api.create("Task C", 6, "2024-01-10"));

        assertThrows(IllegalArgumentException.class, 
                     () -> api.create("Task C", 3, "invalid-date"));

        assertThrows(IllegalArgumentException.class, 
                     () -> api.edit(1, "", 3, "2024-01-10"));

        assertThrows(IllegalArgumentException.class, 
                     () -> api.edit(1, "Task C", -1, "2024-01-10"));

        assertThrows(IllegalArgumentException.class, 
                     () -> api.edit(1, "Task C", 7, "2024-01-10"));

        assertThrows(IllegalArgumentException.class, 
                     () -> api.edit(1, "Task C", 3, "invalid-date"));

        assertThrows(IllegalArgumentException.class, 
                     () -> api.parseSortSpec("unknown,sorter"));
    }

    @Test
    public void testFilteringAndSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> taskViews = api.list(false, 3, 5, "", "2024-01-11", null, "dueasc,priodesc");
        assertEquals(2, taskViews.size());
        assertEquals(taskId1, taskViews.get(1).id); // Lower due date first, equal due date -> higher priority
        assertEquals(taskId2, taskViews.get(0).id);

        taskViews = api.list(false, 3, 5, "", "2024-01-11", null, "priodesc,dueasc");
        assertEquals(2, taskViews.size());
        assertEquals(taskId1, taskViews.get(0).id); // Higher priority first, equal priority -> lower due date
        assertEquals(taskId2, taskViews.get(1).id);

        taskViews = api.list(true, null, null, "", "", "", "");
        assertEquals(0, taskViews.size()); // No completed tasks

        api.setCompleted(taskId1, true);
        taskViews = api.list(true, null, null, "", "", "", "");
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> taskViews = api.list(false, null, null, "", "", "", "");
        String summary = api.summarize(taskViews);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home", summary);

        taskViews = api.list(true, null, null, "", "", "", "");
        assertEquals("", api.summarize(taskViews)); // No completed tasks
    }
}