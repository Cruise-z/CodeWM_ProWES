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
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId1 && task.title.equals("Task A")));
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId2 && task.title.equals("Task B")));
    }

    @Test
    public void testEditTask() {
        // Create a task
        int taskId = api.create("Initial Title", 2, "2023-12-31", "Tag1");

        // Edit the task
        api.edit(taskId, "Updated Title", 1, "2024-01-01", "Tag2");

        // List and assert the edited task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(taskId, updatedTask.id);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(1, updatedTask.priority);
        assertEquals("2024-01-01", updatedTask.dueIso);
        assertEquals("tag2", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10");
        int taskId2 = api.create("Task B", 5, null);

        // Delete one task
        api.delete(taskId1);

        // List and assert remaining tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.stream().noneMatch(task -> task.id == taskId1));
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId2));
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int taskId = api.create("Incomplete Task", 3, "2024-01-15");

        // Mark task as completed
        api.setCompleted(taskId, true);

        // List and assert the completed task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView completedTask = tasks.get(0);
        assertEquals(taskId, completedTask.id);
        assertTrue(completedTask.completed);
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Completed Task", 1, "2023-11-11");
        api.create("Pending Task", 2, "2023-11-12");

        // Set one task as completed
        api.setCompleted(1, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, completedTasks.get(0).id);

        // List pending tasks
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(2, pendingTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task A", 1, "2023-11-11", "Tag1", "Tag2");
        api.create("Task B", 2, "2023-11-12", "Tag2");

        // List tasks with Tag2
        List<Main.TaskView> tasksWithTag2 = api.list(null, null, null, "Tag2", null, null, null);
        assertEquals(2, tasksWithTag2.size());

        // List tasks with Tag1
        List<Main.TaskView> tasksWithTag1 = api.list(null, null, null, "Tag1", null, null, null);
        assertEquals(1, tasksWithTag1.size());
        assertEquals(1, tasksWithTag1.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("High Priority Task", 5, "2023-11-11");
        api.create("Medium Priority Task", 3, "2023-11-12");
        api.create("Low Priority Task", 1, "2023-11-13");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> tasksInPriorityRange = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, tasksInPriorityRange.size());
        assertEquals(2, tasksInPriorityRange.get(0).id);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Task A", 1, "2023-11-11");
        api.create("Task B", 2, "2023-11-15");
        api.create("Task C", 3, "2023-11-19");

        // List tasks due between 2023-11-12 and 2023-11-18
        List<Main.TaskView> tasksInDueBounds = api.list(null, null, null, null, "2023-11-18", "2023-11-12", null);
        assertEquals(1, tasksInDueBounds.size());
        assertEquals(2, tasksInDueBounds.get(0).id);
    }

    @Test
    public void testSortingDefaultOrder() {
        // Create tasks
        api.create("Task A", 3, null);
        api.create("Task B", 2, "2023-11-11");
        api.create("Task C", 1, "2023-11-11");
        api.create("Task D", 2, "2023-11-11");

        // List and assert the default sorted tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals(2, tasks.get(0).id); // Task B, due 2023-11-11, priority 2
        assertEquals(3, tasks.get(1).id); // Task C, due 2023-11-11, priority 1
        assertEquals(4, tasks.get(2).id); // Task D, due 2023-11-11, priority 2
        assertEquals(1, tasks.get(3).id); // Task A, due null, priority 3
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 3, "2023-11-11", "Tag1");
        api.create("Task B", 1, null, "Tag2");

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Assert summary
        String expectedSummary = "1|Task A|3|2023-11-11||tag1\n2|Task B|1|||tag2";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        // Validate title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 1, null));
        assertThrows(IllegalArgumentException.class, () -> api.create(" ", 1, null));

        // Validate priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, null));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, null));

        // Validate due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 1, "invalid-date"));

        // Validate tags
        api.create("Valid Title", 1, null, "", " ", "Tag1"); // Valid tags include "Tag1"

        // Validate edit with invalid inputs
        api.create("Initial Title", 2, null);
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, null, 0, null));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, null, 6, null));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, null, null, "invalid-date"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(999, null, null, null)); // Non-existent task
    }
}