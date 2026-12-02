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

        // Validate IDs are unique and correct
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create a task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-01-11"));

        // Attempt to create a task with invalid due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 3, "invalid-date"));

        // Attempt to create a task with invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create(" ", 3, "2024-01-11"));

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Work", "Important");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-01-11", updatedTask.dueIso);
        assertEquals("important,work", updatedTask.tagsCsv);

        // Delete task
        api.delete(taskId2);
        assertEquals(1, api.list(null, null, null, null, null, null, null).size());

        // Attempt to delete non-existent task
        assertThrows(IllegalArgumentException.class, () -> api.delete(taskId2));

        // Attempt to edit non-existent task
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId2, "Non-existent Task", 4, null));
    }

    @Test
    void testCompletionAndFilters() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 1, "2024-01-12", "Work", "Important");

        // Complete a task
        api.setCompleted(1, true);
        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.completed);

        // List all incomplete tasks with tag 'work'
        List<Main.TaskView> filteredTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Updated Task A", filteredTasks.get(0).title);

        // List all tasks with priority between 2 and 4
        List<Main.TaskView> priorityFilteredTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, priorityFilteredTasks.size());
        assertEquals("Updated Task A", priorityFilteredTasks.get(0).title);

        // List all tasks due before 2024-01-11
        List<Main.TaskView> dueBeforeFilteredTasks = api.list(null, null, null, null, "2024-01-11", null, null);
        assertEquals(1, dueBeforeFilteredTasks.size());
        assertEquals("Updated Task A", dueBeforeFilteredTasks.get(0).title);

        // List all tasks due after 2024-01-11
        List<Main.TaskView> dueAfterFilteredTasks = api.list(null, null, null, null, null, "2024-01-11", null);
        assertEquals(1, dueAfterFilteredTasks.size());
        assertEquals("Task C", dueAfterFilteredTasks.get(0).title);
    }

    @Test
    void testSorting() {
        // Create tasks with mixed properties
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 1, "2024-01-12", "Work");
        api.create("Task D", 2, "2024-01-10", "Personal");

        // List all tasks with default sorting (due asc, priority desc, id asc)
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task B", sortedTasks.get(0).title);
        assertEquals("Task D", sortedTasks.get(1).title);
        assertEquals("Task A", sortedTasks.get(2).title);
        assertEquals("Task C", sortedTasks.get(3).title);
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home", summary);
    }
}