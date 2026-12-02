import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateTask() {
        int id1 = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        int id2 = Main.API.create("Task 2", 5, null, "home");

        assertEquals(1, id1);
        assertEquals(2, id2);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        Main.TaskView task2 = tasks.get(1);

        assertEquals(1, task1.id);
        assertEquals("Task 1", task1.title);
        assertEquals(false, task1.completed);
        assertEquals(3, task1.priority);
        assertEquals("2023-12-01", task1.dueIso);
        assertEquals("home,urgent,work", task1.tagsCsv);

        assertEquals(2, task2.id);
        assertEquals("Task 2", task2.title);
        assertEquals(false, task2.completed);
        assertEquals(5, task2.priority);
        assertNull(task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Task 3", 4, "2023-12-02", "meeting");
        Main.API.edit(id, "Updated Task 3", 3, "2023-12-03", "updated-tag");

        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, task.id);
        assertEquals("Updated Task 3", task.title);
        assertEquals(false, task.completed);
        assertEquals(3, task.priority);
        assertEquals("2023-12-03", task.dueIso);
        assertEquals("meeting,updated-tag", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Task 4", 2, "2023-12-04", "cleanup");
        Main.API.delete(id);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Task 5", 3, "2023-12-05", "shopping");
        Main.API.setCompleted(id, true);

        Main.TaskView task = Main.API.list(true, null, null, null, null, null, null).get(0);

        assertEquals(1, task.id);
        assertEquals("Task 5", task.title);
        assertEquals(true, task.completed);
        assertEquals(3, task.priority);
        assertEquals("2023-12-05", task.dueIso);
        assertEquals("shopping", task.tagsCsv);
    }

    @Test
    public void testFilterByCompleted() {
        Main.API.create("Task 6", 3, "2023-12-06", "work");
        Main.API.create("Task 7", 4, "2023-12-07", "home");
        Main.API.setCompleted(1, true);

        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = Main.API.list(false, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());

        Main.TaskView completedTask = completedTasks.get(0);
        Main.TaskView pendingTask = pendingTasks.get(0);

        assertEquals(1, completedTask.id);
        assertEquals(true, completedTask.completed);

        assertEquals(2, pendingTask.id);
        assertEquals(false, pendingTask.completed);
    }

    @Test
    public void testFilterByTag() {
        Main.API.create("Task 8", 3, "2023-12-08", "work");
        Main.API.create("Task 9", 4, "2023-12-09", "home");

        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);

        assertEquals(1, workTasks.size());
        Main.TaskView workTask = workTasks.get(0);
        assertEquals("Task 8", workTask.title);
    }

    @Test
    public void testFilterByPriorityRange() {
        Main.API.create("Task 10", 3, "2023-12-10", "work");
        Main.API.create("Task 11", 4, "2023-12-11", "home");

        List<Main.TaskView> highPriorityTasks = Main.API.list(null, 3, 5, null, null, null, null);

        assertEquals(2, highPriorityTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        Main.API.create("Task 12", 3, "2023-12-12", "work");
        Main.API.create("Task 13", 4, "2023-12-13", "home");

        List<Main.TaskView> tasksInRange = Main.API.list(null, null, null, null, "2023-12-13", "2023-12-12", null);

        assertEquals(2, tasksInRange.size());
    }

    @Test
    public void testSortTasks() {
        Main.API.create("Task 14", 3, "2023-12-15", "work");
        Main.API.create("Task 15", 4, "2023-12-15", "home");
        Main.API.create("Task 16", 3, "2023-12-14", "personal");
        Main.API.create("Task 17", 4, null, "errands");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(4, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        Main.TaskView task2 = tasks.get(1);
        Main.TaskView task3 = tasks.get(2);
        Main.TaskView task4 = tasks.get(3);

        assertEquals("2023-12-14", task1.dueIso);
        assertEquals("2023-12-15", task2.dueIso);
        assertEquals("2023-12-15", task3.dueIso);
        assertNull(task4.dueIso);

        assertEquals(1, task1.id);
        assertEquals(3, task2.id);
        assertEquals(2, task3.id);
        assertEquals(4, task4.id);
    }

    @Test
    public void testSummarizeTasks() {
        Main.API.create("Task 18", 3, "2023-12-16", "work");
        Main.API.create("Task 19", 4, "2023-12-17", "home");
        Main.API.setCompleted(1, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task 18|3|2023-12-16|false|work\n" +
                                 "2|Task 19|4|2023-12-17|false|home\n" +
                                 "3|Task 19|4|2023-12-17|true|home";

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2023-12-01", "work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 20", 0, "2023-12-01", "work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 21", 6, "2023-12-01", "work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 22", 3, "invalid-date", "work");
        });
    }
}