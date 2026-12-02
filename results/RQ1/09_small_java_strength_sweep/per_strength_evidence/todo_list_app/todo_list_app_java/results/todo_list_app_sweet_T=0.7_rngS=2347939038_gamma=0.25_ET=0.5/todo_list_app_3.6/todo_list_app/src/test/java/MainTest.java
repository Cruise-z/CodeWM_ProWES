import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.API.reset();
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create valid tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Verify task creation
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Attempt to create a task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 6, "2024-01-11");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create a task with invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 4, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Edit a task
        Main.API.edit(id1, "Updated Task A", 4, "2024-02-10", "UpdatedTag1", "UpdatedTag2");
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        Main.TaskView updatedTaskA = tasks.stream().filter(t -> t.id == id1).findFirst().orElseThrow();
        assertEquals("Updated Task A", updatedTaskA.title);
        assertEquals(4, updatedTaskA.priority);
        assertEquals("2024-02-10", updatedTaskA.dueIso);
        assertEquals("updatedtag1,updatedtag2", updatedTaskA.tagsCsv);

        // Delete a task
        Main.API.delete(id2);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Verify task with id2 is deleted
        assertFalse(tasks.stream().anyMatch(t -> t.id == id2));
    }

    @Test
    void testCompletionToggleAndFiltering() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Set completion
        Main.API.setCompleted(id1, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priority3To5Tasks = Main.API.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3To5Tasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBeforeTasks = Main.API.list(null, null, null, null, "2024-01-11", null, null);
        assertEquals(2, dueBeforeTasks.size());

        List<Main.TaskView> dueAfterTasks = Main.API.list(null, null, null, null, null, "2024-01-09", null);
        assertEquals(2, dueAfterTasks.size());
    }

    @Test
    void testSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 4, "2024-01-09", "Personal");
        Main.API.create("Task D", 4, "2024-01-09", "Study");

        // List tasks without sortSpec should use default sorting
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("2024-01-09", tasks.get(0).dueIso);
        assertEquals("Study", tasks.get(0).title);
        assertEquals("2024-01-09", tasks.get(1).dueIso);
        assertEquals("Personal", tasks.get(1).title);
        assertEquals("2024-01-10", tasks.get(2).dueIso);
        assertNull(tasks.get(3).dueIso);
    }

    @Test
    void testSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent\n2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }
}