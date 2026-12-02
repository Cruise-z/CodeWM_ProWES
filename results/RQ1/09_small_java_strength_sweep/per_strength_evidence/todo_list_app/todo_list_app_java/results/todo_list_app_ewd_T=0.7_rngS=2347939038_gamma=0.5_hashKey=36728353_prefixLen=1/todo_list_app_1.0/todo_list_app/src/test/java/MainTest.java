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
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateAndListTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(id1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals(false, taskA.completed);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals(id2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertEquals(null, taskB.dueIso);
        assertEquals(false, taskB.completed);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task A", 4, "2024-01-15", "Personal", "Important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(id, task.id);
        assertEquals("Updated Task A", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-01-15", task.dueIso);
        assertEquals(false, task.completed);
        assertEquals("important,personal", task.tagsCsv);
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

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(id, task.id);
        assertEquals("Task A", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals(true, task.completed);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    void testFilterByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id1, incompleteTasks.get(0).id);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).id);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "Home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(id2, homeTasks.get(0).id);

        List<Main.TaskView> nonExistentTasks = api.list(null, null, null, "NonExistent", null, null, null);
        assertEquals(0, nonExistentTasks.size());
    }

    @Test
    void testFilterByPriorityRange() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 1, "2024-01-12", "Personal");

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, null, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());
        assertEquals(Arrays.asList(id1, id2), highPriorityTasks.stream().map(task -> task.id).collect(Collectors.toList()));

        List<Main.TaskView> lowPriorityTasks = api.list(null, null, 2, null, null, null, null);
        assertEquals(2, lowPriorityTasks.size());
        assertEquals(Arrays.asList(id3, id1), lowPriorityTasks.stream().map(task -> task.id).collect(Collectors.toList()));

        List<Main.TaskView> midPriorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, midPriorityTasks.size());
        assertEquals(id1, midPriorityTasks.get(0).id);
    }

    @Test
    void testFilterByDueBounds() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, "2024-01-12", "Home");
        int id3 = api.create("Task C", 1, null, "Personal");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2024-01-12", "2024-01-10", null);
        assertEquals(3, tasksBetweenDates.size());

        List<Main.TaskView> tasksBeforeDate = api.list(null, null, null, null, "2024-01-11", null, null);
        assertEquals(2, tasksBeforeDate.size());
        assertEquals(Arrays.asList(id1, id2), tasksBeforeDate.stream().map(task -> task.id).collect(Collectors.toList()));

        List<Main.TaskView> tasksAfterDate = api.list(null, null, null, null, null, "2024-01-11", null);
        assertEquals(1, tasksAfterDate.size());
        assertEquals(id2, tasksAfterDate.get(0).id);
    }

    @Test
    void testSummarize() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.format("%d|Task A|3|2024-01-10|false|urgent,work%n%d|Task B|5||false|home", id1, id2);
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work"));

        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 3, "invalid-date", "Work"));
    }
}