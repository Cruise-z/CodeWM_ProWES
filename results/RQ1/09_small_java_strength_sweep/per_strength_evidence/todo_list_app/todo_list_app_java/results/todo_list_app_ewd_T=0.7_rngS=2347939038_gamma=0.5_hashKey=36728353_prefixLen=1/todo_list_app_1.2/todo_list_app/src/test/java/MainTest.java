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
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work");
        api.edit(id, "Task B", 5, "2024-01-15", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Task B", task.title);
        assertEquals(5, task.priority);
        assertEquals("2024-01-15", task.dueIso);
        assertEquals("home", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(true, task.completed);
    }

    @Test
    void testFilterByCompleted() {
        api.create("Task A", 3, "2024-01-10", "Work");
        int idB = api.create("Task B", 5, null, "Home");
        api.setCompleted(idB, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    void testFilterByTag() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
    }

    @Test
    void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> priority3to5Tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3to5Tasks.size());

        List<Main.TaskView> priority4to5Tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, priority4to5Tasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-01-15", "Home");

        List<Main.TaskView> dueBefore20240112 = api.list(null, null, null, null, "2024-01-12", null, null);
        assertEquals(1, dueBefore20240112.size());

        List<Main.TaskView> dueAfter20240112 = api.list(null, null, null, null, null, "2024-01-12", null);
        assertEquals(1, dueAfter20240112.size());

        List<Main.TaskView> dueBetween20240110And20240115 = api.list(null, null, null, null, "2024-01-15", "2024-01-10", null);
        assertEquals(2, dueBetween20240110And20240115.size());
    }

    @Test
    void testDefaultSorting() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-01-09", "Home");
        api.create("Task C", 5, "2024-01-09", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        assertEquals("Task B", tasks.get(0).title);
        assertEquals("Task C", tasks.get(1).title);
        assertEquals("Task A", tasks.get(2).title);
    }

    @Test
    void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-01-15", "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|work\n2|Task B|5|2024-01-15|true|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work"));

        int id = api.create("Task A", 3, "2024-01-10", "Work");
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 3, "invalid-date", "Work"));
    }
}