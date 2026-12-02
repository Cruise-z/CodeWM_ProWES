import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset(); // Reset state before each test
    }

    @Test
    public void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == id1 && task.title.equals("Task A")));
        assertTrue(tasks.stream().anyMatch(task -> task.id == id2 && task.title.equals("Task B")));
    }

    @Test
    public void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2023-12-31", "Tag1");

        // Edit the task
        api.edit(id, "Updated Title", 5, "2024-01-01", "Tag2");

        // List the task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert updated task details
        assertEquals(1, tasks.size());
        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(id, updatedTask.id);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(5, updatedTask.priority);
        assertEquals("2024-01-01", updatedTask.dueIso);
        assertEquals("tag2", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // Delete one task
        api.delete(id1);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks
        assertEquals(1, tasks.size());
        assertEquals(2, tasks.get(0).id); // Only Task B remains
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Set one task as completed
        api.setCompleted(id1, true);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == id1 && task.completed));
        assertTrue(tasks.stream().anyMatch(task -> task.id == id2 && !task.completed));
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Set one task as completed
        api.setCompleted(id2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        // Assert completed tasks
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).id);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);

        // Assert incomplete tasks
        assertEquals(1, incompleteTasks.size());
        assertEquals(1, incompleteTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List tasks with tag "work"
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "work", null, null, null);

        // Assert tagged tasks
        assertEquals(1, taggedTasks.size());
        assertEquals("work", taggedTasks.get(0).tagsCsv);

        // List tasks with non-existent tag
        List<Main.TaskView> nonExistentTaggedTasks = api.list(null, null, null, "NonExistentTag", null, null, null);

        // Assert no tasks
        assertEquals(0, nonExistentTaggedTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Task A", 1, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 3, null, "Home");
        api.create("Task C", 5, null, "Home");

        // List tasks with priority range [2, 4]
        List<Main.TaskView> priorityRangeTasks = api.list(null, 2, 4, null, null, null, null);

        // Assert tasks within range
        assertEquals(1, priorityRangeTasks.size());
        assertEquals(2, priorityRangeTasks.get(0).id); // Only Task B within the range

        // List tasks with priority range [1, 5]
        List<Main.TaskView> fullRangeTasks = api.list(null, 1, 5, null, null, null, null);

        // Assert all tasks
        assertEquals(3, fullRangeTasks.size());

        // List tasks with priority range [4, 2] (invalid range)
        List<Main.TaskView> invalidRangeTasks = api.list(null, 4, 2, null, null, null, null);

        // Assert no tasks
        assertEquals(0, invalidRangeTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Task A", 1, "2023-12-30", "Work", "Urgent");
        api.create("Task B", 2, "2024-01-01", "Home");
        api.create("Task C", 3, "2024-01-02", "Home");

        // List tasks with due date after "2023-12-31" and before "2024-01-02"
        List<Main.TaskView> dueBoundTasks = api.list(null, null, null, null, "2024-01-02", "2023-12-31", null);

        // Assert tasks within bounds
        assertEquals(1, dueBoundTasks.size());
        assertEquals(2, dueBoundTasks.get(0).id); // Only Task B within the bounds

        // List tasks with no due date
        List<Main.TaskView> noDueDateTasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks
        assertEquals(3, noDueDateTasks.size());
    }

    @Test
    public void testDefaultSortOrder() {
        // Create tasks
        api.create("Task A", 1, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, null, "Home");
        api.create("Task C", 2, "2024-01-11", "Home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks in default sort order
        assertEquals(3, tasks.size());
        assertEquals(2, tasks.get(0).id); // Null dueDate first, lowest priority
        assertEquals(1, tasks.get(1).id); // Lowest dueDate second, higher priority
        assertEquals(3, tasks.get(2).id); // Highest dueDate last, higher priority
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 1, "2023-12-30", "Work", "Urgent");
        api.create("Task B", 2, null, "Home");
        api.create("Task C", 3, "2024-01-02", "Home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Assert summary
        String expectedSummary = 
            "2|Task B|2|||home\n" +
            "1|Task A|1|2023-12-30|||work,urgent\n" +
            "3|Task C|3|2024-01-02|||home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationRules() {
        // Validate invalid title
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 1, null);
        });

        // Validate invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 0, null);
        });

        // Validate invalid date format
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 1, "2023-13-32");
        });

        // Validate valid task creation
        api.create("Valid Title", 1, "2023-12-30", "ValidTag");
    }
}