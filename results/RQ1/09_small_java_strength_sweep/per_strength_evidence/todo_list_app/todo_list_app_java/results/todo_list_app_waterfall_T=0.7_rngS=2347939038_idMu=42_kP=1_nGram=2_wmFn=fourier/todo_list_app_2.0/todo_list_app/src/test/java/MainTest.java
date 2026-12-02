import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @BeforeEach
    void setUp() {
        // Reset the API before each test
        Main.API.reset();
    }

    @Test
    void testCreateEditDeleteTasks() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit a task
        Main.API.edit(id1, "Updated Task A", 2, "2024-02-15", "Work", "Important");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Verify updated task details
        assertTrue(tasks.stream().anyMatch(task ->
                task.id == id1 &&
                task.title.equals("Updated Task A") &&
                task.priority == 2 &&
                task.dueIso.equals("2024-02-15") &&
                task.tagsCsv.equals("important,work")
        ));

        // Delete a task
        Main.API.delete(id1);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    void testSetCompletedAndFilterByCompleted() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Set completion status
        Main.API.setCompleted(id1, true);
        Main.API.setCompleted(id2, false);

        // List completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id2, incompleteTasks.get(0).id);
    }

    @Test
    void testFilterByTagAndPriority() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");
        int id3 = Main.API.create("Task C", 3, "2024-02-15", "Work");

        // List tasks with tag "Work" and priority 3
        List<Main.TaskView> filteredTasks = Main.API.list(null, 3, 3, "work", null, null, null);
        assertEquals(2, filteredTasks.size());
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == id1));
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == id3));
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work");
        int id2 = Main.API.create("Task B", 5, "2024-02-15", "Home");
        int id3 = Main.API.create("Task C", 1, null, "Home");

        // List tasks due between 2024-01-01 and 2024-01-31
        List<Main.TaskView> filteredTasks = Main.API.list(null, null, null, null, "2024-01-31", "2024-01-01", null);
        assertEquals(1, filteredTasks.size());
        assertEquals(id1, filteredTasks.get(0).id);
    }

    @Test
    void testDefaultSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-01", "Personal");
        Main.API.create("Task D", 2, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Verify default sorting: dueDate asc (nulls last), priority desc, id asc
        assertEquals(4, tasks.size());
        assertEquals(Arrays.asList(3, 1, 2, 4), tasks.stream().map(task -> task.id).collect(Collectors.toList()));
    }

    @Test
    void testSummarize() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Task A|3|2024-01-10|false|urgent,work",
                "2|Task B|5||false|home"
        );
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidationFailures() {
        // Attempt to create a task with an invalid title
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work");
        });

        // Attempt to create a task with an invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 0, "2024-01-10", "Work");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 6, "2024-01-10", "Work");
        });

        // Attempt to create a task with an invalid date
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 3, "2024-13-10", "Work");
        });

        // Attempt to edit a task with an invalid title
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work");
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(id1, "", 3, "2024-01-10", "Work");
        });

        // Attempt to edit a task with an invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(id1, "Task A", 0, "2024-01-10", "Work");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(id1, "Task A", 6, "2024-01-10", "Work");
        });

        // Attempt to edit a task with an invalid date
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(id1, "Task A", 3, "2024-13-10", "Work");
        });
    }
}