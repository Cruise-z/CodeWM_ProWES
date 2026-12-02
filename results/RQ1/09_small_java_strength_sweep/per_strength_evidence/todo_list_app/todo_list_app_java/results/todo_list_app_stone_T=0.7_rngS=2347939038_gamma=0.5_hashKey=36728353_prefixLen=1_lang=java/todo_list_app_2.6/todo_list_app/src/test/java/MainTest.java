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
        int taskId2 = api.create("Task E", 3, "2024-01-26", "Shopping");

        api.delete(taskId1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView remainingTask = tasks.get(0);
        assertEquals("Task E", remainingTask.getTitle());
        assertEquals(3, remainingTask.getPriority());
        assertEquals("2024-01-26", remainingTask.getDueIso());
        assertEquals("shopping", remainingTask.getTagsCsv());
    }

    @Test
    public void testTaskCompletion() {
        int taskId = api.create("Task F", 3, "2024-01-30", "Health", "Check-up");

        List<Main.TaskView> tasksBeforeCompletion = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksBeforeCompletion.size());

        Main.TaskView taskBeforeCompletion = tasksBeforeCompletion.get(0);
        assertEquals(false, taskBeforeCompletion.isCompleted());

        api.setCompleted(taskId, true);

        List<Main.TaskView> tasksAfterCompletion = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterCompletion.size());

        Main.TaskView taskAfterCompletion = tasksAfterCompletion.get(0);
        assertEquals(true, taskAfterCompletion.isCompleted());
    }

    @Test
    public void testTaskListingWithFilters() {
        api.create("Task G", 5, "2024-02-01", "Home", "Laundry");
        api.create("Task H", 3, "2024-02-02", "Home", "Cooking");
        api.create("Task I", 2, "2024-02-03", "Home", "Vacuum");
        api.create("Task J", 4, "2024-02-04", "Work", "Report");
        api.create("Task K", 5, "2024-02-05", "Work", "Meeting");
        api.create("Task L", 3, "2024-02-06", "Work", "Emails");
        api.create("Task M", 5, "2024-02-07", "Travel", "Flight");

        List<Main.TaskView> filteredTasks = api.list(
                false,
                3,
                5,
                "Home",
                "2024-02-05",
                "2024-02-02",
                "dueDate, priority, id"
        );

        assertEquals(2, filteredTasks.size());

        Main.TaskView taskG = filteredTasks.get(0);
        assertEquals("Task G", taskG.getTitle());
        assertEquals(5, taskG.getPriority());
        assertEquals("2024-02-01", taskG.getDueIso());
        assertEquals("home,laundry", taskG.getTagsCsv());

        Main.TaskView taskH = filteredTasks.get(1);
        assertEquals("Task H", taskH.getTitle());
        assertEquals(3, taskH.getPriority());
        assertEquals("2024-02-02", taskH.getDueIso());
        assertEquals("home,cooking", taskH.getTagsCsv());
    }

    @Test
    public void testTaskSummarization() {
        int taskId1 = api.create("Task N", 3, "2024-02-08", "Home", "Laundry");
        int taskId2 = api.create("Task O", 5, "2024-02-09", "Work", "Report");
        int taskId3 = api.create("Task P", 3, "2024-02-10", "Travel", "Flight");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format(
                "%d|Task N|3|2024-02-08|false|home,laundry\n" +
                "%d|Task O|5|2024-02-09|false|report,work\n" +
                "%d|Task P|3|2024-02-10|false|flight,travel",
                taskId1, taskId2, taskId3
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-02-01", "Home");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task R", 0, "2024-02-01", "Home");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task R", 6, "2024-02-01", "Home");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task R", 3, "invalid-date", "Home");
        });

        assertDoesNotThrow(() -> {
            api.create("Task R", 3, "2024-02-01", "Home");
        });
    }
}