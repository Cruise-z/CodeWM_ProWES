import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testTaskCreation() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(task -> task.getId() == 1).findFirst().orElse(null);
        Main.TaskView taskB = tasks.stream().filter(task -> task.getId() == 2).findFirst().orElse(null);

        assertEquals("Task A", taskA.getTitle());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());
        assertEquals("work,urgent", taskA.getTagsCsv());

        assertEquals("Task B", taskB.getTitle());
        assertEquals(5, taskB.getPriority());
        assertEquals(null, taskB.getDueIso());
        assertEquals("home", taskB.getTagsCsv());
    }

    @Test
    public void testTaskEditing() {
        int taskId = api.create("Task C", 4, "2024-01-20", "Personal", "Meeting");
        api.edit(taskId, "Task C Updated", 5, "2024-01-21", "Personal", "Meeting Updated");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Task C Updated", task.getTitle());
        assertEquals(5, task.getPriority());
        assertEquals("2024-01-21", task.getDueIso());
        assertEquals("meeting,meeting updated,personal", task.getTagsCsv());
    }

    @Test
    public void testTaskDeletion() {
        int taskId1 = api.create("Task D", 3, "2024-01-25", "Travel");
        int taskId2 = api.create("Task E", 5, null, "Entertainment");

        api.delete(taskId1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Task E", task.getTitle());
        assertEquals(5, task.getPriority());
        assertEquals(null, task.getDueIso());
        assertEquals("entertainment", task.getTagsCsv());
    }

    @Test
    public void testTaskCompletion() {
        int taskId = api.create("Task F", 2, "2024-01-30", "Health");

        List<Main.TaskView> tasksBeforeCompletion = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksBeforeCompletion.size());
        assertFalse(tasksBeforeCompletion.get(0).isCompleted());

        api.setCompleted(taskId, true);

        List<Main.TaskView> tasksAfterCompletion = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterCompletion.size());
        assertTrue(tasksAfterCompletion.get(0).isCompleted());
    }

    @Test
    public void testTaskListing() {
        int taskId1 = api.create("Task G", 3, "2024-01-01", "Finance");
        int taskId2 = api.create("Task H", 5, "2024-01-02", "Sports");
        int taskId3 = api.create("Task I", 3, "2024-01-03", "Finance");

        List<Main.TaskView> tasks = api.list(null, null, null, "Finance", null, null, null);
        assertEquals(2, tasks.size());

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());

        assertEquals("Task H", sortedTasks.get(0).getTitle()); // Priority 5
        assertEquals("Task G", sortedTasks.get(1).getTitle()); // Priority 3, earlier date
        assertEquals("Task I", sortedTasks.get(2).getTitle()); // Priority 3, later date
    }

    @Test
    public void testTaskSummarizing() {
        int taskId1 = api.create("Task J", 3, "2024-01-04", "Books");
        int taskId2 = api.create("Task K", 5, "2024-01-05", "Games");
        int taskId3 = api.create("Task L", 3, "2024-01-06", "Books");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task J|3|2024-01-04|false|books" +
                     "\n2|Task K|5|2024-01-05|false|games" +
                     "\n3|Task L|3|2024-01-06|false|books", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-07", "InvalidTitle");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task M", 0, "2024-01-07", "InvalidPriority");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task N", 6, "2024-01-07", "InvalidPriority");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task O", 3, "InvalidDate", "InvalidDueDate");
        });
    }
}