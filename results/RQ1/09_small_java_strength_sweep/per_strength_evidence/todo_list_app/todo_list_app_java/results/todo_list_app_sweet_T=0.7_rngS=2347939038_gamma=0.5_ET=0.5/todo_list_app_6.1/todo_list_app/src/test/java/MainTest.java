import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Important");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Verify task details
        Main.TaskView taskA = tasks.stream().filter(t -> t.id == id1).findFirst().orElse(null);
        assertNotNull(taskA);
        assertEquals("Updated Task A", taskA.title);
        assertEquals(4, taskA.priority);
        assertEquals("2024-02-15", taskA.dueIso);
        assertEquals("important", taskA.tagsCsv);

        Main.TaskView taskB = tasks.stream().filter(t -> t.id == id2).findFirst().orElse(null);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);

        // Delete task
        api.delete(id1);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertNull(tasks.stream().filter(t -> t.id == id1).findFirst().orElse(null));
    }

    @Test
    void testCompletionToggle() {
        int id = api.create("Complete Task", 2, "2024-02-20", "Personal");
        assertFalse(api.list(null, null, null, null, null, null, null)
                .stream()
                .filter(t -> t.id == id)
                .findFirst()
                .orElse(Main.TaskView.builder().completed(false).build())
                .completed);

        api.setCompleted(id, true);
        assertTrue(api.list(null, null, null, null, null, null, null)
                .stream()
                .filter(t -> t.id == id)
                .findFirst()
                .orElse(Main.TaskView.builder().completed(false).build())
                .completed);
    }

    @Test
    void testFilteringRules() {
        // Create tasks
        api.create("Low Priority", 1, "2024-04-30", "Chores");
        api.create("Mid Priority", 3, "2024-04-30", "School");
        api.create("High Priority", 5, "2024-04-30", "Work");
        api.create("Completed Task", 2, "2024-04-30", "Personal");
        api.setCompleted(4, true);

        // Filter by completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, incompleteTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(1, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> middlePriorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, middlePriorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> aprilTasks = api.list(null, null, null, null, "2024-04-30", "2024-04-30", null);
        assertEquals(4, aprilTasks.size());
    }

    @Test
    void testSortingRules() {
        // Create tasks
        api.create("Z Last Task", 2, "2024-12-31", "Tag1");
        api.create("Y Middle Task", 4, "2024-06-15", "Tag2");
        api.create("X First Task", 4, null, "Tag3");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        // Verify default sorting
        assertEquals("X First Task", tasks.get(0).title); // due date null comes first
        assertEquals("Y Middle Task", tasks.get(1).title); // higher priority comes next
        assertEquals("Z Last Task", tasks.get(2).title); // lower id comes last
    }

    @Test
    void testDeterministicSummarizes() {
        // Create tasks
        api.create("First Task", 2, "2024-04-30", "Tag1");
        api.create("Second Task", 4, "2024-06-15", "Tag2, tag3");
        api.create("Third Task", 4, null, "Tag4");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|First Task|2|2024-04-30|false|tag1\n" +
                                 "2|Second Task|4|2024-06-15|false|tag2,tag3\n" +
                                 "3|Third Task|4|null|false|tag4";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidationRules() {
        // Validate title
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 2, "2024-04-30"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate priority
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority", 0, "2024-04-30"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date", 2, "31-31-3000"));
        assertEquals("Invalid date format. Expected: yyyy-MM-dd", exception.getMessage());

        // Validate tag normalization
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());

        // Normalize tags
        id = api.create("Normalize Tags", 2, "2024-04-30", "  TaG1   ", "Tag2, TAG3");
        tasks = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(1, tasks.size());

        // Check tag normalization
        Main.TaskView task = tasks.get(0);
        assertEquals("tag1,tag2,tag3", task.tagsCsv);
    }
}