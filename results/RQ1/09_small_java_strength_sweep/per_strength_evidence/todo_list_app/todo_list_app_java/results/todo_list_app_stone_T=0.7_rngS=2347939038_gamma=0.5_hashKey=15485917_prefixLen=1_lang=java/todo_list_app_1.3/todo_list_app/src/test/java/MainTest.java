import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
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
        api.edit(id, "Updated Task A", 4, "2024-02-10", "Updated Work", "Updated Urgent");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-10", taskView.dueIso);
        assertEquals("updated urgent,updated work", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id1, true);
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(2, pendingTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(1, workTasks.get(0).id);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(2, homeTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasksWithPriority3to5 = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, tasksWithPriority3to5.size());

        List<Main.TaskView> tasksWithPriority4to5 = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, tasksWithPriority4to5.size());
        assertEquals(2, tasksWithPriority4to5.get(0).id);
    }

    @Test
    public void testFilterByDueBounds() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, "2024-02-15", "Home");

        List<Main.TaskView> tasksBeforeFeb15 = api.list(null, null, null, null, "2024-02-15", null, null);
        assertEquals(1, tasksBeforeFeb15.size());
        assertEquals(1, tasksBeforeFeb15.get(0).id);

        List<Main.TaskView> tasksAfterJan10 = api.list(null, null, null, null, null, "2024-01-10", null);
        assertEquals(2, tasksAfterJan10.size());

        List<Main.TaskView> tasksBetweenJan10AndFeb15 = api.list(null, null, null, null, "2024-02-15", "2024-01-10", null);
        assertEquals(2, tasksBetweenJan10AndFeb15.size());
    }

    @Test
    public void testSortTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, "2024-02-15", "Home");
        int id3 = api.create("Task C", 4, null, "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertEquals(1, tasks.get(0).id); // Task A, due 2024-01-10
        assertEquals(2, tasks.get(1).id); // Task B, due 2024-02-15
        assertEquals(3, tasks.get(2).id); // Task C, due null (should be last)
    }

    @Test
    public void testSummarizeTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id1, true);
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task A|3|2024-01-10|true|urgent,work\n2|Task B|5||false|home", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
    }
}