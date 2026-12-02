import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent, true, StandardCharsets.UTF_8));
    }

    @Test
    void testMain() {
        Main.main(new String[]{});
        assertEquals("", outContent.toString().trim()); // Ensure main returns without side effects
    }

    @Test
    void testApiReset_create_and_delete() {
        Main.API api = new Main.API();
        api.reset();

        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, " home ");

        // Verify creation
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Delete a task
        api.delete(id1);

        // Verify deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id2, tasks.get(0).id);

        // Ensure ids are immutable
        assertEquals(id1 + 1, id2);
    }

    @Test
    void testApiEdit_and_completion() {
        Main.API api = new Main.API();
        api.reset();

        // Create a task
        int id = api.create("Initial Title", 2, "2024-02-01", "Personal");

        // Edit a task
        api.edit(id, "Updated Title", 4, "2024-02-15", " Home ", "Important");

        // Verify edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(id, task.id);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-15", task.dueIso);
        assertEquals("home,important", task.tagsCsv);

        // Complete the task
        api.setCompleted(id, true);

        // Verify completion
        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    void testApiFilters_and_sorting() {
        Main.API api = new Main.API();
        api.reset();

        // Create tasks
        api.create("Low Priority", 1, "2024-02-20", "Chores");
        api.create("Critical Work", 5, "2024-02-19", "Work");
        api.create("Future Task", 3, "2024-03-01", "Personal");

        // List tasks by completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, incompleteTasks.size());

        // List tasks by completed and specific tag
        List<Main.TaskView> workTasks = api.list(false, null, null, " work ", null, null, null);
        assertEquals(1, workTasks.size());

        // List tasks by priority range
        List<Main.TaskView> middlePriorityTasks = api.list(false, 2, 4, null, null, null, null);
        assertEquals(1, middlePriorityTasks.size());

        // List tasks by due date bounds
        List<Main.TaskView> upcomingTasks = api.list(false, null, null, null, "2024-02-28", "2024-02-19", null);
        assertEquals(1, upcomingTasks.size());

        // List tasks sorted by default comparator (dueDate ascending, then priority descending, then id ascending)
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(sortedTasks.get(0).dueIso, "2024-02-19");
        assertEquals(sortedTasks.get(0).priority, 5);
        assertEquals(sortedTasks.get(2).dueIso,  "2024-03-01");
    }

    @Test
    void testApiSummarize() {
        Main.API api = new Main.API();
        api.reset();

        // Create tasks
       api.create("Low Priority", 1, "2024-02-20", "Chores");
        api.create("Critical Work", 5, "2024-02-19", "Work");
        api.create("Future Task", 3, "2024-03-01", "Personal");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "3|Critical Work|5|2024-02-19|false|work\n1|Low Priority|1|2024-02-20|false|chores\n2|Future Task|3|2024-03-01|false|personal";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testApiValidation() {
        Main.API api = new Main.API();
        api.reset();

        // Validate title
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> api.create(null, 2, LocalDate.now().toString()));
        assertEquals("Invalid title", exception.getMessage());

        // Validate priority
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, LocalDate.now().toString()));
        assertEquals("Invalid priority", exception.getMessage());

        // Validate date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 2, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());

        // Normalize tags
        int id = api.create("Valid Title", 2, LocalDate.now().toString(), "  Normalized  ", "Tag1");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(id, tasks.get(0).id);
        assertEquals("normalized,tag1", tasks.get(0).tagsCsv);
    }
}