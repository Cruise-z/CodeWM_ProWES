import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateValidTask() {
        int id = Main.API.create("Task 1", 3, "2024-01-01", "work", "urgent");
        assertEquals(1, id);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Task 1", taskView.title);
        assertFalse(taskView.completed);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-01", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testCreateInvalidTaskWithEmptyTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-01", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testCreateInvalidTaskWithInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 1", 6, "2024-01-01", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Task 1", 3, "2024-01-01", "work");
        Main.API.edit(id, "Updated Task", 4, "2024-02-01", "home");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Updated Task", taskView.title);
        assertFalse(taskView.completed);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-01", taskView.dueIso);
        assertEquals("home", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Task 1", 3, "2024-01-01", "work");
        Main.API.delete(id);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Task 1", 3, "2024-01-01", "work");
        Main.API.setCompleted(id, true);

        List<Main.TaskView> tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListTasksByCompleted() {
        Main.API.create("Task 1", 3, "2024-01-01", "work");
        int id2 = Main.API.create("Task 2", 5, null, "home");
        Main.API.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        List<Main.TaskView> completeTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
    }

    @Test
    public void testListTasksByTag() {
        Main.API.create("Task 1", 3, "2024-01-01", "work");
        Main.API.create("Task 2", 5, null, "home");

        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> homeTasks = Main.API.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());

        List<Main.TaskView> nonExistentTagTasks = Main.API.list(null, null, null, "nonexistent", null, null, null);
        assertEquals(0, nonExistentTagTasks.size());
    }

    @Test
    public void testListTasksByPriorityRange() {
        Main.API.create("Task 1", 3, "2024-01-01", "work");
        Main.API.create("Task 2", 5, null, "home");

        List<Main.TaskView> highPriorityTasks = Main.API.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());

        List<Main.TaskView> allTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, allTasks.size());
    }

    @Test
    public void testListTasksByDueBounds() {
        Main.API.create("Task 1", 3, "2024-01-01", "work");
        Main.API.create("Task 2", 5, "2024-02-01", "home");

        List<Main.TaskView> tasksBeforeFeb1 = Main.API.list(null, null, null, null, "2024-01-31", null, null);
        assertEquals(1, tasksBeforeFeb1.size());

        List<Main.TaskView> tasksAfterJan1 = Main.API.list(null, null, null, null, null, "2024-01-02", null);
        assertEquals(1, tasksAfterJan1.size());

        List<Main.TaskView> tasksBetweenDates = Main.API.list(null, null, null, null, "2024-02-01", "2024-02-01", null);
        assertEquals(1, tasksBetweenDates.size());
    }

    @Test
    public void testListTasksSorted() {
        Main.API.create("Task 1", 3, null, "work");
        Main.API.create("Task 2", 5, "2024-02-01", "home");
        Main.API.create("Task 3", 2, "2024-02-01", "personal");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(1, tasks.get(0).id);  // Due date is null, should be first
        assertEquals(3, tasks.get(1).id);  // Higher priority, same due date
        assertEquals(2, tasks.get(2).id);  // Lower priority, same due date
    }

    @Test
    public void testSummarizeTasks() {
        Main.API.create("Task 1", 3, "2024-01-01", "work");
        Main.API.create("Task 2", 5, null, "home");
        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task 1|3|2024-01-01||work\n2|Task 2|5||done|home";
        assertEquals(expectedSummary, summary);
    }
}