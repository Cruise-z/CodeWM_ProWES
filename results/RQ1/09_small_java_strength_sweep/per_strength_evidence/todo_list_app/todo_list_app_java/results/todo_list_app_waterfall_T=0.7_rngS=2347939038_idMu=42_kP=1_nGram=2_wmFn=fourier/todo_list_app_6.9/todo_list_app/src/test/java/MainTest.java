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
        Main.API.edit(id1, "Updated Task A", 2, null, "Important");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Validate edited task
        assertTrue(tasks.stream().anyMatch(task ->
                task.id == id1 &&
                task.title.equals("Updated Task A") &&
                task.priority == 2 &&
                task.tagsCsv.contains("important") &&
                task.tagsCsv.contains("work")
        ));

        // Delete a task
        Main.API.delete(id1);

        // List all tasks again
        List<Main.TaskView> tasksAfterDelete = Main.API.list(null, null, null, null, null, null, null);

        // Validate task deletion
        assertEquals(1, tasksAfterDelete.size());
        assertEquals(id2, tasksAfterDelete.get(0).id);
    }

    @Test
    void testTaskValidation() {
        // Attempt to create a task with an invalid title
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work", "Urgent");
        });

        // Attempt to create a task with an invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });

        // Attempt to create a task with an invalid date
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 3, "2024-02-30", "Work", "Urgent");
        });
    }

    @Test
    void testTaskFilteringAndSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-11", "Home", "Urgent");

        // List tasks with filter by completed status
        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(3, incompleteTasks.size());

        // List tasks with filter by tag
        List<Main.TaskView> homeTasks = Main.API.list(null, null, null, "home", null, null, null);
        assertEquals(2, homeTasks.size());

        // List tasks with filter by priority range
        List<Main.TaskView> priority2to5Tasks = Main.API.list(null, 2, 5, null, null, null, null);
        assertEquals(3, priority2to5Tasks.size());

        // List tasks with filter by due date bounds
        List<Main.TaskView> dueBeforeJan11Tasks = Main.API.list(null, null, null, null, "2024-01-11", null, null);
        assertEquals(2, dueBeforeJan11Tasks.size());

        // List tasks with filter by completed status and tag
        List<Main.TaskView> incompleteWorkTasks = Main.API.list(false, null, null, "work", null, null, null);
        assertEquals(1, incompleteWorkTasks.size());

        // List tasks with sorting
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("2024-01-10", sortedTasks.get(0).dueIso);
        assertEquals("2024-01-11", sortedTasks.get(1).dueIso);
        assertEquals(null, sortedTasks.get(2).dueIso);
    }

    @Test
    void testTaskSummarization() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.setCompleted(2, true);

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        assertEquals(
                "1|Task A|3|2024-01-10||work,urgent\n" +
                "2|Task B|5||done|home",
                summary
        );
    }
}