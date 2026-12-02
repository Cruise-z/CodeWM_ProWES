import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");

        // Verify task creation
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, "2024-01-11", "Invalid");
        });

        // Attempt to create task with invalid due date
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 3, "invalid-date", "Invalid");
        });

        // Edit task
        api.edit(taskId1, "Task A Updated", 4, "2024-01-11", "Workshop", "Important");

        // Verify task edit
        Main.TaskView updatedTask1 = api.list(null, null, null, "Workshop", null, null, null).get(0);
        assertEquals("Task A Updated", updatedTask1.title);
        assertEquals(4, updatedTask1.priority);
        assertEquals("2024-01-11", updatedTask1.dueIso);
        assertTrue(updatedTask1.tagsCsv.contains("workshop"));
        assertTrue(updatedTask1.tagsCsv.contains("important"));

        // Delete task
        api.delete(taskId2);

        // Verify task deletion
        assertTrue(api.list(null, null, null, null, null, null, null).stream().noneMatch(t -> t.id == taskId2));

        // Attempt to delete non-existing task
        assertThrows(RuntimeException.class, () -> {
            api.delete(taskId2);
        });
    }

    @Test
    void testCompletionAndFiltersSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 2, "2024-01-09", "Workshop", "Important");

        // Toggle completion
        api.setCompleted(1, true);
        Main.TaskView taskA = api.list(null, null, null, "Work", null, null, null).get(0);
        assertTrue(taskA.completed);

        // List by completed flag
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // List by tag
        List<Main.TaskView> workshopTasks = api.list(null, null, null, "Workshop", null, null, null);
        assertEquals(1, workshopTasks.size());
        assertEquals("Task C", workshopTasks.get(0).title);

        // List by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 2, 3, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals("Task C", priorityTasks.get(0).title);

        // List by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-10", "2024-01-10", null);
        assertEquals(1, dueTasks.size());
        assertEquals("Task A", dueTasks.get(0).title);

        // Verify default sorting
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task C", allTasks.get(0).title); // 2024-01-09
        assertEquals("Task A", allTasks.get(1).title); // 2024-01-10
        assertEquals("Task B", allTasks.get(2).title); // null due date, priority 5
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 2, "2024-01-09", "Workshop", "Important");

        // Toggle completion
        api.setCompleted(1, true);

        // List all tasks
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(allTasks);
        assertEquals("3|Task C|2|2024-01-09|false|important,workshop\n" +
                     "1|Task A|3|2024-01-10|true|urgent,work\n" +
                     "2|Task B|5||false|home", summary);
    }
}