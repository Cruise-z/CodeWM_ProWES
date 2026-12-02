import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-01", "Work", "Personal");
        api.create("Task D", 1, "2024-01-01", "Work", "Project");
        api.create("Task E", 4, "2024-01-01", "Home", "Chores");
        api.create("Task F", 5, "2024-01-01", "Work", "Meeting");
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[0]);
        assertEquals(6, api.list(null, null, null, null, null, null, null).size());
    }

    @Test
    public void testCrudOperations() {
        assertEquals(6, api.list(null, null, null, null, null, null, null).size());

        int newTaskId = api.create("Task G", 5, "2024-01-01", "Work", "Project");
        assertEquals(7, api.list(null, null, null, null, null, null, null).size());

        api.edit(newTaskId, "Task G Updated", 4, "2024-01-02");
        assertEquals("Task G Updated", api.list(null, null, null, null, null, null, null)
                .stream()
                .filter(taskView -> taskView.id == newTaskId)
                .findFirst()
                .get()
                .title);

        api.delete(newTaskId);
        assertEquals(6, api.list(null, null, null, null, null, null, null).size());
    }

    @Test
    public void testCompletionToggle() {
        api.setCompleted(1, true);
        assertTrue(api.list(null, null, null, null, null, null, null)
                .stream()
                .filter(taskView -> taskView.id == 1)
                .findFirst()
                .get()
                .completed);

        api.setCompleted(1, false);
        assertFalse(api.list(null, null, null, null, null, null, null)
                .stream()
                .filter(taskView -> taskView.id == 1)
                .findFirst()
                .get()
                .completed);
    }

    @Test
    public void testFiltering() {
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(6, allTasks.size());

        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(4, workTasks.size());

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(4, highPriorityTasks.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        api.setCompleted(2, true);
        List<Main.TaskView> updatedCompletedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, updatedCompletedTasks.size());
    }

    @Test
    public void testSorting() {
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);

        assertEquals(6, allTasks.size());
        assertEquals(4, allTasks.get(0).id);  // Task D, due 2024-01-01, priority 1
        assertEquals(3, allTasks.get(1).id);  // Task C, due 2024-01-01, priority 2
        assertEquals(5, allTasks.get(2).id);  // Task E, due 2024-01-01, priority 4
        assertEquals(6, allTasks.get(3).id);  // Task F, due 2024-01-01, priority 5
        assertEquals(1, allTasks.get(4).id);  // Task A, due 2024-01-10, priority 3
        assertEquals(2, allTasks.get(5).id);  // Task B, due null, priority 5
    }

    @Test
    public void testSummarize() {
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(allTasks);
        assertEquals("1|Task A|3|2024-01-10|false|personal,urgent,work\n" +
                     "2|Task B|5|null|false|home\n" +
                     "3|Task C|2|2024-01-01|false|personal,project,work\n" +
                     "4|Task D|1|2024-01-01|false|project,work\n" +
                     "5|Task E|4|2024-01-01|false|chores,home\n" +
                     "6|Task F|5|2024-01-01|false|meeting,project,work", summary);
    }

    @Test
    public void testDueBoundsFiltering() {
        List<Main.TaskView> tasksWithinBounds = api.list(null, null, null, null, "2024-01-01", "2024-01-01", null);
        assertEquals(4, tasksWithinBounds.size());

        List<Main.TaskView> tasksAfterCertainDate = api.list(null, null, null, null, null, "2024-01-01", null);
        assertEquals(6, tasksAfterCertainDate.size());

        List<Main.TaskView> tasksBeforeCertainDate = api.list(null, null, null, null, "2024-01-01", null, null);
        assertEquals(4, tasksBeforeCertainDate.size());
    }

    @Test
    public void testEdgeCases() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task X", 6, "2024-01-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task Y", 0, "2024-01-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task Z", 5, "invalid-date"));

        int taskId = api.create("Task W", 5, "2024-01-01", "Tag");
        api.edit(taskId, null, null, null, "New Tag");
        assertEquals(Arrays.asList("new tag"), new ArrayList<>(api.findById(taskId).getTags()));
    }

    private Main.Task findById(int id) {
        return api.list(null, null, null, null, null, null, null)
                .stream()
                .filter(taskView -> taskView.id == id)
                .findFirst()
                .map(taskView -> new Main.Task(taskView.id, taskView.title, taskView.completed, taskView.priority,
                        taskView.dueIso != null ? java.time.LocalDate.parse(taskView.dueIso) : null,
                        new java.util.HashSet<>(Arrays.asList(taskView.tagsCsv.split(",")))))
                .orElse(null);
    }
}