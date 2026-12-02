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
        int taskId1 = api.create("Task D", 2, "2024-01-25", "Travel");
        int taskId2 = api.create("Task E", 3, "2024-01-26", "Health");

        api.delete(taskId1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Task E", task.getTitle());
        assertEquals(3, task.getPriority());
        assertEquals("2024-01-26", task.getDueIso());
        assertEquals("health", task.getTagsCsv());
    }

    @Test
    public void testTaskCompletion() {
        int taskId = api.create("Task F", 3, "2024-01-27", "Finance");

        api.setCompleted(taskId, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(0, pendingTasks.size());

        Main.TaskView task = completedTasks.get(0);
        assertEquals("Task F", task.getTitle());
        assertEquals(3, task.getPriority());
        assertEquals("2024-01-27", task.getDueIso());
        assertEquals("finance", task.getTagsCsv());
        assertEquals(true, task.isCompleted());
    }

    @Test
    public void testTaskListing() {
        int taskId1 = api.create("Task G", 5, "2024-01-30", "Sports");
        int taskId2 = api.create("Task H", 3, "2024-01-29", "Sports");
        int taskId3 = api.create("Task I", 4, "2024-01-29", "Books");

        List<Main.TaskView> tasks = api.list(null, null, null, "Sports", null, null, null);
        assertEquals(2, tasks.size());

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, "2024-01-29", null, null);
        assertEquals(2, sortedTasks.size());

        assertEquals(2, sortedTasks.get(0).getId()); // Lower priority first
        assertEquals(3, sortedTasks.get(1).getId()); // Same priority, by ID

        List<Main.TaskView> noTasks = api.list(null, null, null, "Gaming", null, null, null);
        assertEquals(0, noTasks.size());
    }

    @Test
    public void testTaskSummarizing() {
        int taskId1 = api.create("Task J", 3, "2024-02-01", "Games", "Fun", "Relaxation");
        int taskId2 = api.create("Task K", 5, "2024-02-02", "Games");
        int taskId3 = api.create("Task L", 4, null, "Games", "Fun", "Adventure");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task J|3|2024-02-01|false|fun,games,relaxation\n" +
                     "2|Task K|5|2024-02-02|false|games\n" +
                     "3|Task L|4|null|false|adventure,fun,games", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-01"); // Blank title
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task M", 6, "2024-01-01"); // Priority out of range
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task N", 3, "2024-01-32"); // Invalid date
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Task O", 3, "2024-01-01"); // Non-existent ID
        });
    }
}