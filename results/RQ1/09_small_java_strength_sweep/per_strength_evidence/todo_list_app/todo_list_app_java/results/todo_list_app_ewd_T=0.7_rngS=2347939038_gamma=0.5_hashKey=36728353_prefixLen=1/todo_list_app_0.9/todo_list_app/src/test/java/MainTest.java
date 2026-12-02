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

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
        assertEquals(id2, completeTasks.get(0).id);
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

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(id2, highPriorityTasks.get(0).id);

        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals(id3, lowPriorityTasks.get(0).id);

        List<Main.TaskView> mediumPriorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, mediumPriorityTasks.size());
        assertEquals(id1, mediumPriorityTasks.get(0).id);

        List<Main.TaskView> allTasks = api.list(null, 1, 5, null, null, null, null);
        assertEquals(3, allTasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, "2024-01-15", "Home");
        int id3 = api.create("Task C", 1, "2024-01-12", "Personal");

        List<Main.TaskView> tasksBefore = api.list(null, null, null, null, "2024-01-11", null, null);
        assertEquals(2, tasksBefore.size());
        assertTrue(tasksBefore.stream().anyMatch(task -> task.id == id1));
        assertTrue(tasksBefore.stream().anyMatch(task -> task.id == id3));

        List<Main.TaskView> tasksAfter = api.list(null, null, null, null, null, "2024-01-12", null);
        assertEquals(2, tasksAfter.size());
        assertTrue(tasksAfter.stream().anyMatch(task -> task.id == id2));
        assertTrue(tasksAfter.stream().anyMatch(task -> task.id == id3));

        List<Main.TaskView> tasksInRange = api.list(null, null, null, null, "2024-01-14", "2024-01-13", null);
        assertEquals(0, tasksInRange.size());

        List<Main.TaskView> tasksOnExactDate = api.list(null, null, null, null, "2024-01-15", "2024-01-15", null);
        assertEquals(1, tasksOnExactDate.size());
        assertEquals(id2, tasksOnExactDate.get(0).id);
    }

    @Test
    void testSorting() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 3, "2024-01-12", "Personal");
        int id4 = api.create("Task D", 3, "2024-01-10", "Leisure");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals(id1, tasks.get(0).id); // dueDate 2024-01-10, priority 3
        assertEquals(id4, tasks.get(1).id); // dueDate 2024-01-10, priority 3
        assertEquals(id3, tasks.get(2).id); // dueDate 2024-01-12, priority 3
        assertEquals(id2, tasks.get(3).id); // dueDate null, priority 5
    }

    @Test
    void testSummarize() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Task A|3|2024-01-10|false|urgent,work",
                "2|Task B|5|null|false|home"
        );
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work", "Urgent"));

        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "", 3, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 0, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 6, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 3, "invalid-date", "Work", "Urgent"));
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed");
        }
    }
}