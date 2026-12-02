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
        api.reset();
    }

    @Test
    public void testCreateAndListTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        assertTrue(tasks.stream().anyMatch(task -> task.id == id1 && task.title.equals("Task A") && task.priority == 3));
        assertTrue(tasks.stream().anyMatch(task -> task.id == id2 && task.title.equals("Task B") && task.priority == 5));
    }

    @Test
    public void testEditTask() {
        int id = api.create("Initial Title", 2, "2024-01-15", "Tag1");

        api.edit(id, "Updated Title", 4, "2024-01-16", "Tag2");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(id, task.id);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-01-16", task.dueIso);
        assertEquals("tag2", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        api.delete(id1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id2, tasks.get(0).id);
    }

    @Test
    public void testSetCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        api.setCompleted(id1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        assertTrue(tasks.stream().anyMatch(task -> task.id == id1 && task.completed));
        assertTrue(tasks.stream().anyMatch(task -> task.id == id2 && !task.completed));
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        api.setCompleted(id1, true);
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(id2, pendingTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Tag1");
        int id2 = api.create("Task B", 5, null, "Home", "Tag2");

        List<Main.TaskView> taggedTasks = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals(id1, taggedTasks.get(0).id);

        List<Main.TaskView> otherTaggedTasks = api.list(null, null, null, "tag2", null, null, null);
        assertEquals(1, otherTaggedTasks.size());
        assertEquals(id2, otherTaggedTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> priorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals(3, priorityTasks.get(0).priority);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-01-15", "Home");

        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-11", "2024-01-14", null);
        assertEquals(0, dueTasks.size());

        List<Main.TaskView> dueTasksInRange = api.list(null, null, null, null, "2024-01-15", "2024-01-15", null);
        assertEquals(1, dueTasksInRange.size());
        assertEquals("2024-01-15", dueTasksInRange.get(0).dueIso);
    }

    @Test
    public void testSorting() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 3, "2024-01-10", "Personal");
        api.create("Task D", 2, "2024-01-11", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals(Arrays.asList(2, 3, 4, 1), tasks.stream().map(task -> task.id).collect(Collectors.toList()));
    }

    @Test
    public void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Tag1");
        api.create("Task B", 5, null, "Home", "Tag2");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "2|Task B|5||false|tag2\n3|Task A|3|2024-01-10|false|tag1";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Tag1"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-01-10", "Tag1"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date", "Tag1"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "", 3, "2024-01-10", "Tag1"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Valid Title", 6, "2024-01-10", "Tag1"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Valid Title", 3, "invalid-date", "Tag1"));
    }
}