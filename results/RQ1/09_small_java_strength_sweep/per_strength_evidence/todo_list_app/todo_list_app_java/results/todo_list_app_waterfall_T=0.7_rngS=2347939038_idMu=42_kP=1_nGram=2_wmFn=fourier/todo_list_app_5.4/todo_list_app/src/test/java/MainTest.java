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
        int taskId1 = api.create("Buy groceries", 3, "2023-12-31", "Shopping", "Home");
        int taskId2 = api.create("Write report", 5, null, "Work");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId1 && task.title.equals("Buy groceries")));
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId2 && task.title.equals("Write report")));
    }

    @Test
    public void testEditTask() {
        // Create a task
        int taskId = api.create("Initial Title", 2, "2023-11-11", "Tag1");

        // Edit the task
        api.edit(taskId, "Updated Title", 1, "2023-11-15", "Tag2");

        // List the task to check if it's updated
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        assertTrue(tasks.stream().anyMatch(task ->
                task.id == taskId &&
                task.title.equals("Updated Title") &&
                task.priority == 1 &&
                task.dueIso.equals("2023-11-15") &&
                task.tagsCsv.equals("tag2")
        ));
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int taskId = api.create("Task to delete", 4, "2023-10-10");

        // Delete the task
        api.delete(taskId);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int taskId = api.create("Complete me", 2, "2023-12-15");

        // Set the task as completed
        api.setCompleted(taskId, true);

        // List the task to check if it's completed
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId && task.completed));
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Incomplete Task", 2, "2023-11-11");
        api.create("Completed Task", 1, null);
        api.setCompleted(api.create("Another Completed Task", 3, "2023-11-15"), true);

        // List only completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, completedTasks.size());
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Work Task 1", 2, "2023-11-11", "Work", "Tag1");
        api.create("Personal Task 1", 1, null, "Personal");
        api.create("Work Task 2", 3, "2023-11-15", "Work", "Tag2");

        // List tasks with tag "Work"
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);

        // Assertions
        assertEquals(2, workTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Low Priority Task", 1, "2023-11-11");
        api.create("Medium Priority Task", 3, null);
        api.create("High Priority Task", 5, "2023-11-15");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> mediumPriorityTasks = api.list(null, 2, 4, null, null, null, null);

        // Assertions
        assertEquals(1, mediumPriorityTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Early Due Date Task", 2, "2023-11-11");
        api.create("Late Due Date Task", 1, "2023-11-15");

        // List tasks due between 2023-11-12 and 2023-11-14
        List<Main.TaskView> filteredTasks = api.list(null, null, null, null, "2023-11-14", "2023-11-12", null);

        // Assertions
        assertEquals(0, filteredTasks.size());
    }

    @Test
    public void testDefaultSortOrder() {
        // Create tasks
        api.create("Task 1", 2, "2023-11-11");
        api.create("Task 2", 1, null);
        api.create("Task 3", 2, "2023-11-15");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions for default sort order: dueDate (asc, nulls last), priority (desc), id (asc)
        assertEquals(3, tasks.size());
        assertEquals("Task 2", tasks.get(0).title); // Null dueDate should come first
        assertEquals("Task 1", tasks.get(1).title); // Same priority, but earlier dueDate
        assertEquals("Task 3", tasks.get(2).title); // Same priority, but later dueDate
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Buy groceries", 3, "2023-12-31", "Shopping", "Home");
        api.create("Write report", 5, null, "Work");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize the tasks
        String summary = api.summarize(tasks);

        // Assertions
        assertEquals("1|Buy groceries|3|2023-12-31|false|home,shopping\n2|Write report|5||false|work", summary);
    }

    @Test
    public void testValidationFailures() {
        // Validate title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 2, "2023-11-11"));

        // Validate priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2023-11-11"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2023-11-11"));

        // Validate dueDate
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 2, "invalid-date"));

        // Validate tag normalization
        api.create("Normalize Tags", 2, null, " Tag 1 ", "Tag2 ");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("tag1,tag2", tasks.get(0).tagsCsv);
    }
}