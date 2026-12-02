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
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // Validate task IDs
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create a task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 6, "2024-01-11");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create a task with invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 3, "invalid-date");
        });
        assertEquals("Invalid date format, expected yyyy-MM-dd", exception.getMessage());

        // Edit task
        Main.API.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Updated Tag");

        // Delete task
        Main.API.delete(taskId2);

        // Verify task existence after deletion
        assertFalse(Main.API.list(null, null, null, null, null, null, null).stream()
                .anyMatch(taskView -> taskView.id == taskId2));
    }

    @Test
    void testCompletionToggleAndFiltering() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, "2024-02-15", "Home");

        // Set completion status
        Main.API.setCompleted(1, true);

        // Filter tasks by completion
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, completedTasks.get(0).id);

        // Filter tasks by tag
        List<Main.TaskView> workTagTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTagTasks.size());
        assertEquals(1, workTagTasks.get(0).id);

        // Filter tasks by priority range
        List<Main.TaskView> priorityTasks = Main.API.list(null, 4, 5, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter tasks by due date bounds
        List<Main.TaskView> dueBoundTasks = Main.API.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(1, dueBoundTasks.size());
        assertEquals(2, dueBoundTasks.get(0).id);
    }

    @Test
    void testSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, "2024-02-15", "Home");
        Main.API.create("Task C", 4, null, "Urgent");

        // List tasks with default sorting
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(1, tasks.get(0).id); // due 2024-01-10
        assertEquals(2, tasks.get(1).id); // due 2024-02-15
        assertEquals(3, tasks.get(2).id); // due null (last)

        // Verify task attributes
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(false, tasks.get(0).completed);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("work", tasks.get(0).tagsCsv);

        assertEquals("Task B", tasks.get(1).title);
        assertEquals(false, tasks.get(1).completed);
        assertEquals(5, tasks.get(1).priority);
        assertEquals("2024-02-15", tasks.get(1).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);

        assertEquals("Task C", tasks.get(2).title);
        assertEquals(false, tasks.get(2).completed);
        assertEquals(4, tasks.get(2).priority);
        assertNull(tasks.get(2).dueIso);
        assertEquals("urgent", tasks.get(2).tagsCsv);
    }

    @Test
    void testSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // Summarize tasks
        String summary = Main.API.summarize(Main.API.list(null, null, null, null, null, null, null));
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }
}