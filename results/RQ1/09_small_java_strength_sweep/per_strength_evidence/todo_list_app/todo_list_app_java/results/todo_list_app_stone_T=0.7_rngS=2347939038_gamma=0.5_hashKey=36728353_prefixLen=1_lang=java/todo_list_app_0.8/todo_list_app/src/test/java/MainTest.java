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
    void testCrudOperationsAndValidation() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate creation
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, null, "Updated", "Tag");
        List<Main.TaskView> tasksAfterEdit = api.list(null, null, null, null, null, null, null);
        assertEquals("Updated Task A", tasksAfterEdit.get(0).title);
        assertEquals(4, tasksAfterEdit.get(0).priority);
        assertEquals("updated,tag", tasksAfterEdit.get(0).tagsCsv);

        // Delete task
        api.delete(id1);
        List<Main.TaskView> tasksAfterDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());

        // Validate priority range
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id2, "Invalid Priority Task", 0, null));

        // Validate date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 3, "2024-01-32"));

        // Validate tag normalization
        List<Main.TaskView> tasksWithTagNormalization = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, tasksWithTagNormalization.size());
        assertEquals("home", tasksWithTagNormalization.get(0).tagsCsv);
    }

    @Test
    void testCompletionToggleAndFiltering() {
        // Create tasks
        api.create("Task C", 2, "2023-12-01", "Personal");
        api.create("Task D", 1, "2023-11-15", "Work");
        api.create("Task E", 5, null, "Home");

        // Set completion status
        api.setCompleted(1, true);
        api.setCompleted(3, true);

        // Filter by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(2, lowPriorityTasks.size());

        // Filter by due date bounds
        LocalDate before = LocalDate.parse("2023-12-31");
        LocalDate after = LocalDate.parse("2023-11-01");
        List<Main.TaskView> dueDateFilteredTasks = api.list(null, null, null, null, before.toString(), after.toString(), null);
        assertEquals(2, dueDateFilteredTasks.size());
    }

    @Test
    void testSorting() {
        // Create tasks
        api.create("Task F", 3, "2024-01-01", "Tag1");
        api.create("Task G", 1, "2023-12-31", "Tag2");
        api.create("Task H", 5, null, "Tag3");
        api.create("Task I", 5, "2024-01-01", "Tag4");

        // List tasks with default sorting
        List<Main.TaskView> defaultSortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2|Task G|1|2023-12-31|false|tag2", defaultSortedTasks.get(0).toString());
        assertEquals("1|Task F|3|2024-01-01|false|tag1", defaultSortedTasks.get(1).toString());
        assertEquals("4|Task I|5|2024-01-01|false|tag4", defaultSortedTasks.get(2).toString());
        assertEquals("3|Task H|5|null|false|tag3", defaultSortedTasks.get(3).toString());

        // Custom sorting not implemented in this example
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task J", 2, "2023-11-01", "School");
        api.create("Task K", 4, "2023-12-01", "Work");
        api.setCompleted(1, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task J|2|2023-11-01|true|school\n2|Task K|4|2023-12-01|false|work";
        assertEquals(expectedSummary, summary);
    }
}