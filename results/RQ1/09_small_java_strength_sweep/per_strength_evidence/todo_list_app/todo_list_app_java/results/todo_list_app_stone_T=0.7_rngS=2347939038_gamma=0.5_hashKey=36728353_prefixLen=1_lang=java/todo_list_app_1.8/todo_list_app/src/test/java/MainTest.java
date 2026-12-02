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
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        id = api.create("Task B", 5, null, "Home");
        assertEquals(2, id);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task A", 4, "2024-01-11", "Personal", "Important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> 
            task.id == 1 &&
            task.title.equals("Updated Task A") &&
            task.priority == 4 &&
            task.dueIso.equals("2024-01-11") &&
            task.tagsCsv.contains("important") &&
            task.tagsCsv.contains("personal")
        ));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> task.completed));
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertTrue(incompleteTasks.stream().anyMatch(task -> task.id == 1));

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertTrue(completeTasks.stream().anyMatch(task -> task.id == 2));
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertTrue(workTasks.stream().anyMatch(task -> task.tagsCsv.contains("work")));

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertTrue(homeTasks.stream().anyMatch(task -> task.tagsCsv.contains("home")));
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasksWithPriority3to5 = api.list(null, 3, 5, null, null, null, null);
        assertTrue(tasksWithPriority3to5.size() == 2);

        List<Main.TaskView> tasksWithPriority4to5 = api.list(null, 4, 5, null, null, null, null);
        assertTrue(tasksWithPriority4to5.size() == 1);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-01-20", "Home");

        List<Main.TaskView> tasksDueBefore20 = api.list(null, null, null, null, "2024-01-20", null, null);
        assertTrue(tasksDueBefore20.size() == 2);

        List<Main.TaskView> tasksDueAfter20 = api.list(null, null, null, null, null, "2024-01-20", null);
        assertTrue(tasksDueAfter20.size() == 1);
    }

    @Test
    public void testDefaultSorting() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 3, "2024-01-09", "Work");
        api.create("Task D", 3, "2024-01-09", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Due date ascending, nulls last, priority descending, id ascending
        assertTrue(tasks.get(0).id == 3);
        assertTrue(tasks.get(1).id == 4);
        assertTrue(tasks.get(2).id == 1);
        assertTrue(tasks.get(3).id == 2);
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = 
            "1|Task A|3|2024-01-10||work\n" +
            "2|Task B|5||done|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work"));
    }

    @Test
    public void testIdImmutability() {
        int id = api.create("Task A", 3, "2024-01-10", "Work");
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 3, "2024-01-10", "Work"));
    }

    @Test
    public void testTagNormalization() {
        int id = api.create("Task A", 3, "2024-01-10", " Work ", " Urgent ", "  work ");
        List<Main.TaskView> tasks = api.list(null, null, null, "work", null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> task.tagsCsv.contains("work") && task.tagsCsv.contains("urgent")));
        assertTrue(tasks.stream().noneMatch(task -> task.tagsCsv.contains(" Work ") || task.tagsCsv.contains(" Urgent ")));
    }
}