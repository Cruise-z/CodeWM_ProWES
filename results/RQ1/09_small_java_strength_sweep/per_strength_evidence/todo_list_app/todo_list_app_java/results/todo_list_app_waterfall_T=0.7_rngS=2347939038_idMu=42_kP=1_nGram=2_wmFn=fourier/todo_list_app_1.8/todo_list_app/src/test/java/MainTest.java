import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateEditDeleteTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate creation
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(id1, "Updated Task A", 2, null, "Updated", "Tag");

        // Validate edit
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("updated,tag", tasks.get(0).tagsCsv);

        // Delete task
        api.delete(id2);

        // Validate deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    void testValidation() {
        // Invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, null));

        // Invalid date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 3, "invalid-date"));

        // Empty title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, null));
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2023-12-31", "Personal");
        api.create("Task D", 2, "2024-01-15", "Work");

        // Set some tasks as completed
        api.setCompleted(2, true);
        api.setCompleted(4, true);

        // List all incomplete tasks with priority >= 2 and due before 2024-01-15
        List<Main.TaskView> tasks = api.list(false, 2, null, null, "2024-01-15", null, null);

        // Validate list
        assertEquals(2, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task D", tasks.get(1).title);

        // Validate default sort order
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", Main.API.summarize(tasks));

        // List all tasks by tag "Work"
        tasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", Main.API.summarize(tasks.subList(0, 1)));
        assertEquals("4|Task D|2|2024-01-15|true|work", Main.API.summarize(tasks.subList(1, 2)));

        // List all completed tasks
        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("2|Task B|5||true|home", Main.API.summarize(tasks.subList(0, 1)));
        assertEquals("4|Task D|2|2024-01-15|true|work", Main.API.summarize(tasks.subList(1, 2)));
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2023-12-31", "Personal");
        api.create("Task D", 2, "2024-01-15", "Work");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Validate deterministic summary
        String expectedSummary =
            "3|Task C|1|2023-12-31|false|personal\n" +
            "1|Task A|3|2024-01-10|false|urgent,work\n" +
            "4|Task D|2|2024-01-15|false|work\n" +
            "2|Task B|5||false|home";
        assertEquals(expectedSummary, api.summarize(tasks));
    }
}