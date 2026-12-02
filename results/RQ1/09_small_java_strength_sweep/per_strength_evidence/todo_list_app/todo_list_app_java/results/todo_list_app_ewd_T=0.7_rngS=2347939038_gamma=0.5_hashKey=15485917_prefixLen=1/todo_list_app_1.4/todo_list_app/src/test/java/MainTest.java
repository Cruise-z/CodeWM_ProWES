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
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        assertNotNull(id);
        assertEquals(1, id);

        id = Main.API.create("Task 2", 5, null, "home");
        assertNotNull(id);
        assertEquals(2, id);
    }

    @Test
    public void testCreateInvalidTask() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2023-12-01", "work");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 3", 6, "2023-12-01", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 4", 3, "invalid-date", "work");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");

        Main.API.edit(id, "Updated Task 1", 4, "2023-12-02", "home");
        Main.TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task 1", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-12-02", taskView.dueIso);
        assertEquals("home", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");

        Main.API.delete(id);
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");

        Main.API.setCompleted(id, true);
        Main.TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        Main.API.create("Task 2", 5, null, "home");
        Main.API.setCompleted(2, true);

        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(1, pendingTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        Main.API.create("Task 2", 5, null, "home");

        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(1, workTasks.get(0).id);

        List<Main.TaskView> homeTasks = Main.API.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(2, homeTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        Main.API.create("Task 2", 5, null, "home");

        List<Main.TaskView> priority3to5Tasks = Main.API.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3to5Tasks.size());

        List<Main.TaskView> priority5Tasks = Main.API.list(null, 5, 5, null, null, null, null);
        assertEquals(1, priority5Tasks.size());
        assertEquals(2, priority5Tasks.get(0).id);
    }

    @Test
    public void testFilterByDueBounds() {
        Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        Main.API.create("Task 2", 5, "2023-12-02", "home");

        List<Main.TaskView> tasksBeforeDec02 = Main.API.list(null, null, null, null, "2023-12-02", null, null);
        assertEquals(2, tasksBeforeDec02.size());

        List<Main.TaskView> tasksAfterDec01 = Main.API.list(null, null, null, null, null, "2023-12-01", null);
        assertEquals(2, tasksAfterDec01.size());

        List<Main.TaskView> tasksBetweenDec01AndDec02 = Main.API.list(null, null, null, null, "2023-12-02", "2023-12-01", null);
        assertEquals(2, tasksBetweenDec01AndDec02.size());
    }

    @Test
    public void testSorting() {
        Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        Main.API.create("Task 2", 5, null, "home");
        Main.API.create("Task 3", 3, "2023-12-01", "personal");
        Main.API.create("Task 4", 4, "2023-12-02", "work");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals(2, tasks.get(0).id);  // Null due date comes first
        assertEquals(1, tasks.get(1).id);  // Same due date, higher priority
        assertEquals(3, tasks.get(2).id);  // Same due date and priority, lower id
        assertEquals(4, tasks.get(3).id);  // Latest due date
    }

    @Test
    public void testSummarize() {
        Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        Main.API.create("Task 2", 5, null, "home");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        assertEquals("2|Task 2|5||false|home\n1|Task 1|3|2023-12-01|false|work,urgent", summary);
    }
}