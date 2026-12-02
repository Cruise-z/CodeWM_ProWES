import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");

        // Validate created tasks
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Work", "Important");
        Main.TaskView updatedTask1 = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask1.getTitle());
        assertEquals(4, updatedTask1.getPriority());
        assertEquals("2024-02-10", updatedTask1.getDueIso());
        assertEquals("important,work", updatedTask1.getTagsCsv());

        // Delete task
        api.delete(taskId2);
        assertEquals(1, api.list(null, null, null, null, null, null, null).size());

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, "2024-01-11", "Invalid");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create task with invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 3, "invalid-date", "Invalid");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }

    @Test
    void testCompletionAndFiltering() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");

        // Complete a task
        api.setCompleted(2, true);
        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(1);
        assertTrue(completedTask.isCompleted());

        // Filter by completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).isCompleted());

        // Filter by tag
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals("work", taggedTasks.get(0).getTagsCsv());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals("Updated Task A", priorityTasks.get(0).getTitle());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-12-31", "2024-01-01", null);
        assertEquals(1, dueTasks.size());
        assertEquals("Updated Task A", dueTasks.get(0).getTitle());
    }

    @Test
    void testSorting() {
        // Create tasks with different criteria for sorting
        api.create("Task C", 1, "2024-03-15", "Personal");
        api.create("Task D", 3, "2024-03-10", "Work");
        api.create("Task E", 5, null, "Shopping");

        // List all tasks and verify default sorting (due asc, priority desc, id asc)
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task D", sortedTasks.get(0).getTitle()); // 2024-03-10, priority 3
        assertEquals("Task C", sortedTasks.get(1).getTitle()); // 2024-03-15, priority 1
        assertEquals("Task E", sortedTasks.get(2).getTitle()); // null due date, priority 5
    }

    @Test
    void testSummarize() {
        // Create tasks for summarization
        api.create("Task F", 2, "2024-05-01", "Fitness");
        api.create("Task G", 4, null, "Reading");

        // List all tasks and summarize them
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Updated Task A|4|2024-02-10|false|important,work\n" +
                     "3|Task F|2|2024-05-01|false|fitness\n" +
                     "4|Task G|4|null|false|reading\n" +
                     "2|Task B|5|null|true|home", summary);
    }
}