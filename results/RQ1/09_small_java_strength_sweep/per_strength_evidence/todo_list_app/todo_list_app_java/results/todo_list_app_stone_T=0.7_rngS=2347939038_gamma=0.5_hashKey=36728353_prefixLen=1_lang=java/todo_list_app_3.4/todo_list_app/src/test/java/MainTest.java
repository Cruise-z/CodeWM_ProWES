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
    public void testReset() {
        int id = api.create("Task 1", 3, "2023-04-04", "tag1");
        assertTrue(api.list(null, null, null, null, null, null, null).stream().anyMatch(task -> task.id == id));
        api.reset();
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testCreateTask() {
        int id = api.create("Task 1", 3, "2023-04-04", "tag1", "tag2");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> task.id == id && task.priority == 3 && task.dueIso.equals("2023-04-04")));
        assertTrue(tasks.get(0).tagsCsv.contains("tag1,tag2") || tasks.get(0).tagsCsv.contains("tag2,tag1"));
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-04-04", "tag"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2023-04-04", "tag"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 6, "2023-04-04", "tag"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 0, "2023-04-04", "tag"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "invalid-date", "tag"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "", 3, "2023-04-04", "tag"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task 1", 6, "2023-04-04", "tag"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task 1", 0, "2023-04-04", "tag"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task 1", 3, "invalid-date", "tag"));
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task 1", 3, "2023-04-04", "tag1");
        api.edit(id, "Task 2", 4, "2023-04-05", "tag2");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> task.id == id && task.priority == 4 && task.dueIso.equals("2023-04-05")));
        assertTrue(tasks.get(0).tagsCsv.contains("tag2") && !tasks.get(0).tagsCsv.contains("tag1"));
        assertTrue(tasks.get(0).title.equals("Task 2"));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task 1", 3, "2023-04-04", "tag1");
        assertTrue(api.list(null, null, null, null, null, null, null).stream().anyMatch(task -> task.id == id));
        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).stream().noneMatch(task -> task.id == id));
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Task 1", 3, "2023-04-04", "tag1");
        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);
        api.setCompleted(id, true);
        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed);
    }

    @Test
    public void testFilterTasksByCompleted() {
        int id1 = api.create("Task 1", 3, "2023-04-04", "tag1");
        int id2 = api.create("Task 2", 5, "2023-04-05", "tag2");
        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);

        assertTrue(completedTasks.stream().anyMatch(task -> task.id == id1));
        assertTrue(pendingTasks.stream().anyMatch(task -> task.id == id2));
        assertTrue(completedTasks.stream().noneMatch(task -> task.id == id2));
        assertTrue(pendingTasks.stream().noneMatch(task -> task.id == id1));
    }

    @Test
    public void testFilterTasksByTag() {
        int id1 = api.create("Task 1", 3, "2023-04-04", "tag1");
        int id2 = api.create("Task 2", 5, "2023-04-05", "tag2");

        List<Main.TaskView> tasksWithTag1 = api.list(null, null, null, "tag1", null, null, null);
        List<Main.TaskView> tasksWithTag2 = api.list(null, null, null, "tag2", null, null, null);

        assertTrue(tasksWithTag1.stream().anyMatch(task -> task.id == id1));
        assertTrue(tasksWithTag2.stream().anyMatch(task -> task.id == id2));
        assertTrue(tasksWithTag1.stream().noneMatch(task -> task.id == id2));
        assertTrue(tasksWithTag2.stream().noneMatch(task -> task.id == id1));
    }

    @Test
    public void testFilterTasksByPriority() {
        int id1 = api.create("Task 1", 3, "2023-04-04", "tag1");
        int id2 = api.create("Task 2", 5, "2023-04-05", "tag2");

        List<Main.TaskView> tasksWithPriority3 = api.list(null, 3, 3, null, null, null, null);
        List<Main.TaskView> tasksWithPriority5 = api.list(null, 5, 5, null, null, null, null);

        assertTrue(tasksWithPriority3.stream().anyMatch(task -> task.id == id1));
        assertTrue(tasksWithPriority5.stream().anyMatch(task -> task.id == id2));
        assertTrue(tasksWithPriority3.stream().noneMatch(task -> task.id == id2));
        assertTrue(tasksWithPriority5.stream().noneMatch(task -> task.id == id1));
    }

    @Test
    public void testFilterTasksByDateBounds() {
        int id1 = api.create("Task 1", 3, "2023-04-04", "tag1");
        int id2 = api.create("Task 2", 5, "2023-04-05", "tag2");

        List<Main.TaskView> tasksInRange = api.list(null, null, null, null, "2023-04-05", "2023-04-04", null);
        List<Main.TaskView> tasksBeforeRange = api.list(null, null, null, null, "2023-04-04", null, null);
        List<Main.TaskView> tasksAfterRange = api.list(null, null, null, null, null, "2023-04-05", null);

        assertTrue(tasksInRange.stream().anyMatch(task -> task.id == id1));
        assertTrue(tasksInRange.stream().anyMatch(task -> task.id == id2));
        assertTrue(tasksBeforeRange.stream().anyMatch(task -> task.id == id1));
        assertTrue(tasksAfterRange.stream().anyMatch(task -> task.id == id2));

        assertTrue(tasksInRange.size() == 2);
        assertTrue(tasksBeforeRange.size() == 1);
        assertTrue(tasksAfterRange.size() == 1);
    }

    @Test
    public void testSortingTasks() {
        api.create("Task 3", 3, "2023-04-04", "tag3");
        api.create("Task 1", 3, "2023-04-04", "tag1");
        api.create("Task 2", 5, "2023-04-04", "tag2");
        api.create("Task 4", 3, null, "tag4");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(tasks.get(0).id, 4);
        assertEquals(tasks.get(1).id, 3);
        assertEquals(tasks.get(2).id, 2);
        assertEquals(tasks.get(3).id, 1);
    }

    @Test
    public void testSummarizingTasks() {
        int id1 = api.create("Task 1", 3, "2023-04-04", "tag1", "tag2");
        int id2 = api.create("Task 2", 5, "2023-04-05", "tag3", "tag4");
        String expectedSummary = String.format("1|Task 1|3|2023-04-04|false|tag1,tag2%n" +
                                              "2|Task 2|5|2023-04-05|false|tag3,tag4");
        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        assertEquals(expectedSummary, summary);
    }
}