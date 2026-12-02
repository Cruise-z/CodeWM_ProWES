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
        int taskId = api.create("Initial Title", 2, "2023-12-25", "Christmas");

        // Edit the task
        api.edit(taskId, "Updated Title", 1, "2023-12-31", "Year End", "Important");

        // List and verify edited task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(taskId, updatedTask.id);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(1, updatedTask.priority);
        assertEquals("2023-12-31", updatedTask.dueIso);
        assertEquals("christmas,important,year end", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // Delete one task
        api.delete(taskId1);

        // List and verify remaining task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(2, tasks.get(0).id); // Second task should remain with id 2
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Mark one task as completed
        api.setCompleted(taskId1, true);

        // List and verify completed status
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId1 && task.completed));
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId2 && !task.completed));
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(1, incompleteTasks.get(0).id); // First task should remain with id 1
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List tasks with tag "work"
        List<Main.TaskView> tasksWithTagWork = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, tasksWithTagWork.size());
        assertEquals("Task A", tasksWithTagWork.get(0).title);

        // List tasks with tag "home"
        List<Main.TaskView> tasksWithTagHome = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, tasksWithTagHome.size());
        assertEquals("Task B", tasksWithTagHome.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Task A", 1, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 3, null, "Home");
        api.create("Task C", 5, null, "Shopping");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> tasksInPriorityRange = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, tasksInPriorityRange.size());
        assertEquals("Task B", tasksInPriorityRange.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Task A", 1, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 3, "2024-02-15", "Home");
        api.create("Task C", 5, "2024-01-15", "Shopping");

        // List tasks with due date between 2024-01-11 and 2024-02-14
        List<Main.TaskView> tasksInDueBounds = api.list(null, null, null, null, "2024-02-14", "2024-01-11", null);
        assertEquals(2, tasksInDueBounds.size());
        assertTrue(tasksInDueBounds.stream().anyMatch(task -> task.title.equals("Task A")));
        assertTrue(tasksInDueBounds.stream().anyMatch(task -> task.title.equals("Task C")));
    }

    @Test
    public void testDefaultSortOrder() {
        // Create tasks
        api.create("Task A", 3, null, "Work", "Urgent");
        api.create("Task B", 1, "2024-01-15", "Home");
        api.create("Task C", 2, "2024-01-15", "Shopping");

        // List all tasks and verify default sort order
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task B", tasks.get(0).title); // Lower priority (1), due sooner
        assertEquals("Task C", tasks.get(1).title); // Same priority, due sooner
        assertEquals("Task A", tasks.get(2).title); // Highest priority (3), no due date
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Assert summary
        String expectedSummary = "1|Task A|3|2024-01-10||work,urgent\n" +
                                 "2|Task B|5|||home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Validate priority range
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, null));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, null));

        // Validate title non-null/non-blank
        assertThrows(IllegalArgumentException.class, () -> api.create("", 1, null));
        assertThrows(IllegalArgumentException.class, () -> api.create(" ", 1, null));

        // Validate due date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 1, "invalid-date"));

        // Validate tag normalization (no exceptions expected)
        api.create("Task A", 1, null, "Tag1 ", " TAG2 ");
    }
}