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
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Verify task creation
        assertNotNull(Main.API.findById(id1).orElse(null));
        assertNotNull(Main.API.findById(id2).orElse(null));

        // Attempt to create invalid priority/title/date/tag normalization
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("", 6, "invalid-date", "InvalidTag"));
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task C", 0, "2024-01-15"));

        // Edit tasks
        Main.API.edit(id1, "Updated Task A", 4, "2024-02-10", "UpdatedWork", "UpdatedUrgent");
        Main.API.edit(id2, "Updated Task B", null, null, "UpdatedHome");

        // Verify task edits
        var updatedTask1 = Main.API.findById(id1).orElse(null);
        assertNotNull(updatedTask1);
        assertEquals("Updated Task A", updatedTask1.getTitle());
        assertEquals(4, updatedTask1.getPriority());
        assertEquals(LocalDate.parse("2024-02-10"), updatedTask1.getDueDate());
        assertTrue(updatedTask1.getTags().contains("updatedwork"));
        assertTrue(updatedTask1.getTags().contains("updatedurgent"));

        var updatedTask2 = Main.API.findById(id2).orElse(null);
        assertNotNull(updatedTask2);
        assertEquals("Updated Task B", updatedTask2.getTitle());
        assertNull(updatedTask2.getDueDate());
        assertTrue(updatedTask2.getTags().contains("updatedhome"));

        // Delete tasks
        Main.API.delete(id1);
        Main.API.delete(id2);

        // Verify task deletions
        assertFalse(Main.API.findById(id1).isPresent());
        assertFalse(Main.API.findById(id2).isPresent());

        // Verify deterministic id immutability
        int id3 = Main.API.create("Task C", 2, "2024-02-20");
        Main.API.create("Task D", 1, "2024-02-21");
        Main.API.create("Task E", 5, "2024-02-22");
        Main.API.create("Task F", 4, "2024-02-23");
        Main.API.create("Task G", 3, "2024-02-24");
        Main.API.create("Task H", 2, "2024-02-25");

        Main.API.edit(id3, "Updated Task C", 3, "2024-02-26");
        var updatedTask3 = Main.API.findById(id3).orElse(null);
        assertNotNull(updatedTask3);
        assertEquals(id3, updatedTask3.getId());

        // Verify validation exceptions
        assertThrows(IllegalArgumentException.class, () -> Main.API.edit(999, "Nonexistent Task", 3, "2024-02-26"));
    }

    @Test
    void testCompletionToggleAndFiltering() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 4, "2024-02-15", "Work");
        Main.API.create("Task D", 2, "2024-02-15", "Personal");
        Main.API.create("Task E", 1, "2024-02-15", "Personal");
        Main.API.create("Task F", 5, "2024-02-15", "Home");
        Main.API.create("Task G", 4, "2024-02-15", "Work");

        // Toggle completion
        Main.API.setCompleted(2, true);
        Main.API.setCompleted(6, true);

        // Verify filtering by completed
        List<TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());

        // Verify filtering by tag
        List<TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(4, workTasks.size());

        // Verify filtering by priority range
        List<TaskView> priority2To4Tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2To4Tasks.size());

        // Verify filtering by due bounds
        LocalDate dueBefore = LocalDate.parse("2024-02-15");
        LocalDate dueAfter = LocalDate.parse("2024-02-15");
        List<TaskView> dueBoundTasks = Main.API.list(null, null, null, null, dueBefore, dueAfter, null);
        assertEquals(2, dueBoundTasks.size());

        // Verify default sort order (due asc, nulls last; then priority desc; then id asc)
        List<TaskView> allTasksSorted = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(7, allTasksSorted.size());
        assertEquals(LocalDate.parse("2024-01-10"), allTasksSorted.get(0).dueIso);
        assertEquals(LocalDate.parse("2024-02-15"), allTasksSorted.get(2).dueIso);
        assertEquals(LocalDate.parse("2024-02-15"), allTasksSorted.get(6).dueIso);
        assertEquals(5, allTasksSorted.get(2).priority);
        assertEquals(2, allTasksSorted.get(6).priority);
        assertEquals(2, allTasksSorted.get(2).id);
        assertEquals(6, allTasksSorted.get(6).id);
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 4, "2024-02-15", "Work");
        Main.API.create("Task D", 2, "2024-02-15", "Personal");
        Main.API.create("Task E", 1, "2024-02-15", "Personal");
        Main.API.create("Task F", 5, "2024-02-15", "Home");
        Main.API.create("Task G", 4, "2024-02-15", "Work");

        // Toggle completion
        Main.API.setCompleted(2, true);
        Main.API.setCompleted(6, true);

        // Verify deterministic summarizer
        List<TaskView> allTasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(allTasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|work,urgent\n" +
                                "2|Task B|5|null|true|home\n" +
                                "3|Task C|4|2024-02-15|false|work\n" +
                                "4|Task D|2|2024-02-15|false|personal\n" +
                                "5|Task E|1|2024-02-15|false|personal\n" +
                                "6|Task F|5|2024-02-15|true|home\n" +
                                "7|Task G|4|2024-02-15|false|work";
        assertEquals(expectedSummary, summary);
    }
}