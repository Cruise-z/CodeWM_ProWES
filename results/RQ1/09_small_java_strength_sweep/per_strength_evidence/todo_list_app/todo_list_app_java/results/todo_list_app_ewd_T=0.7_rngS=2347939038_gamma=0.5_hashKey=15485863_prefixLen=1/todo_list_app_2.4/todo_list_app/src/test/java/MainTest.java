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
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);

        int taskId2 = api.create("Task B", 5, null, "home");
        assertEquals(2, taskId2);

        // Attempt to create invalid task with wrong priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-11", "Home"));

        // Attempt to create invalid task with wrong due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "   ", "Home"));

        // Attempt to create invalid task with wrong title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-11", "Home"));

        // Edit valid task
        api.edit(taskId1, "Updated Task A", 4, "2024-01-11", "Work", "Personal");
        List<Main.API.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Updated Task A", taskViews.get(0).title);
        assertEquals(4, taskViews.get(0).priority);
        assertEquals("2024-01-11", taskViews.get(0).dueIso);
        assertEquals("personal,work", taskViews.get(0).tagsCsv);

        // Delete task
        api.delete(taskId1);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testCompletionToggleAndFiltering() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");
        int taskId3 = api.create("Task C", 2, "2024-01-01", "work");

        // Toggle completion state
        api.setCompleted(taskId2, true);

        // Filter by completed
        List<Main.API.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task B", completedTasks.get(0).title);
        assertEquals(true, completedTasks.get(0).completed);

        List<Main.API.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());
        assertEquals("Task A", incompleteTasks.get(0).title);
        assertEquals("Task C", incompleteTasks.get(1).title);
        assertEquals(false, incompleteTasks.get(0).completed);
        assertEquals(false, incompleteTasks.get(1).completed);

        // Filter by tag
        List<Main.API.TaskView> taggedTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, taggedTasks.size());
        assertEquals("Task A", taggedTasks.get(0).title);
        assertEquals("Task C", taggedTasks.get(1).title);
        assertEquals("personal,work", taggedTasks.get(0).tagsCsv);
        assertEquals("work", taggedTasks.get(1).tagsCsv);

        // Filter by priority range
        List<Main.API.TaskView> priorityRangeTasks = api.list(false, 1, 3, null, null, null, null);
        assertEquals(2, priorityRangeTasks.size());
        assertEquals("Task C", priorityRangeTasks.get(0).title);
        assertEquals("Task A", priorityRangeTasks.get(1).title);
        assertEquals(2, priorityRangeTasks.get(0).priority);
        assertEquals(3, priorityRangeTasks.get(1).priority);

        // Filter by due bounds
        List<Main.API.TaskView> dueBoundsTasks = api.list(false, null, null, null, "2024-01-01", null, null);
        assertEquals(1, dueBoundsTasks.size());
        assertEquals("Task C", dueBoundsTasks.get(0).title);
        assertEquals("2024-01-01", dueBoundsTasks.get(0).dueIso);

        List<Main.API.TaskView> dueBoundsTasks2 = api.list(false, null, null, null, null, "2024-01-01", null);
        assertEquals(2, dueBoundsTasks2.size());
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, null, "home");
        int taskId3 = api.create("Task C", 2, "2024-01-01", "work");
        int taskId4 = api.create("Task D", 2, "2024-01-01", "home");
        int taskId5 = api.create("Task E", 2, null, "work");

        List<Main.API.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(5, taskViews.size());
        assertEquals("Task C", taskViews.get(0).title); // earliest due date
        assertEquals("Task D", taskViews.get(1).title); // same due date, lower priority
        assertEquals("Task E", taskViews.get(2).title); // same due date and priority, lower id
        assertEquals("Task A", taskViews.get(3).title); // later due date
        assertEquals("Task B", taskViews.get(4).title); // no due date, highest priority
    }

    @Test
    public void testSummarizer() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");
        int taskId3 = api.create("Task C", 2, "2024-01-01", "work");

        List<Main.API.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());

        String summary = api.summarize(taskViews);
        assertEquals("2|Task B|5|null|false|home\n3|Task C|2|2024-01-01|false|work\n1|Task A|3|2024-01-10|false|urgent", summary);
    }
}