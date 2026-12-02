import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]); // Bootstrap the main method
        this.api = new Main.API();
    }

    @Test
    void testReset() {
        // Create some tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Reset the repository
        api.reset();

        // Check that the repository is empty
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    void testCreateEditDelete() {
        // Create a task
        int id = api.create("Initial Title", 4, "2024-02-15", "Tag1", "Tag2");

        // Verify task creation
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Edit the task
        api.edit(id, "Updated Title", 2, "2024-02-14", "Tag3", "Tag4");

        // Verify task edit
        Main.TaskView editedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Title", editedTask.title);
        assertEquals(2, editedTask.priority);
        assertEquals(LocalDate.parse("2024-02-14"), editedTask.dueDate);
        assertEquals("tag3,tag4", editedTask.tagsCsv);

        // Delete the task
        api.delete(id);

        // Verify task deletion
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    void testValidation() {
        // Invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority", 6, null));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority", 0, null));

        // Invalid date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date", 3, "invalid-date"));

        // Valid task
        int id = api.create("Valid Task", 3, "2024-02-20", "ValidTag");
        assertNotNull(api.findById(id));

        // Normalize title and tags
        id = api.create("  Trim Me  ", 1, null, "  TagA  ", "TagB");
        Main.TaskView task = api.list(null, null, null, "TagA", null, null, null).get(0);
        assertEquals("trim me", task.title);
        assertEquals("taga,tagb", task.tagsCsv);
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = api.create("Complete Me", 4, "2024-02-25");

        // Mark as completed
        api.setCompleted(id, true);
        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.completed);

        // Mark as not completed
        api.setCompleted(id, false);
        Main.TaskView notCompletedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertFalse(notCompletedTask.completed);
    }

    @Test
    void testListFilterSort() {
        // Create tasks
        api.create("Task A", 4, "2024-02-15", "Work", "Urgent");
        api.create("Task B", 5, "2024-02-14", "Home");
        api.create("Task C", 4, "2024-02-14", "Work", "Normal");
        api.create("Task D", 3, null, "Home");
        api.create("Task E", 4, "2024-02-15", "Work");

        // Filter by completed
        api.setCompleted(2, true);
        List<Main.TaskView> filteredByCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(4, filteredByCompleted.size());

        // Filter by tag
        List<Main.TaskView> filteredByTag = api.list(null, null, null, "Work", null, null, null);
        assertEquals(3, filteredByTag.size());

        // Filter by priority range
        List<Main.TaskView> filteredByPriority = api.list(null, 4, 4, null, null, null, null);
        assertEquals(3, filteredByPriority.size());

        // Filter by due date bounds
        List<Main.TaskView> filteredByDueDate = api.list(null, null, null, null, "2024-02-15", "2024-02-14", null);
        assertEquals(2, filteredByDueDate.size());

        // Default sort order (dueDate ascending, priority descending, id ascending)
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        String expectedOrder = "id|title|priority|due|done|tags\n" +
                             "2|Task B|5|null|true|home\n" +
                             "4|Task D|3|null|false|home\n" +
                             "5|Task E|4|2024-02-15|false|work\n" +
                             "1|Task A|4|2024-02-15|false|work,urgent\n" +
                             "3|Task C|4|2024-02-14|false|work,normal";
        String summary = api.summarize(sortedTasks);
        assertEquals(expectedOrder, summary.replace("\r\n", "\n"));
    }

    @Test
    void testSummarize() {
        // Create tasks
        int id1 = api.create("Summary 1", 4, "2024-02-15", "Tag1");
        int id2 = api.create("Summary 2", 5, "2024-02-14", "Tag2");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Expected format
        String expected = "id|title|priority|due|done|tags\n" +
                          "2|summary 2|5|2024-02-14|false|tag2\n" +
                          "1|summary 1|4|2024-02-15|false|tag1";
        assertEquals(expected, summary.replace("\r\n", "\n"));
    }

    private boolean assertNotNull(Main.TaskView findById) {
        return findById != null;
    }
}