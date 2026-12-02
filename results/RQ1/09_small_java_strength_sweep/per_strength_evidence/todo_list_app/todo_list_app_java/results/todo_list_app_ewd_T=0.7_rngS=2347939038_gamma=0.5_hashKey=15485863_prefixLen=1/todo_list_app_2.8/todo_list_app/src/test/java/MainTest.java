import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setup() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCrudAndValidation() {
        // Create valid task
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);

        int taskId2 = api.create("Task 2", 5, null, "Home");
        assertEquals(2, taskId2);

        // Attempt to create task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 3", 0, "2024-01-11"));

        // Attempt to create task with invalid due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 4", 2, "invalid-date"));

        // Attempt to create task with empty title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 2, "2024-01-11"));

        // Edit task
        api.edit(taskId1, "Updated Task 1", null, null, "Work", "Important");
        List<Main.TaskView> tasksAfterEdit = api.list(false, null, null, null, null, null, null);
        assertEquals("Updated Task 1", tasksAfterEdit.get(0).title);
        assertEquals("work,important", tasksAfterEdit.get(0).tagsCsv);

        // Delete task
        api.delete(taskId1);
        List<Main.TaskView> tasksAfterDelete = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task 2", 5, null, "Home");

        // Toggle completion
        api.setCompleted(taskId1, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId2, incompleteTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals(taskId2, taggedTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, Integer.MAX_VALUE, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(taskId2, highPriorityTasks.get(0).id);

        List<Main.TaskView> lowPriorityTasks = api.list(null, Integer.MIN_VALUE, 3, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals(taskId1, lowPriorityTasks.get(0).id);

        // Filter by due bounds
        List<Main.TaskView> boundedTasks = api.list(null, null, null, null, "2024-01-11", "2024-01-09", null);
        assertEquals(1, boundedTasks.size());
        assertEquals(taskId1, boundedTasks.get(0).id);

        // Default sort order
        List<Main.TaskView> defaultSortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, defaultSortedTasks.size());
        assertEquals(taskId1, defaultSortedTasks.get(1).id); // null due date last
        assertEquals(taskId2, defaultSortedTasks.get(0).id); // lower priority comes second
    }

    @Test
    public void testSummarizer() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task 2", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task 2|5||false|home\n1|Task 1|3|2024-01-10|false|work", api.summarize(tasks));

        api.setCompleted(taskId1, true);

        List<Main.TaskView> updatedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task 2|5||false|home", api.summarize(updatedTasks));
    }
}