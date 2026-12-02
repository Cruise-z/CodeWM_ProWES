import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.MainClass.main(new String[]{}); // Call the main method to initialize anything required
        api = new Main.API();
        api.reset(); // Ensure a clean state for each test
    }

    @Test
    void testLifecycle() {
        // Testing create, edit, delete
        int id1 = api.create("Initial Task", 3, "2024-01-10", "Tag1", "Tag2");
        assertEquals(1, id1);

        // Verify task details via list method
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(id1, task.id());
        assertEquals("initial task", task.title());
        assertEquals(false, task.completed());
        assertEquals(3, task.priority());
        assertEquals("2024-01-10", task.dueIso());
        assertEquals("tag1,tag2", task.tagsCsv());

        // Edit some task attributes
        api.edit(id1, "Updated Task", 4, "2024-02-15", "NewTag1");
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        task = tasks.get(0);
        assertEquals(id1, task.id());
        assertEquals("updated task", task.title());
        assertEquals(false, task.completed());
        assertEquals(4, task.priority());
        assertEquals("2024-02-15", task.dueIso());
        assertEquals("newtag1,tag1,tag2", task.tagsCsv());

        // Soft delete the task
        api.delete(id1);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());

        // Verify deleting an already deleted task (negative case)
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> api.delete(id1));
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    void testCompletion() {
        // Testing completion state toggle
        int id1 = api.create("Test Task 1", 2, "2024-02-20", "TagA");
        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed());

        // Complete the task
        api.setCompleted(id1, true);
        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed());

        // Make sure we can't find it in non-completed list anymore
        List<Main.TaskView> nonCompletedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(0, nonCompletedTasks.size());

        // But in a request for completed ones
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
    }

    @Test
    void testFiltering_sorting_validation() {
        // Testing various filtering and sorting scenarios

        // Creating multiple tasks to check filters
        Integer id1 = api.create("Low Priority", 1, "2024-04-30", "Project", "Personal");
        Integer id2 = api.create("Normal Priority", 3, "2024-04-30", "Project", "Urgent");
        Integer id3 = api.create("High Priority", 5, null, "Urgent");
        Integer id4 = api.create("Completed Normal", 3, "2024-04-30", "Project", "Urgent");
        api.setCompleted(id4, true);

        // Check basic tag filtering - "Project"
        List<Main.TaskView> filteredByTag = api.list(null, null, null, "Project", null, null, null);
        assertEquals(3, filteredByTag.size());

        // Check completed filtering - true and false cases
        List<Main.TaskView> filteredByCompletionFalse = api.list(false, null, null, null, null, null, null);
        assertEquals(3, filteredByCompletionFalse.size());

        List<Main.TaskView> filteredByCompletionTrue = api.list(true, null, null, null, null, null, null);
        assertEquals(1, filteredByCompletionTrue.size());

        // Check range priority filtering - e.g., priority >= 2 and <= 4
        List<Main.TaskView> filteredByPriorityRange = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, filteredByPriorityRange.size());

        // Check date bounds filtering - e.g., due before 2024-06-30 and after 2024-04-30
        List<Main.TaskView> filteredByDue = api.list(null, null, null, null, "2024-06-30", "2024-04-30", null);
        assertEquals(4, filteredByDue.size());

        // Check sorting by default comparator (dueDate ascending, then priority descending, then id ascending)
        List<Main.TaskView> defaultSortedTaskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(id4, defaultSortedTaskViews.get(0).id()); // lower due date, lower priority
        assertEquals(id2, defaultSortedTaskViews.get(1).id()); // same due date, lower priority
        assertEquals(id1, defaultSortedTaskViews.get(2).id()); // same due date, lower priority
        assertEquals(id3, defaultSortedTaskViews.get(3).id()); // no due date, so comes at the end
    }

    @Test
    void testDeterministicSummarizes() {
        // Testing summary generation
        Integer id1 = api.create("Low Priority", 1, "2024-04-30", "Project", "Personal");
        Integer id2 = api.create("Normal Priority", 3, "2024-04-30", "Project", "Urgent");
        Integer id3 = api.create("High Priority", 5, null, "Urgent");
        Integer id4 = api.create("Completed Normal", 3, "2024-04-30", "Project", "Urgent");
        api.setCompleted(id4, true);

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);

        String expectedSummary = "4|completed normal|3|2024-04-30|true|personal,project,urgent\n" +
                                 "2|normal priority|3|2024-04-30|false|personal,project,urgent\n" +
                                 "1|low priority|1|2024-04-30|false|personal,project\n" +
                                 "3|high priority|5|null|false|urgent";

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Testing validation scenarios

        // Check null or empty title
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> api.create("", 2, "2024-04-30"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Check wrong ISO format date
        exception = assertThrows(IllegalStateException.class, () -> api.create("Invalid Date Example", 2, "31-31-3000"));
        assertEquals("Invalid date format", exception.getMessage());

        // Check out-of range priority
        exception = assertThrows(IllegalStateException.class, () -> api.create("Too High Priority", 6, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalStateException.class, () -> api.create("Too Low Priority", 0, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Check tag trimming & case normalization
        Integer id = api.create("Test Task 2", 2, "2024-04-30", "  TaG1   ", "  TaG2 ");
        List<Main.TaskView> taskViews = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("tag1,tag2", taskViews.get(0).tagsCsv());
    }
}