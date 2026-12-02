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
    void testFilteringAndSorting() {
        // Creating multiple tasks to check filtering and sorting
        // Task 1: Priority 2, Due "2024-02-20", Completed false, tagged as TagB
        // Task 2: Priority 4, Due "2024-02-19", Completed false, tagged as TagB
        // Task 3: Priority 4, Due "2024-02-30", Completed true, tagged as TagB, Duplicate priority
        // Task 4: Priority 4, Due "2024-02-30", Completed false, tagged as TagB, Duplicate priority
        // Task 5: Priority 4, Due "2024-02-30", Completed false, tagged as TagB, Duplicate priority
        // Task 6: Priority 4, Due "2024-02-30", Completed false, tagged as TagB, Duplicate priority
        // Task 7: Priority 4, Due "2024-02-30", Completed false, tagged as TagB, Duplicate priority
        // Task 8: Priority 4, Due "2024-02-30", Completed false, tagged as TagB, Duplicate priority

        // Creating a lot of similar high priority task (to check sorting)
        for (int i = 0; i < 6; i++) {
            api.create("Test Task High Prio " + i, 4, "2024-02-30", "TagB");
        }
        // Creating a lower priority task (to check sorting)
        for (int i = 0; i < 2; i++) {
            api.create("Test Task Low Prio " + i, 2, "2024-02-30", "TagB");
        }
        // Creating a task with no due date (to check sorting with null due date values)
        for (int i = 0; i < 2; i++) {
            api.create("Test Task No Due " + i, 2, null, "TagB");
        }
        // Complete one of the low priority task (to check sorting with completed)
        api.setCompleted(2, true);


        // Testing filtering and sorting
        List<Main.TaskView> filtered = api.list(
                null, 2, 4,  // No filter on complete, minimum and maximum on priority
                "TagB",       // Only tasks tagged as TagB
                "2024-02-30", // Tasks with their due date less then and equal this date
                "2024-02-30", // Tasks with their due date greater than and equal this date
                null          // No custom sort specification
        );

        assertEquals(5, filtered.size(), "There should be 4 tasks due 2024-02-30 and with priority in range 2 to 4 with TagB");
        for (Main.TaskView tv : filtered) {
            assertEquals("tagb", tv.tagsCsv());
        }
        assertTrue(filtered.contains(new Main.TaskView(2, "test task low prio 0", true, 2,  null, "tagb")));
        assertFalse(filtered.contains(new Main.TaskView(2, "test task low prio 0", false, 2,  null, "tagb")));
    }

    @Test
    void testSummary() {
        // Creating multiple tasks to check deterministic summary generation
        for (int i = 0; i < 2; i++) {
            api.create("Test Task Summary A " + i, 2, "2024-02-30", "TagB");
        }
        // Creating a lower priority task (to check sorting)
        for (int i = 0; i < 2; i++) {
            api.create("Test Task Summary B " + i, 4, "2024-02-30", "TagB");
        }
        // Creating a task with no due date (to check sorting with null due date values)
        for (int i = 0; i < 2; i++) {
            api.create("Test Task Summary C " + i, 4, null, "TagB");
        }
        // Complete one of the low priority task (to check sorting with completed)
        api.setCompleted(2, true);


        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);


        String expectedSummary = "1|test task summary a 0|2|2024-02-30|false|tagb\n"
                             + "2|test task summary b 0|4|2024-02-30|true|tagb\n"
                             + "3|test task summary c 0|4|null|false|tagb\n"
                             + "4|test task summary a 1|2|2024-02-30|false|tagb\n"
                             + "5|test task summary b 1|4|2024-02-30|false|tagb\n"
                             + "6|test task summary c 1|4|null|false|tagb";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Testing title validation
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> api.create("", 2, "2024-02-30", "TagB"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Testing priority validation
        exception = assertThrows(IllegalStateException.class, () -> api.create("Invalid Task", 0, "2024-02-30", "TagB"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Testing date format validation
        exception = assertThrows(IllegalStateException.class, () -> api.create("Invalid Task", 2, "30-02-2024", "TagB"));
        assertEquals("Invalid date format", exception.getMessage());

        // Testing duplicate id immutability on edit
        // Note: This test relies on previous task ids created
        // Trying to edit a task with an invalid priority
        Integer badPriority = 6;
        Integer validPriority = 4;
        String badDate = "invalid-date";      // This should throw an IllegalArgumentException
        String badTag1 = "Tag1";                // This should succeed
        String badTag2 = "Tag2";                // This should succeed
        String badTag3 = " ";                   // This should be discarded
        String badTag4 = "Tag4";                // This should succeed

        // Creating a task with an id of 4
        Integer id = api.create("Valid Task A", validPriority,  null,  badTag1, badTag2, badTag3, badTag4);

        // Testing editing priority outside of valid range throws exception
        exception = assertThrows(IllegalStateException.class, () -> api.edit(id,  null, badPriority,  null,  badTag1, badTag2, badTag3, badTag4));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Testing editing date with an invalid string format
        exception = assertThrows(IllegalStateException.class, () -> api.edit(id,  null,  validPriority,  badDate,  badTag1, badTag2, badTag3, badTag4));
        assertEquals("Invalid date format", exception.getMessage());

        // Testing editing task with no tags is valid since we allow an empty/null tag array
        // It should remove the existing tags
        api.edit(id,  null,  validPriority,  null);
        List<Main.TaskView> taskViewPostEdit = api.list(null,  null,  null,  null,  null,  null,  null);
        assertEquals("", taskViewPostEdit.get(taskViewPostEdit.size() - 1).tagsCsv()); // TaskView should be last

        // Testing editing task with valid tags
        // It should normalize them, discard duplicates and keep valid tags
        String goodTag1 = "TagA";                // This should succeed
        String goodTag2 = "TagA";                // This should be discarded as duplicate
        String goodTag3 = "TagB";                // This should succeed
        api.edit(id,  null,  validPriority,  null,  goodTag1, goodTag2, goodTag3);
        taskViewPostEdit = api.list(null,  null,  null,  null,  null,  null,  null);
        assertEquals("taga,tagb", taskViewPostEdit.get(taskViewPostEdit.size() - 1).tagsCsv()); // TaskView should be last
    }
}