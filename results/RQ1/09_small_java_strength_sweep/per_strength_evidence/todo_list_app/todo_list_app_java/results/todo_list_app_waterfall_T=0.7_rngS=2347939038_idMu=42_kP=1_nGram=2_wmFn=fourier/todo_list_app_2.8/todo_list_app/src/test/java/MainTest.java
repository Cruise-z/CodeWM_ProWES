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
        api.edit(id, "Updated Title", 1, "2024-01-01", "Tag2");

        // List the task to check updates
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals("Updated Title", task.title);
        assertEquals(1, task.priority);
        assertEquals("2024-01-01", task.dueIso);
        assertEquals("tag2", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int id = api.create("To Delete", 4, null, "Cleanup");

        // Delete the task
        api.delete(id);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int id = api.create("Incomplete Task", 3, null, "Pending");

        // Set the task as completed
        api.setCompleted(id, true);

        // List the task to check completion status
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Completed Task", 2, null, "Done");
        api.create("Incomplete Task", 2, null, "Pending");

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, completedTasks.size());
        assertEquals("Completed Task", completedTasks.get(0).title);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, incompleteTasks.size());
        assertEquals("Incomplete Task", incompleteTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task 1", 1, null, "TagA", "TagB");
        api.create("Task 2", 1, null, "TagC");
        api.create("Task 3", 1, null, "TagA", "TagC");

        // List tasks with TagA
        List<Main.TaskView> tasksWithTagA = api.list(null, null, null, "TagA", null, null, null);

        // Assertions
        assertEquals(2, tasksWithTagA.size());
        assertTrue(tasksWithTagA.stream().anyMatch(task -> task.title.equals("Task 1")));
        assertTrue(tasksWithTagA.stream().anyMatch(task -> task.title.equals("Task 3")));
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Low Priority", 1, null, "Low");
        api.create("Medium Priority", 3, null, "Medium");
        api.create("High Priority", 5, null, "High");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> tasksInPriorityRange = api.list(null, 2, 4, null, null, null, null);

        // Assertions
        assertEquals(1, tasksInPriorityRange.size());
        assertEquals("Medium Priority", tasksInPriorityRange.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Task A", 2, "2024-01-15", "January");
        api.create("Task B", 2, "2024-02-15", "February");
        api.create("Task C", 2, "2024-03-15", "March");

        // List tasks due between January and February
        List<Main.TaskView> tasksInDueBounds = api.list(null, null, null, null, "2024-02-15", "2024-01-15", null);

        // Assertions
        assertEquals(2, tasksInDueBounds.size());
        assertTrue(tasksInDueBounds.stream().anyMatch(task -> task.title.equals("Task A")));
        assertTrue(tasksInDueBounds.stream().anyMatch(task -> task.title.equals("Task B")));
    }

    @Test
    public void testSortingDefault() {
        // Create tasks
        api.create("Task A", 2, null, "Tag1");
        api.create("Task B", 1, "2024-01-15", "Tag2");
        api.create("Task C", 5, "2023-12-31", "Tag3");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions for default sorting: dueDate (nulls last), priority (desc), id (asc)
        assertEquals(3, tasks.size());
        assertEquals("Task C", tasks.get(0).title); // dueDate = 2023-12-31, priority = 5
        assertEquals("Task B", tasks.get(1).title); // dueDate = 2024-01-15, priority = 1
        assertEquals("Task A", tasks.get(2).title); // dueDate = null, priority = 2
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 2, "2024-01-15", "Tag1");
        api.create("Task B", 1, null, "Tag2");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Assertions
        assertEquals("1|Task A|2|2024-01-15||tag1\n2|Task B|1|||tag2", summary);
    }

    @Test
    public void testValidationFailures() {
        // Attempt to create a task with an invalid title
        Exception exceptionTitle = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 2, "2024-01-15", "Tag1");
        });
        assertEquals("Title cannot be null or blank.", exceptionTitle.getMessage());

        // Attempt to create a task with an invalid priority
        Exception exceptionPriority = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-15", "Tag1");
        });
        assertEquals("Priority must be between 1 and 5.", exceptionPriority.getMessage());

        // Attempt to create a task with an invalid due date
        Exception exceptionDate = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 2, "invalid-date", "Tag1");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exceptionDate.getMessage().substring(0, 50));
    }
}