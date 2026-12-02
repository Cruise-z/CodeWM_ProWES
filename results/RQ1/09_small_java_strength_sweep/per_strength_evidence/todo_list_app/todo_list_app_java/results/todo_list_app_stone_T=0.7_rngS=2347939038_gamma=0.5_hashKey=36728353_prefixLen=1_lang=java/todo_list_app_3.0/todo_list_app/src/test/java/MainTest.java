import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset(); // Ensure a clean state before each test
    }

    @Test
    public void testCreateTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        assertTrue(tasks.stream().anyMatch(task -> task.id == id1 && task.title.equals("Task A") && task.priority == 3 && "2024-01-10".equals(task.dueIso) && "work,urgent".equals(task.tagsCsv)));
        assertTrue(tasks.stream().anyMatch(task -> task.id == id2 && task.title.equals("Task B") && task.priority == 5 && task.dueIso == null && "home".equals(task.tagsCsv)));
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task C", 2, "2023-12-01", "Personal");

        api.edit(id, "Task CCC", 4, "2023-12-31", "updated");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> task.id == id && task.title.equals("Task CCC") && task.priority == 4 && "2023-12-31".equals(task.dueIso) && "personal,updated".equals(task.tagsCsv)));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task D", 5, "2023-12-05", "Cleanup");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().noneMatch(task -> task.id == id));
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Task E", 3, null, "Finance");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> task.id == id && task.completed));
    }

    @Test
    public void testFilterTasksByCompleted() {
        int id1 = api.create("Task F1", 3, null, "Task");
        int id2 = api.create("Task F2", 3, null, "Task");

        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);

        assertTrue(completedTasks.stream().anyMatch(task -> task.id == id1));
        assertTrue(pendingTasks.stream().anyMatch(task -> task.id == id2));
    }

    @Test
    public void testFilterTasksByTag() {
        int id1 = api.create("Task G1", 3, null, "TagA");
        int id2 = api.create("Task G2", 3, null, "TagB", "TagA");

        List<Main.TaskView> tasksWithTagA = api.list(null, null, null, "TagA", null, null, null);

        assertTrue(tasksWithTagA.stream().anyMatch(task -> task.id == id1));
        assertTrue(tasksWithTagA.stream().anyMatch(task -> task.id == id2));
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        int id1 = api.create("Task H1", 1, null, "Low");
        int id2 = api.create("Task H2", 3, null, "Medium");
        int id3 = api.create("Task H3", 5, null, "High");

        List<Main.TaskView> mediumAndHighPriorityTasks = api.list(null, 3, 5, null, null, null, null);

        assertTrue(mediumAndHighPriorityTasks.stream().anyMatch(task -> task.id == id2));
        assertTrue(mediumAndHighPriorityTasks.stream().anyMatch(task -> task.id == id3));
    }

    @Test
    public void testFilterTasksByDueDateBounds() {
        int id1 = api.create("Task I1", 3, "2023-01-01", "StartOfYear");
        int id2 = api.create("Task I2", 3, "2023-12-31", "EndOfYear");

        List<Main.TaskView> tasksIn2023 = api.list(null, null, null, null, "2023-12-31", "2023-01-01", null);

        assertTrue(tasksIn2023.stream().anyMatch(task -> task.id == id1));
        assertTrue(tasksIn2023.stream().anyMatch(task -> task.id == id2));
    }

    @Test
    public void testSortingTasksByDefaultComparator() {
        int id1 = api.create("Task J1", 3, "2023-01-01", "Tag");
        int id2 = api.create("Task J2", 3, "2023-01-01", "Tag");
        int id3 = api.create("Task J3", 5, "2023-01-01", "Tag");
        int id4 = api.create("Task J4", 5, "2023-01-01", "Tag");
        int id5 = api.create("Task J5", 5, null, "Tag");
        int id6 = api.create("Task J6", 5, null, "Tag");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.get(0).id == id6 || tasks.get(0).id == id5); // Either task with id 5 or 6 first (dueDate null)
        assertTrue(tasks.get(1).id == id6 || tasks.get(1).id == id5); // Either task with id 5 or 6 second (dueDate null)
        assertTrue(tasks.get(2).id == id1 || tasks.get(2).id == id2); // Either task with id 1 or 2 third (dueDate 2023-01-01, priority 3)
        assertTrue(tasks.get(3).id == id1 || tasks.get(3).id == id2); // Either task with id 1 or 2 fourth (dueDate 2023-01-01, priority 3)
        assertTrue(tasks.get(4).id == id3 || tasks.get(4).id == id4); // Either task with id 3 or 4 fifth (dueDate 2023-01-01, priority 5)
        assertTrue(tasks.get(5).id == id3 || tasks.get(5).id == id4); // Either task with id 3 or 4 sixth (dueDate 2023-01-01, priority 5)
    }

    @Test
    public void testSummarizeTasks() {
        int id1 = api.create("Task K1", 3, "2023-01-01", "Tag");
        int id2 = api.create("Task K2", 5, "2023-01-02", "Tag", "AnotherTag");
        int id3 = api.create("Task K3", 5, null, "Tag", "AnotherTag", "YetAnotherTag");
        api.setCompleted(id3, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.join("\n",
                id1 + "|Task K1|3|2023-01-01|false|tag",
                id2 + "|Task K2|5|2023-01-02|false|anotherTag,tag",
                id3 + "|Task K3|5|null|true|anotherTag,tag,yetanotherTag");
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-01-01")); // Empty title
        assertThrows(IllegalArgumentException.class, () -> api.create(" ", 3, "2023-01-01")); // Blank title
        assertThrows(IllegalArgumentException.class, () -> api.create("Task L1", 0, "2023-01-01")); // Priority out of range
        assertThrows(IllegalArgumentException.class, () -> api.create("Task L2", 6, "2023-01-01")); // Priority out of range
        assertThrows(IllegalArgumentException.class, () -> api.create("Task L3", 3, "2023-01-040")); // Invalid date format
    }
}