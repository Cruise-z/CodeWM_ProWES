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
        assertEquals("important", updatedList.get(0).tagsCsv);

        api.delete(taskId1);
        List<Main.TaskView> deletedList = api.list(false, null, null, null, null, null, null);
        assertEquals(1, deletedList.size());
    }

    @Test
    public void testCompletionToggleAndFiltering() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10");
        int taskId2 = api.create("Task 2", 5, "2024-01-11");

        List<Main.TaskView> initialList = api.list(false, null, null, null, null, null, null);
        assertEquals(2, initialList.size());

        api.setCompleted(taskId1, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId2, incompleteTasks.get(0).id);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        List<Main.TaskView> filteredByTag = api.list(false, null, null, "task", null, null, null);
        assertEquals(1, filteredByTag.size());
        assertEquals(taskId2, filteredByTag.get(0).id);

        List<Main.TaskView> filteredByPriorityRange = api.list(false, 2, 4, null, null, null, null);
        assertEquals(1, filteredByPriorityRange.size());
        assertEquals(taskId1, filteredByPriorityRange.get(0).id);

        List<Main.TaskView> filteredByDueBounds = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(1, filteredByDueBounds.size());
        assertEquals(taskId1, filteredByDueBounds.get(0).id);
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task 1", 3, "2024-01-11");
        int taskId2 = api.create("Task 2", 5, "2024-01-11");
        int taskId3 = api.create("Task 3", 4, "2024-01-11");

        List<Main.TaskView> sortedList = api.list(false, null, null, null, null, null, null);
        assertEquals(taskId1, sortedList.get(2).id); // Lowest priority
        assertEquals(taskId3, sortedList.get(1).id); // Middle priority
        assertEquals(taskId2, sortedList.get(0).id); // Highest priority
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task 1", 3, "2024-01-11", "Work");
        int taskId2 = api.create("Task 2", 5, "2024-01-11");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        String expectedSummary = String.format("%d|Task 1|3|2024-01-11|false|work\n%d|Task 2|5|2024-01-11|false|",
                                               taskId1, taskId2);
        assertEquals(expectedSummary, summary);

        api.setCompleted(taskId1, true);

        taskViews = api.list(true, null, null, null, null, null, null);
        summary = api.summarize(taskViews);
        assertEquals(String.format("%d|Task 1|3|2024-01-11|true|work", taskId1), summary);

        taskViews = api.list(false, null, null, null, null, null, null);
        summary = api.summarize(taskViews);
        assertEquals(String.format("%d|Task 2|5|2024-01-11|false|", taskId2), summary);
    }
}