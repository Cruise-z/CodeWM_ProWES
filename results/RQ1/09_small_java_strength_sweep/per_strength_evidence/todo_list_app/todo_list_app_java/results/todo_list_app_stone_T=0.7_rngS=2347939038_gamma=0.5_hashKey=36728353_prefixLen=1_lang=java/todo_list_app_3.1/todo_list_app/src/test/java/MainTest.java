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
        int id = api.create("Task C", 4, "2023-12-01", "Personal");

        api.edit(id, "Task CCC", 5, "2023-12-31", "updated");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> task.id == id && task.title.equals("Task CCC") && task.priority == 5 && "2023-12-31".equals(task.dueIso) && "personal,updated".equals(task.tagsCsv)));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task D", 2, "2023-09-15", "Cleanup");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().noneMatch(task -> task.id == id));
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Task E", 3, "2023-07-20", "Meeting");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> task.id == id && task.completed));
    }

    @Test
    public void testFilterTasksByCompleted() {
        int id1 = api.create("Task F1", 3, "2023-07-20", "Meeting");
        int id2 = api.create("Task F2", 3, "2023-07-21", "Meeting");
        api.setCompleted(id2, true);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, pendingTasks.size());
        assertTrue(pendingTasks.stream().anyMatch(task -> task.id == id1));
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.stream().anyMatch(task -> task.id == id2));
    }

    @Test
    public void testFilterTasksByTag() {
        int id1 = api.create("Task G1", 3, "2023-07-20", "Meeting");
        int id2 = api.create("Task G2", 3, "2023-07-21", "Meeting", "Home");
        int id3 = api.create("Task G3", 3, "2023-07-22", "Home");

        List<Main.TaskView> tasksWithMeeting = api.list(null, null, null, "meeting", null, null, null);
        List<Main.TaskView> tasksWithHome = api.list(null, null, null, "home", null, null, null);

        assertEquals(2, tasksWithMeeting.size());
        assertTrue(tasksWithMeeting.stream().anyMatch(task -> task.id == id1));
        assertTrue(tasksWithMeeting.stream().anyMatch(task -> task.id == id2));

        assertEquals(2, tasksWithHome.size());
        assertTrue(tasksWithHome.stream().anyMatch(task -> task.id == id2));
        assertTrue(tasksWithHome.stream().anyMatch(task -> task.id == id3));
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("Task H1", 3, "2023-07-20", "Meeting");
        api.create("Task H2", 5, "2023-07-21", "Meeting");
        api.create("Task H3", 1, "2023-07-22", "Home");

        List<Main.TaskView> tasksWithPriority3to5 = api.list(null, 3, 5, null, null, null, null);
        List<Main.TaskView> tasksWithPriority1To1 = api.list(null, 1, 1, null, null, null, null);

        assertEquals(2, tasksWithPriority3to5.size());
        assertTrue(tasksWithPriority3to5.stream().anyMatch(task -> task.priority >= 3 && task.priority <= 5));

        assertEquals(1, tasksWithPriority1To1.size());
        assertTrue(tasksWithPriority1To1.stream().anyMatch(task -> task.priority == 1));
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task I1", 3, "2023-07-20", "Meeting");
        api.create("Task I2", 5, "2023-07-25", "Meeting");
        api.create("Task I3", 1, "2023-07-30", "Home");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2023-07-25", "2023-07-20", null);

        assertEquals(3, tasksBetweenDates.size());

        List<Main.TaskView> tasksOnOrAfterDate = api.list(null, null, null, null, null, "2023-07-25", null);
        assertEquals(2, tasksOnOrAfterDate.size());

        List<Main.TaskView> tasksOnOrBeforeDate = api.list(null, null, null, null, "2023-07-25", null, null);
        assertEquals(3, tasksOnOrBeforeDate.size());

        List<Main.TaskView> tasksExactDate = api.list(null, null, null, null, "2023-07-25", "2023-07-25", null);
        assertEquals(1, tasksExactDate.size());
        assertTrue(tasksExactDate.stream().anyMatch(task -> LocalDate.parse(task.dueIso).isEqual(LocalDate.of(2023, 7, 25))));
    }

    @Test
    public void testDefaultSorting() {
        int id1 = api.create("Task J1", 3, "2023-07-20", "Meeting");
        int id2 = api.create("Task J2", 5, "2023-07-20", "Home");
        int id3 = api.create("Task J3", 3, null, "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertTrue(tasks.get(0).id == id1); // Same due date, higher priority
        assertTrue(tasks.get(1).id == id2); // Same due date, lower priority
        assertTrue(tasks.get(2).id == id3); // No due date, comes last
    }

    @Test
    public void testCustomSorting() {
        int id1 = api.create("Task K1", 3, "2023-07-20", "Meeting");
        int id2 = api.create("Task K2", 5, "2023-07-20", "Home");
        int id3 = api.create("Task K3", 3, null, "Personal");

        List<Main.TaskView> tasksByPriorityAsc = api.list(null, null, null, null, null, null, "priority asc");
        List<Main.TaskView> tasksByTitleDesc = api.list(null, null, null, null, null, null, "title desc");

        assertEquals(3, tasksByPriorityAsc.size());
        assertTrue(tasksByPriorityAsc.get(0).id == id1); // Lower priority
        assertTrue(tasksByPriorityAsc.get(2).id == id2); // Higher priority

        assertEquals(3, tasksByTitleDesc.size());
        assertTrue(tasksByTitleDesc.get(0).id == id2); // Title "Task K2"
        assertTrue(tasksByTitleDesc.get(2).id == id1); // Title "Task K1"
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task L1", 3, "2023-07-20", "Meeting");
        int id2 = api.create("Task L2", 5, "2023-07-20", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task L1|3|2023-07-20|false|meeting\n2|Task L2|5|2023-07-20|false|home", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-07-20", "Meeting"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2023-07-20", "Meeting"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task M", 0, "2023-07-20", "Meeting"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task M", 6, "2023-07-20", "Meeting"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task M", 3, "2023-07-32", "Meeting"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task M", 3, "", "Meeting"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "", 3, "2023-07-20", "Meeting"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task M", 0, "2023-07-20", "Meeting"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task M", 6, "2023-07-20", "Meeting"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task M", 3, "2023-07-32", "Meeting"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task M", 3, "", "Meeting"));
        assertThrows(IllegalArgumentException.class, () -> api.sortSpecComparator("invalid field asc"));
        assertThrows(IllegalArgumentException.class, () -> api.sortSpecComparator("priority unknown"));
    }
}