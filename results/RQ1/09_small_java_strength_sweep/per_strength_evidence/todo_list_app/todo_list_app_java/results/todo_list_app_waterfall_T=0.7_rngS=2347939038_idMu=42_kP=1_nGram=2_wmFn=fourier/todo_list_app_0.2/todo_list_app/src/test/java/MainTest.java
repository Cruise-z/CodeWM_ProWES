import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCRUDAndValidation() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs are unique and correct
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        Main.API.edit(taskId1, "Updated Task A", 2, null, "UpdatedTag");
        Main.API.edit(taskId2, null, null, "2024-02-15");

        // Retrieve tasks and check updates
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertTrue(tasks.get(0).tagsCsv.contains("updatedtag"));
        assertEquals("2024-02-15", tasks.get(1).dueIso);

        // Delete task
        Main.API.delete(taskId1);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Validation failures
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task C", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task C", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // Set completion
        Main.API.setCompleted(taskId1, true);

        // Filter by completion
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId2, incompleteTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priority3to5Tasks = Main.API.list(null, 3, 5, null, null, null, null);
        assertEquals(1, priority3to5Tasks.size());
        assertEquals(taskId1, priority3to5Tasks.get(0).id);

        // Filter by due date bounds
        List<Main.TaskView> dueBeforeJan15 = Main.API.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(1, dueBeforeJan15.size());
        assertEquals(taskId1, dueBeforeJan15.get(0).id);

        List<Main.TaskView> dueAfterDec31 = Main.API.list(null, null, null, null, null, "2023-12-31", null);
        assertEquals(2, dueAfterDec31.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        Main.API.create("Task C", 2, "2024-01-10", "Tag1");
        Main.API.create("Task B", 5, "2024-01-09", "Tag2");
        Main.API.create("Task A", 3, null, "Tag3");

        // List tasks and check default sorting (dueDate asc, nulls last, priority desc, id asc)
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task B", tasks.get(0).title);
        assertEquals("2024-01-09", tasks.get(0).dueIso);
        assertEquals("Task C", tasks.get(1).title);
        assertEquals("2024-01-10", tasks.get(1).dueIso);
        assertEquals("Task A", tasks.get(2).title);
        assertNull(tasks.get(2).dueIso);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n" +
                                 "2|Task B|5|null|false|home";
        assertEquals(expectedSummary, summary);
    }
}