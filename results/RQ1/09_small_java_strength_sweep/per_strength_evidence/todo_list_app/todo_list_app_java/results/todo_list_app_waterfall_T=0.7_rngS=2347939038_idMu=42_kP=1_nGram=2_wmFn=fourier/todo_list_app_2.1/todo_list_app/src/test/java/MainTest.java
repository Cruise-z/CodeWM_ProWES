import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        // Reset the API before each test to ensure a clean state
        Main.API.reset();
    }

    @Test
    void testCreateAndListTasks() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());

        // Verify Task A details
        Main.TaskView taskA = tasks.stream().filter(task -> task.id == id1).findFirst().orElse(null);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("urgent,work", taskA.tagsCsv);

        // Verify Task B details
        Main.TaskView taskB = tasks.stream().filter(task -> task.id == id2).findFirst().orElse(null);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    void testEditTask() {
        // Create a task
        int id = Main.API.create("Initial Title", 2, "2024-01-15", "Tag1");

        // Edit the task
        Main.API.edit(id, "Updated Title", 4, "2024-02-15", "Tag2");

        // List the task to verify updates
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView updatedTask = tasks.get(0);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-15", updatedTask.dueIso);
        assertEquals("tag2", updatedTask.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        // Create a task
        int id = Main.API.create("To Delete", 1, "2024-01-16", "Tag1");

        // Delete the task
        Main.API.delete(id);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = Main.API.create("Complete Me", 5, null, "Tag1");

        // Mark the task as completed
        Main.API.setCompleted(id, true);

        // List the task to verify completion status
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView completedTask = tasks.get(0);
        assertTrue(completedTask.completed);
    }

    @Test
    void testFilterByCompleted() {
        // Create tasks
        Main.API.create("Completed Task", 1, null, "Tag1");
        Main.API.create("Incomplete Task", 2, null, "Tag2");
        Main.API.setCompleted(1, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Completed Task", completedTasks.get(0).title);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Incomplete Task", incompleteTasks.get(0).title);
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        Main.API.create("Task 1", 1, null, "Tag1");
        Main.API.create("Task 2", 2, null, "Tag2");
        Main.API.create("Task 3", 3, null, "Tag1", "Tag2");

        // List tasks with Tag1
        List<Main.TaskView> tasksWithTag1 = Main.API.list(null, null, null, "Tag1", null, null, null);
        assertEquals(2, tasksWithTag1.size());
        assertTrue(tasksWithTag1.stream().anyMatch(task -> task.title.equals("Task 1")));
        assertTrue(tasksWithTag1.stream().anyMatch(task -> task.title.equals("Task 3")));

        // List tasks with Tag2
        List<Main.TaskView> tasksWithTag2 = Main.API.list(null, null, null, "Tag2", null, null, null);
        assertEquals(2, tasksWithTag2.size());
        assertTrue(tasksWithTag2.stream().anyMatch(task -> task.title.equals("Task 2")));
        assertTrue(tasksWithTag2.stream().anyMatch(task -> task.title.equals("Task 3")));
    }

    @Test
    void testFilterByPriorityRange() {
        // Create tasks
        Main.API.create("High Priority", 5, null, "Tag1");
        Main.API.create("Medium Priority", 3, null, "Tag2");
        Main.API.create("Low Priority", 1, null, "Tag3");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> tasksInPriorityRange = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(1, tasksInPriorityRange.size());
        assertEquals("Medium Priority", tasksInPriorityRange.get(0).title);
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        Main.API.create("Due Soon", 1, "2024-01-15", "Tag1");
        Main.API.create("Due Later", 2, "2024-02-15", "Tag2");
        Main.API.create("Due Yesterday", 3, "2023-12-31", "Tag3");

        // List tasks due between 2024-01-01 and 2024-01-31
        List<Main.TaskView> tasksInDueBounds = Main.API.list(null, null, null, null, "2024-01-31", "2024-01-01", null);
        assertEquals(1, tasksInDueBounds.size());
        assertEquals("Due Soon", tasksInDueBounds.get(0).title);
    }

    @Test
    void testDefaultSorting() {
        // Create tasks
        Main.API.create("Task 1", 1, null, "Tag1");
        Main.API.create("Task 2", 2, "2024-01-15", "Tag2");
        Main.API.create("Task 3", 2, "2024-01-15", "Tag3");

        // List tasks and verify default sorting (due date ascending, nulls last, priority descending, id ascending)
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        assertEquals("Task 1", tasks.get(0).title); // Null due date
        assertEquals("Task 2", tasks.get(1).title); // Same due date, higher priority
        assertEquals("Task 3", tasks.get(2).title); // Same due date, same priority, lower id
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List all tasks and summarize
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        // Assertions
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidationFailures() {
        // Validate title cannot be null or blank
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("", 1, null));
        assertThrows(IllegalArgumentException.class, () -> Main.API.create(" ", 1, null));

        // Validate priority must be between 1 and 5
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Valid Title", 0, null));
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Valid Title", 6, null));

        // Validate due date format
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Valid Title", 1, "invalid-date"));

        // Validate tag normalization
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size()); // No tasks created due to validation failures
    }
}