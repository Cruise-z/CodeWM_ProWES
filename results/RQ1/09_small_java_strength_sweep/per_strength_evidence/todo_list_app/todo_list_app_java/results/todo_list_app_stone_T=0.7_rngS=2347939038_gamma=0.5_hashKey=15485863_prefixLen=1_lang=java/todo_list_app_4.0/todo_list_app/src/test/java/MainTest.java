import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setup() {
        Main.main(new String[0]);
        this.api = new Main.API();
        this.api.reset();
    }

    @Test
    public void testCRUDAndValidation() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11")); // Title cannot be blank
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, "2024-01-11")); // Priority out of bounds
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-11")); // Priority out of bounds
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date")); // Invalid date format

        api.edit(taskId1, "Task 1 Edited", 4, "2024-01-15", "Important");
        List<Main.TaskView> updatedList = api.list(false, null, null, null, null, null, null);
        assertEquals("Task 1 Edited", updatedList.get(0).title);
        assertEquals(4, updatedList.get(0).priority);
        assertEquals("2024-01-15", updatedList.get(0).dueIso);
        assertEquals("home,important", updatedList.get(0).tagsCsv);

        api.delete(taskId1);
        List<Main.TaskView> listAfterDelete = api.list(false, null, null, null, null, null, null);
        assertEquals(1, listAfterDelete.size());
    }

    @Test
    public void testCompletionToggleFilterSort() {
        int taskId1 = api.create("Task 1", 3, "2024-01-11", "Work");
        int taskId2 = api.create("Task 2", 5, "2024-01-11", "Home");

        api.setCompleted(taskId1, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Task 2", incompleteTasks.get(0).title);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task 1", completedTasks.get(0).title);
    }

    @Test
    public void testFilterByTagAndDueBounds() {
        int taskId1 = api.create("Task 1", 3, "2024-01-11", "Work", "Important");
        int taskId2 = api.create("Task 2", 5, "2024-01-15", "Home", "Personal");
        int taskId3 = api.create("Task 3", 2, "2024-01-10", "Work", "Important");
        int taskId4 = api.create("Task 4", 4, null, "Home", "Personal");
        int taskId5 = api.create("Task 5", 1, "2024-01-11", "Work", "Important", "Personal");

        List<Main.TaskView> filteredByTag = api.list(false, null, null, "work", null, null, null);
        assertEquals(4, filteredByTag.size()); // Tasks 1, 3, 5 match the 'work' tag

        List<Main.TaskView> filteredByDueBounds = api.list(false, null, null, null, "2024-01-11", "2024-01-11", null);
        assertEquals(2, filteredByDueBounds.size()); // Tasks 1 and 5 fall within the due date range

        List<Main.TaskView> filteredByMultiple = api.list(false, null, null, "personal", null, "2024-01-11", null);
        assertEquals(2, filteredByMultiple.size()); // Tasks 2 and 5 match both criteria
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task 1", 3, "2024-01-11", "Work");
        int taskId2 = api.create("Task 2", 5, null, "Home");
        int taskId3 = api.create("Task 3", 2, "2024-01-11", "Work");
        int taskId4 = api.create("Task 4", 4, null, "Home");

        List<Main.TaskView> defaultSorted = api.list(false, null, null, null, null, null, null);
        assertEquals(defaultSorted.size(), 4);
        assertEquals(defaultSorted.get(0).title, "Task 3"); // Lower due date, higher priority
        assertEquals(defaultSorted.get(1).title, "Task 1"); // Same due date, lower priority
        assertEquals(defaultSorted.get(2).title, "Task 4"); // Null due date, lower priority
        assertEquals(defaultSorted.get(3).title, "Task 2"); // Null due date, highest priority
    }

    @Test
    public void testSummarizer() {
        int taskId1 = api.create("Task 1", 3, "2024-01-11", "Work");
        int taskId2 = api.create("Task 2", 5, null, "Home");

        List<Main.TaskView> taskList = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskList);

        assertEquals("2|Task 2|5|null|false|home\n3|Task 1|3|2024-01-11|false|work", summary);

        taskList = api.list(true, null, null, null, null, null, null);
        assertEquals("", api.summarize(taskList)); // Empty string for no tasks
    }
}