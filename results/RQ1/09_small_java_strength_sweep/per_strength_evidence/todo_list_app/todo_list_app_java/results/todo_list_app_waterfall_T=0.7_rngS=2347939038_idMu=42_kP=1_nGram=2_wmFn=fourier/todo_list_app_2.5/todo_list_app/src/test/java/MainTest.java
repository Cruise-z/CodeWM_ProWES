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

        // Assert tasks created correctly
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId1 && task.title.equals("Task A")));
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId2 && task.title.equals("Task B")));
    }

    @Test
    public void testEditTask() {
        // Create a task
        int taskId = api.create("Initial Title", 2, "2023-12-31", "Initial Tag");

        // Edit the task
        api.edit(taskId, "Updated Title", 1, "2024-01-01", "Updated Tag");

        // List and verify updated task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView updatedTask = tasks.get(0);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(1, updatedTask.priority);
        assertEquals("2024-01-01", updatedTask.dueIso);
        assertEquals("updated tag", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int taskId = api.create("Task To Delete", 4, null, "ToDelete");

        // Delete the task
        api.delete(taskId);

        // List and verify task is deleted
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int taskId = api.create("Task To Complete", 3, null, "CompleteTag");

        // Mark task as completed
        api.setCompleted(taskId, true);

        // List and verify task is completed
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Task 1", 2, null, "Tag1");
        api.create("Task 2", 1, null, "Tag2");
        api.setCompleted(api.create("Task 3", 3, null, "Tag3"), true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task 1", 2, null, "Tag1");
        api.create("Task 2", 1, null, "Tag2");
        api.create("Task 3", 3, null, "Tag1", "Tag3");

        // List tasks with Tag1
        List<Main.TaskView> tasksWithTag1 = api.list(null, null, null, "Tag1", null, null, null);
        assertEquals(2, tasksWithTag1.size());

        // List tasks with Tag2
        List<Main.TaskView> tasksWithTag2 = api.list(null, null, null, "Tag2", null, null, null);
        assertEquals(1, tasksWithTag2.size());

        // List tasks with Tag3
        List<Main.TaskView> tasksWithTag3 = api.list(null, null, null, "Tag3", null, null, null);
        assertEquals(1, tasksWithTag3.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Task 1", 2, null, "Tag1");
        api.create("Task 2", 1, null, "Tag2");
        api.create("Task 3", 3, null, "Tag3");

        // List tasks with priority between 1 and 2
        List<Main.TaskView> tasksWithPriority1To2 = api.list(null, 1, 2, null, null, null, null);
        assertEquals(2, tasksWithPriority1To2.size());

        // List tasks with priority 3
        List<Main.TaskView> tasksWithPriority3 = api.list(null, 3, 3, null, null, null, null);
        assertEquals(1, tasksWithPriority3.size());

        // List tasks with priority greater than 2
        List<Main.TaskView> tasksWithPriorityGreaterThan2 = api.list(null, 3, null, null, null, null, null);
        assertEquals(1, tasksWithPriorityGreaterThan2.size());
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Task 1", 2, "2023-12-30", "Tag1");
        api.create("Task 2", 1, "2023-12-31", "Tag2");
        api.create("Task 3", 3, "2024-01-01", "Tag3");

        // List tasks due between 2023-12-30 and 2023-12-31
        List<Main.TaskView> tasksInDecember = api.list(null, null, null, null, "2023-12-31", "2023-12-30", null);
        assertEquals(2, tasksInDecember.size());

        // List tasks due on 2024-01-01
        List<Main.TaskView> tasksOnNewYear = api.list(null, null, null, null, "2024-01-01", "2024-01-01", null);
        assertEquals(1, tasksOnNewYear.size());

        // List tasks due after 2023-12-31
        List<Main.TaskView> tasksAfterYearEnd = api.list(null, null, null, null, null, "2023-12-31", null);
        assertEquals(2, tasksAfterYearEnd.size());
    }

    @Test
    public void testSortingDefaultOrder() {
        // Create tasks
        api.create("Task 1", 2, null, "Tag1");
        api.create("Task 2", 1, "2024-01-02", "Tag2");
        api.create("Task 3", 3, "2024-01-01", "Tag3");
        api.create("Task 4", 1, null, "Tag4");

        // List and verify default sorting order
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("2024-01-01", tasks.get(0).dueIso);
        assertEquals(3, tasks.get(0).priority);
        assertEquals(2, tasks.get(1).priority);
        assertEquals(1, tasks.get(2).priority);
        assertEquals(1, tasks.get(3).priority);
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task 1", 2, null, "Tag1");
        api.create("Task 2", 1, "2023-12-31", "Tag2", "Tag3");

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Assert summary format and content
        String expectedSummary = "1|Task 1|2||false|tag1\n2|Task 2|1|2023-12-31|false|tag2,tag3";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        // Validate title cannot be null or blank
        assertThrows(IllegalArgumentException.class, () -> api.create("", 2, null));
        assertThrows(IllegalArgumentException.class, () -> api.create(" ", 2, null));

        // Validate priority must be between 1 and 5
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, null));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, null));

        // Validate date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 2, "invalid-date"));

        // Validate edit with invalid priority
        int taskId = api.create("Valid Title", 2, null);
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, null, 0, null));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, null, 6, null));
    }
}