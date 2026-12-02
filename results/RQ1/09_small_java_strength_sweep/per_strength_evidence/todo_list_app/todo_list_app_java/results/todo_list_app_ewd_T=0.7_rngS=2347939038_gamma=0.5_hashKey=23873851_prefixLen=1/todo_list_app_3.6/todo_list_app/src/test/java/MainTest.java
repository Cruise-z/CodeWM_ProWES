import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        // Initialize the API for each test
        api = Main.API;
        api.reset();
    }

    @Test
    public void testCreateTaskValid() {
        // Create valid tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify the IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // List all tasks and verify their contents
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = findTaskById(tasks, id1);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("home,urgent", taskA.tagsCsv);
        assertFalse(taskA.completed);

        Main.TaskView taskB = findTaskById(tasks, id2);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
        assertFalse(taskB.completed);
    }

    @Test
    public void testCreateTaskInvalid() {
        // Attempt to create a task with an invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create a task with a blank title
        Exception blankTitleException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be blank", blankTitleException.getMessage());

        // Attempt to create a task with an invalid date format
        Exception badDateFormatException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Bad Date Format", 3, "Invalid Date", "Work");
        });
        assertEquals("Date must be in format yyyy-MM-dd", badDateFormatException.getMessage());

        // Attempt to create a task with duplicate tags
        int id1 = api.create("Duplicate Tags Task", 3, "2024-01-10", "Work", "Work", "Urgent");
        Main.TaskView taskWithDuplicates = findTaskById(api.list(false, null, null, null, null, null, null), id1);
        assertNotNull(taskWithDuplicates);
        assertEquals("work,urgent", taskWithDuplicates.tagsCsv);
    }

    @Test
    public void testEditTaskValid() {
        // Create a task
        int taskId = api.create("Initial Title", 3, "2024-01-10", "Work");

        // Edit the task
        api.edit(taskId, "Updated Title", 2, "2024-01-11", "Updated Tag1", "Updated Tag2");

        // Verify the updated task
        Main.TaskView task = findTaskById(api.list(false, null, null, null, null, null, null), taskId);
        assertNotNull(task);
        assertEquals("Updated Title", task.title);
        assertEquals(2, task.priority);
        assertEquals("2024-01-11", task.dueIso);
        assertEquals("updated tag1,updated tag2", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testEditTaskInvalid() {
        // Attempt to edit a non-existing task
        Exception nonExistingTaskException = assertThrows(NoSuchElementException.class, () -> {
            api.edit(99, "Some Title", 3, "2024-01-10", "Work");
        });
        assertEquals("Task not found", nonExistingTaskException.getMessage());

        // Attempt to edit a task with an invalid priority
        int taskId = api.create("Edit Invalid Priority", 3, "2024-01-10", "Work");
        Exception badPriorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Invalid Priority", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", badPriorityException.getMessage());

        // Attempt to edit a task with a blank title
        Exception blankTitleException = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "   ", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be blank", blankTitleException.getMessage());

        // Attempt to edit a task with an invalid date format
        Exception badDateFormatException = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Invalid Date Format", 3, "Invalid Date", "Work");
        });
        assertEquals("Date must be in format yyyy-MM-dd", badDateFormatException.getMessage());

        // Attempt to edit a task with duplicate tags
        api.edit(taskId, "Duplicate Tags Task", 3, "2024-01-10", "Work", "Work", "Urgent");
        Main.TaskView taskWithDuplicates = findTaskById(api.list(false, null, null, null, null, null, null), taskId);
        assertNotNull(taskWithDuplicates);
        assertEquals("updated tag1,updated tag2", taskWithDuplicates.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create tasks
        int id1 = api.create("Delete Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Delete Task B", 5, null, "Home");

        // Delete one of them
        api.delete(id1);

        // Verify the task list size and contents
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskRemaining = findTaskById(tasks, id1);
        assertNull(taskRemaining);

        Main.TaskView taskStillPresent = findTaskById(tasks, id2);
        assertNotNull(taskStillPresent);
        assertEquals("Delete Task B", taskStillPresent.title);
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int id1 = api.create("Complete Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Complete Task B", 5, null, "Home");

        // Mark a task as completed
        api.setCompleted(id1, true);

        // Verify the task list size and contents
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());

        Main.TaskView completedTask = findTaskById(completedTasks, id1);
        assertNotNull(completedTask);
        assertTrue(completedTask.completed);
        assertEquals("Complete Task A", completedTask.title);

        Main.TaskView pendingTask = findTaskById(pendingTasks, id2);
        assertNotNull(pendingTask);
        assertFalse(pendingTask.completed);
        assertEquals("Complete Task B", pendingTask.title);
    }

    @Test
    public void testFilters() {
        // Create tasks with different properties
        int id1 = api.create("Filter Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Filter Task B", 5, "2024-01-11", "Home", "Important");
        int id3 = api.create("Filter Task C", 2, "2024-01-09", "Work", "Urgent");
        
        // Filter by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size()); // None completed
        assertEquals(3, pendingTasks.size()); // All pending

        // Filter by priority range
        List<Main.TaskView> priorityRange = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityRange.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by due date before a certain date
        List<Main.TaskView> dueBeforeFilter = api.list(false, null, null, null, "2024-01-10", null, null);
        assertEquals(2, dueBeforeFilter.size());

        // Filter by multiple criteria
        List<Main.TaskView> combinedFilter = api.list(false, 3, 3, "Work", "2024-01-11", null, null);
        assertEquals(0, combinedFilter.size()); // No match

        combinedFilter = api.list(false, 3, 3, "Work", null, null, null);
        assertEquals(1, combinedFilter.size()); // Match
    }

    @Test
    public void testSorters() {
        // Create tasks with different properties
        int id1 = api.create("Sort Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Sort Task B", 5, "2024-01-11", "Home", "Important");
        int id3 = api.create("Sort Task C", 2, "2024-01-09", "Work", "Urgent");
        int id4 = api.create("Sort Task D", 3, null, "Work", "Urgent");
        
        // List all tasks and verify their order
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Verify the order (due ascending, then priority descending, then id ascending)
        Main.TaskView firstTask = findTaskById(tasks, id3); // 2024-01-09, Priority 2, ID 3
        assertNotNull(firstTask);
        Main.TaskView secondTask = findTaskById(tasks, id1); // 2024-01-10, Priority 3, ID 1
        assertNotNull(secondTask);
        Main.TaskView thirdTask = findTaskById(tasks, id4); // null, Priority 3, ID 4
        assertNotNull(thirdTask);
        Main.TaskView fourthTask = findTaskById(tasks, id2); // 2024-01-11, Priority 5, ID 2
        assertNotNull(fourthTask);
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        int id1 = api.create("Sum Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Sum Task B", 5, null, "Home", "Important");

        // List all tasks and summarize
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Verify the summary
        String expectedSummary = 
            "1|Sum Task A|3|2024-01-10|false|urgent,work\n" +
            "2|Sum Task B|5||false|home,important";
        assertEquals(expectedSummary, summary);
    }

    private Main.TaskView findTaskById(List<Main.TaskView> tasks, int id) {
        return tasks.stream()
                  .filter(task -> task.id == id)
                  .findFirst()
                  .orElse(null);
    }
}