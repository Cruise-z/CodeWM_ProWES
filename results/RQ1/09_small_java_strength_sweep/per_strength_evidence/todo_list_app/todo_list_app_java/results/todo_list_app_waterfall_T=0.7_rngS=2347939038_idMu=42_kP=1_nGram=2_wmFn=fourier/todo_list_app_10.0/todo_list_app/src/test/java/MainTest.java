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
    void testTaskCompletion() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Set tasks completion status
        Main.API.setCompleted(id1, true);
        Main.API.setCompleted(id2, false);

        // List completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);

        // Validate completed task
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        // List not completed tasks
        List<Main.TaskView> notCompletedTasks = Main.API.list(false, null, null, null, null, null, null);

        // Validate not completed task
        assertEquals(1, notCompletedTasks.size());
        assertEquals(id2, notCompletedTasks.get(0).id);
    }

    @Test
    void testTaskFiltering() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // List tasks by priority range
        List<Main.TaskView> priorityTasks = Main.API.list(null, 2, 5, null, null, null, null);

        // Validate priority range filtering
        assertEquals(2, priorityTasks.size());

        // List tasks by tag
        List<Main.TaskView> taggedTasks = Main.API.list(null, null, null, "work", null, null, null);

        // Validate tag filtering
        assertEquals(1, taggedTasks.size());
        assertEquals(id1, taggedTasks.get(0).id);

        // List tasks by due date
        List<Main.TaskView> dueDateTasks = Main.API.list(null, null, null, null, "2024-01-11", "2024-01-09", null);

        // Validate due date filtering
        assertEquals(1, dueDateTasks.size());
        assertEquals(id1, dueDateTasks.get(0).id);
    }

    @Test
    void testTaskSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-11", "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Validate default sorting: dueDate asc (nulls last), priority desc, id asc
        assertEquals(3, tasks.size());
        assertEquals(2, tasks.get(0).id); // Task B (no dueDate)
        assertEquals(1, tasks.get(1).id); // Task A (earlier dueDate)
        assertEquals(3, tasks.get(2).id); // Task C (later dueDate)

        // List all tasks with custom sorting: priority asc
        List<Main.TaskView> prioritySortedTasks = Main.API.list(null, null, null, null, null, null, "priority");

        // Validate custom sorting: priority asc
        assertEquals(3, prioritySortedTasks.size());
        assertEquals(3, prioritySortedTasks.get(0).id); // Task C (lowest priority)
        assertEquals(1, prioritySortedTasks.get(1).id); // Task A (middle priority)
        assertEquals(2, prioritySortedTasks.get(2).id); // Task B (highest priority)
    }

    @Test
    void testTaskSummarization() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);

        // Validate summary
        String expectedSummary = String.join("\n",
                "1|Task A|3|2024-01-10|false|work,urgent",
                "2|Task B|5||false|home"
        );
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Validate invalid title
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work", "Urgent");
        });

        // Validate invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });

        // Validate invalid due date
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 3, "2024-13-10", "Work", "Urgent");
        });
    }
}