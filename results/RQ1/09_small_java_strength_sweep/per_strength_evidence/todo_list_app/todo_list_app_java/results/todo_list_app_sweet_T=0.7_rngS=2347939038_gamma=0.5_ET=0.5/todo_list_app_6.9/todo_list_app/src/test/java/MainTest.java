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
    void testFullLifecycle() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 2, "2024-02-15", "Important");
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals("2|Updated Task A|2|2024-02-15|false|important", taskViews.get(0).id + "|" + taskViews.get(0).title + "|" + taskViews.get(0).priority + "|" + taskViews.get(0).dueIso + "|" + taskViews.get(0).completed + "|" + taskViews.get(0).tagsCsv);

        // Complete task
        api.setCompleted(id2, true);
        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals("2|Task B|5|null|true|home", taskViews.get(0).id + "|" + taskViews.get(0).title + "|" + taskViews.get(0).priority + "|" + taskViews.get(0).dueIso + "|" + taskViews.get(0).completed + "|" + taskViews.get(0).tagsCsv);

        // Delete task
        api.delete(id1);
        taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(id2, taskViews.get(0).id);

        // Summarize tasks
        String summary = api.summarize(taskViews);
        assertEquals("2|Task B|5|null|true|home", summary);
    }

    @Test
    void testFilterByPriorityAndTag() {
        // Create tasks
        api.create("Low Priority", 1, "2024-04-30", "Personal");
        api.create("Normal Priority", 3, "2024-04-30", "Work");
        api.create("High Priority", 5, "2024-04-30", "Personal");

        // Filter by priority range and tag
        List<Main.TaskView> taskViews = api.list(null, 2, 4, "Personal", null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Low Priority", taskViews.get(0).title);
    }

    @Test
    void testSortByDueDateAndPriority() {
        // Create tasks
        api.create("First Task", 4, "2024-02-15", "Personal");
        api.create("Second Task", 2, "2024-02-15", "Work");
        api.create("Third Task", 2, "2024-02-30", "Personal");
        api.create("Fourth Task", 4, null, "Work");

        // List tasks and check sorting
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(
                "Third Task|2|2024-02-30|false|personal," +
                "First Task|4|2024-02-15|false|personal," +
                "Second Task|2|2024-02-15|false|work," +
                "Fourth Task|4|null|false|work",
                taskViews.stream()
                        .map(t -> t.title + "|" + t.priority + "|" + t.dueIso + "|" + t.completed + "|" + t.tagsCsv)
                        .collect(Collectors.joining(","))    
        );
    }

    @Test
    void testValidation() {
        // Validate title
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 2, "2024-02-15", "Personal"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate priority
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority", 6, "2024-02-15", "Personal"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date", 2, "invalid-date", "Personal"));
        assertEquals("Invalid date format. Expected: yyyy-MM-dd", exception.getMessage());

        // Validate tag format
        List<Main.TaskView> taskViews = api.list(null, null, null, "Invalid#Tag", null, null, null);
        assertTrue(taskViews.isEmpty());
    }
}