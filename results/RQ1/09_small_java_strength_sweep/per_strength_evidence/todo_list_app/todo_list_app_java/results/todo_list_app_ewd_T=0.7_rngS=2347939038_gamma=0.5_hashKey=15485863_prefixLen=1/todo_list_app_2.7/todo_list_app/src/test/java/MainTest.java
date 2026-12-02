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

        int taskId2 = api.create("Task 2", 5, null, "Home");
        assertEquals(2, taskId2);

        // Attempt to create task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 3", 0, "2024-01-11"));

        // Attempt to create task with invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11"));

        // Attempt to create task with invalid due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 4", 3, "invalid-date"));

        // Edit task
        api.edit(taskId1, "Updated Task 1", null, null, "Work", "Important");
        List<Main.TaskView> updatedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Updated Task 1", updatedTasks.get(0).title);
        assertEquals("work,important", updatedTasks.get(0).tagsCsv);

        // Delete task
        api.delete(taskId1);
        List<Main.TaskView> remainingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
    }

    @Test
    public void testCompletionToggleAndFilters() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task 2", 5, null, "Home");

        // Toggle completion
        api.setCompleted(taskId1, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, completedTasks.get(0).id);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(2, incompleteTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> filteredByTag = api.list(false, null, null, "home", null, null, null);
        assertEquals(1, filteredByTag.size());
        assertEquals("Task 2", filteredByTag.get(0).title);

        // Filter by priority range
        List<Main.TaskView> filteredByPriorityRange = api.list(false, 4, 5, null, null, null, null);
        assertEquals(1, filteredByPriorityRange.size());
        assertEquals(2, filteredByPriorityRange.get(0).id);

        // Filter by due bounds
        List<Main.TaskView> filteredByDueBounds = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(1, filteredByDueBounds.size());
        assertEquals("Task 1", filteredByDueBounds.get(0).title);
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task 2", 5, null, "Home");

        List<Main.TaskView> defaultSorted = api.list(false, null, null, null, null, null, null);
        assertEquals(1, defaultSorted.get(0).id); // Lower due date first
        assertEquals(2, defaultSorted.get(1).id);

        int taskId3 = api.create("Task 3", 1, "2024-01-11", "Personal");
        List<Main.TaskView> newDefaultSorted = api.list(false, null, null, null, null, null, null);
        assertEquals(1, newDefaultSorted.get(0).id); // Lower due date first
        assertEquals(2, newDefaultSorted.get(1).id); // Higher due date null
        assertEquals(3, newDefaultSorted.get(2).id); // Higher due date second
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task 2", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task 1|3|2024-01-10|false|work\n2|Task 2|5||false|home", summary);
    }
}