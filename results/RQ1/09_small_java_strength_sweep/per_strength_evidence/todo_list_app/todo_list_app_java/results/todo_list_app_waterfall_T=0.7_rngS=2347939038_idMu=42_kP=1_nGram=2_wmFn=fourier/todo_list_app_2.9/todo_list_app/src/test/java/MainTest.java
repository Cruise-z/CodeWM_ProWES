import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.stream().filter(task -> task.id == id1).findFirst().orElseThrow();
        assertEquals("Task A", task1.title);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertEquals("urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.stream().filter(task -> task.id == id2).findFirst().orElseThrow();
        assertEquals("Task B", task2.title);
        assertEquals(5, task2.priority);
        assertNull(task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2023-12-31", "Tag1");

        // Edit the task
        api.edit(id, "Updated Title", 5, "2024-01-01", "Tag2");

        // List the task to check if it was updated
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(id, task.id);
        assertEquals("Updated Title", task.title);
        assertEquals(5, task.priority);
        assertEquals("2024-01-01", task.dueIso);
        assertEquals("tag2", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int id = api.create("TaskToDelete", 1, null, "Cleanup");

        // Delete the task
        api.delete(id);

        // List all tasks to check if the task was deleted
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int id = api.create("Incomplete Task", 4, "2023-11-11", "Pending");

        // Mark the task as completed
        api.setCompleted(id, true);

        // List the task to check if it is marked as completed
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);

        // Mark the task as incomplete again
        api.setCompleted(id, false);
        tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertFalse(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Completed Task", 1, null, "Done");
        api.create("Incomplete Task", 2, null, "Pending");

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, incompleteTasks.size());
        assertFalse(incompleteTasks.get(0).completed);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task 1", 1, null, "TagA");
        api.create("Task 2", 2, null, "TagB", "TagA");
        api.create("Task 3", 3, null, "TagC");

        // List tasks with TagA
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "TagA", null, null, null);

        // Assertions
        assertEquals(2, taggedTasks.size());
        taggedTasks.forEach(task -> assertTrue(task.tagsCsv.contains("taga")));
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("High Priority", 5, null, "Important");
        api.create("Medium Priority", 3, null, "Normal");
        api.create("Low Priority", 1, null, "LessImportant");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> filteredTasks = api.list(null, 2, 4, null, null, null, null);

        // Assertions
        assertEquals(1, filteredTasks.size());
        assertEquals(3, filteredTasks.get(0).priority);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Task 1", 1, "2023-12-31", "YearEnd");
        api.create("Task 2", 2, "2024-01-01", "NewYear");
        api.create("Task 3", 3, "2024-01-15", "MidJanuary");

        // List tasks with due date between 2024-01-01 and 2024-01-15
        List<Main.TaskView> filteredTasks = api.list(null, null, null, null, "2024-01-15", "2024-01-01", null);

        // Assertions
        assertEquals(2, filteredTasks.size());
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == 2));
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == 3));
    }

    @Test
    public void testDefaultSorting() {
        // Create tasks
        api.create("Task A", 2, null, "Tag1");
        api.create("Task B", 3, "2023-12-31", "Tag2");
        api.create("Task C", 1, "2023-12-30", "Tag3");
        api.create("Task D", 2, "2023-12-30", "Tag4");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(4, tasks.size());
        assertEquals("2023-12-30", tasks.get(0).dueIso);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2023-12-30", tasks.get(1).dueIso);
        assertEquals(2, tasks.get(1).priority);
        assertEquals(2, tasks.get(2).priority);
        assertNull(tasks.get(2).dueIso);
        assertEquals(1, tasks.get(3).priority);
        assertNull(tasks.get(3).dueIso);
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task 1", 1, "2023-12-31", "TagA");
        api.create("Task 2", 2, null, "TagB", "TagC");
        api.create("Task 3", 3, "2024-01-01", "TagD");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Assertions
        assertEquals("1|Task 1|1|2023-12-31||taga\n" +
                     "2|Task 2|2|||tagb,tagc\n" +
                     "3|Task 3|3|2024-01-01||tagd", summary);
    }

    @Test
    public void testValidationFailure() {
        // Validate invalid title
        Exception exceptionTitle = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 1, null, "Tag");
        });
        assertEquals("Title cannot be null or blank.", exceptionTitle.getMessage());

        // Validate invalid priority
        Exception exceptionPriority = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, null, "Tag");
        });
        assertEquals("Priority must be between 1 and 5.", exceptionPriority.getMessage());

        // Validate invalid date
        Exception exceptionDate = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 1, "invalid-date", "Tag");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exceptionDate.getMessage());
    }
}