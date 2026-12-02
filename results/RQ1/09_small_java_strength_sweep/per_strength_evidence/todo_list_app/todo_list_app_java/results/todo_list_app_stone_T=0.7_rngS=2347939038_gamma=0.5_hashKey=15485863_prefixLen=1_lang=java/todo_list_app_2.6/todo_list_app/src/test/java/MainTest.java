import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCrudAndValidation() {
        // Create valid task
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);

        // Attempt to create task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 2", 0, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 2", 6, "2024-01-11", "Home"));

        // Attempt to create task with invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-11", "Home"));

        // Attempt to create task with invalid date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 2", 3, "invalid-date", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 2", 3, "", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 2", 3, "   ", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 2", 3, null, "Home"));

        // Create another valid task
        int taskId2 = api.create("Task 2", 5, null, "Home");
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task 1", 4, "2024-01-11", "Personal", "Important");
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Updated Task 1", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-01-11", tasks.get(0).dueIso);
        assertEquals("home,personal,urgent", tasks.get(0).tagsCsv);

        // Delete task
        api.delete(taskId1);
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 2", tasks.get(0).title);
    }

    @Test
    public void testCompletionAndFiltersSorting() {
        // Create tasks
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task 2", 5, "2024-01-09", "Home");

        // Toggle completion
        api.setCompleted(taskId1, true);

        // Filter tasks by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task 1", completedTasks.get(0).title);
        assertEquals(true, completedTasks.get(0).completed);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Task 2", incompleteTasks.get(0).title);
        assertEquals(false, incompleteTasks.get(0).completed);

        // Filter tasks by tag
        List<Main.TaskView> homeTaggedTasks = api.list(false, null, null, "home", null, null, null);
        assertEquals(1, homeTaggedTasks.size());
        assertEquals("Task 2", homeTaggedTasks.get(0).title);
        assertEquals("home", homeTaggedTasks.get(0).tagsCsv);

        // Filter tasks by priority range
        List<Main.TaskView> highPriorityTasks = api.list(false, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals("Task 2", highPriorityTasks.get(0).title);
        assertEquals(5, highPriorityTasks.get(0).priority);

        // Filter tasks by due bounds
        List<Main.TaskView> dueTasks = api.list(false, null, null, null, "2024-01-10", "2024-01-01", null);
        assertEquals(1, dueTasks.size());
        assertEquals("Task 1", dueTasks.get(0).title);
        assertEquals("2024-01-10", dueTasks.get(0).dueIso);

        // Default sort order (due asc, nulls last; then priority desc; then id asc)
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, sortedTasks.size());
        assertEquals("Task 2", sortedTasks.get(0).title); // 2024-01-09
        assertEquals("Task 1", sortedTasks.get(1).title); // 2024-01-10
    }

    @Test
    public void testSummarizer() {
        // Create tasks
        api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task 2", 5, "2024-01-09", "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("2|Task 2|5|2024-01-09|false|home\n1|Task 1|3|2024-01-10|false|urgent,work", summary);
    }
}