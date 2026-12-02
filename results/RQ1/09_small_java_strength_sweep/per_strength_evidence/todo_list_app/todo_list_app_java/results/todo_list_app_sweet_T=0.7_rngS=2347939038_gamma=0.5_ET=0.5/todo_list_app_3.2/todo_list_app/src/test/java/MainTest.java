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
    void testCrudOperations() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Verify creation
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        Main.API.edit(id1, "Updated Task A", 4, "2024-02-15", "UpdatedTag");
        Main.TaskView editedTaskA = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", editedTaskA.getTitle());
        assertEquals(4, editedTaskA.getPriority());
        assertEquals("2024-02-15", editedTaskA.getDueIso());
        assertEquals("updatedtag", editedTaskA.getTagsCsv());

        // Delete task
        Main.API.delete(id2);
        List<Main.TaskView> remainingTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertEquals(id1, remainingTasks.get(0).getId());

        // Attempt to edit a deleted task
        Main.API.edit(id2, "Deleted Task", 2, "2024-02-20"); // Should not change anything
        remainingTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
    }

    @Test
    void testCompletionToggle() {
        // Create tasks
        int id1 = Main.API.create("Task C", 2, "2024-02-20");
        int id2 = Main.API.create("Task D", 4, null);

        // Set completion
        Main.API.setCompleted(id1, true);
        Main.API.setCompleted(id2, true);

        // Verify completion
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());

        // Unset completion
        Main.API.setCompleted(id1, false);

        // Verify completion
        completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).getId());
    }

    @Test
    void testFilteringAndSorting() {
        // Create tasks
        Main.API.create("Task E", 2, "2024-02-20", "Office", "Urgent");
        Main.API.create("Task F", 4, "2024-02-25", "Office", "Important");
        Main.API.create("Task G", 4, "2024-02-20", "Home");
        Main.API.create("Task H", 1, null, "Personal");

        // Filter by completed
        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(4, incompleteTasks.size());

        // Filter by tag
        List<Main.TaskView> officeTasks = Main.API.list(null, null, null, "office", null, null, null);
        assertEquals(2, officeTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority4Tasks = Main.API.list(null, 4, 4, null, null, null, null);
        assertEquals(2, priority4Tasks.size());

        // Filter by due date bounds
        List<Main.TaskView> withinDatesTasks = Main.API.list(null, null, null, null, "2024-02-25", "2024-02-20", null);
        assertEquals(2, withinDatesTasks.size());

        // Sort default order (dueDate asc, priority desc, id asc)
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("2024-02-20", sortedTasks.get(0).getDueIso());
        assertEquals("2024-02-20", sortedTasks.get(1).getDueIso());
        assertEquals("2024-02-25", sortedTasks.get(2).getDueIso());
        assertNull(sortedTasks.get(3).getDueIso());
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        Main.API.create("Task I", 2, "2024-02-20", "Office", "Urgent");
        Main.API.create("Task J", 4, "2024-02-25", "Office", "Important");
        Main.API.create("Task K", 4, "2024-02-20", "Home");
        Main.API.create("Task L", 1, null, "Personal");

        // Summarize tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        // Verify summary format and content
        String expectedSummary =
                "1|Task I|2|2024-02-20|false|office,urgent\n" +
                "3|Task K|4|2024-02-20|false|home\n" +
                "2|Task J|4|2024-02-25|false|office,important\n" +
                "4|Task L|1||false|personal";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Validate title and priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("", 0, "2024-02-20"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Valid Title", 6, "2024-02-20"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate date format
        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Valid Title", 3, "invalid-date"));
        assertEquals("Invalid date format: invalid-date", exception.getMessage());

        // Validate tag normalization
        Main.API.create("Valid Title", 3, null, " Tag1 ", " TAG2 ");
        List<Main.TaskView> taskView = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("tag1,tag2", taskView.get(0).getTagsCsv());
    }
}