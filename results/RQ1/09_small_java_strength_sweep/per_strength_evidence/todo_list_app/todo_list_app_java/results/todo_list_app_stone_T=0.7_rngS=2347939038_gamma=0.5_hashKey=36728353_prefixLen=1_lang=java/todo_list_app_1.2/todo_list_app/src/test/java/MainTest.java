import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]); // Initialize the application
        api = new Main.API();
        api.reset(); // Ensure a clean state
    }

    @Test
    void testCreateTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Task A", task.title);
        assertEquals(false, task.completed);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task A", 5, "2024-02-10", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Updated Task A", task.title);
        assertEquals(false, task.completed);
        assertEquals(5, task.priority);
        assertEquals("2024-02-10", task.dueIso);
        assertEquals("personal", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(true, task.completed);
    }

    @Test
    void testFilterByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
    }

    @Test
    void testFilterByTag() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());

        List<Main.TaskView> unknownTagTasks = api.list(null, null, null, "unknown", null, null, null);
        assertEquals(0, unknownTagTasks.size());
    }

    @Test
    void testFilterByPriorityRange() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());

        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());

        List<Main.TaskView> allTasks = api.list(null, 1, 5, null, null, null, null);
        assertEquals(2, allTasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, "2024-02-15", "Home");

        List<Main.TaskView> tasksBeforeFeb15 = api.list(null, null, null, null, "2024-02-15", null, null);
        assertEquals(1, tasksBeforeFeb15.size());

        List<Main.TaskView> tasksOnOrAfterJan10 = api.list(null, null, null, null, null, "2024-01-10", null);
        assertEquals(2, tasksOnOrAfterJan10.size());

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2024-01-31", "2024-02-14", null);
        assertEquals(1, tasksBetweenDates.size());
    }

    @Test
    void testSortTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 4, "2024-01-10", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        assertEquals(2, tasks.get(0).id); // null due date comes first
        assertEquals(3, tasks.get(1).id); // same due date, higher priority
        assertEquals(1, tasks.get(2).id); // same due date, same priority, lower id
    }

    @Test
    void testSummarizeTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("2|Task B|5|null|true|home\n1|Task A|3|2024-01-10|false|urgent,work", summary);
    }

    @Test
    void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work", "Urgent"));

        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "", 3, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 0, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 6, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 3, "invalid-date", "Work", "Urgent"));
    }
}