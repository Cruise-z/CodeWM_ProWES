import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateTaskValid() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Test Task", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    public void testCreateTaskInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testCreateTaskInvalidTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testCreateTaskInvalidDate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Due date must be in ISO format (yyyy-MM-dd)", exception.getMessage());
    }

    @Test
    public void testEditTaskValid() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task", 5, "2024-02-10", "Home", "Important");
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView task = tasks.get(0);
        assertEquals(5, task.priority);
        assertEquals("2024-02-10", task.dueIso);
        assertEquals("home,important", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.delete(id);
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id, true);
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Test Task 1", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Test Task 2", 2, "2024-01-11", "Home", "Normal");
        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        Main.TaskView task1 = completedTasks.get(0);
        assertEquals(id1, task1.id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        Main.TaskView task2 = pendingTasks.get(0);
        assertEquals(id2, task2.id);
    }

    @Test
    public void testFilterByTag() {
        api.create("Test Task 1", 3, "2024-01-10", "Work", "Urgent");
        api.create("Test Task 2", 2, "2024-01-11", "Home", "Normal");

        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> normalTasks = api.list(false, null, null, "Normal", null, null, null);
        assertEquals(1, normalTasks.size());

        List<Main.TaskView> emptyList = api.list(false, null, null, "Missing", null, null, null);
        assertTrue(emptyList.isEmpty());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Test Task 1", 3, "2024-01-10", "Work", "Urgent");
        api.create("Test Task 2", 2, "2024-01-11", "Home", "Normal");
        api.create("Test Task 3", 5, "2024-01-12", "Project", "High");

        List<Main.TaskView> priorityRange = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityRange.size());

        List<Main.TaskView> emptyList = api.list(false, 6, 7, null, null, null, null);
        assertTrue(emptyList.isEmpty());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Test Task 1", 3, "2024-01-10", "Work", "Urgent");
        api.create("Test Task 2", 2, "2024-01-11", "Home", "Normal");
        api.create("Test Task 3", 5, "2024-01-12", "Project", "High");

        List<Main.TaskView> dueBounds = api.list(false, null, null, null, "2024-01-11", "2024-01-11", null);
        assertEquals(1, dueBounds.size());

        List<Main.TaskView> emptyList = api.list(false, null, null, null, "2023-12-31", "2023-12-31", null);
        assertTrue(emptyList.isEmpty());
    }

    @Test
    public void testSortTasksDefaultOrder() {
        api.create("Test Task 3", 3, "2024-01-10", "Work", "Urgent");
        api.create("Test Task 2", 2, "2024-01-10", "Home", "Normal");
        api.create("Test Task 1", 2, null, "Project", "High");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        // Verify the order: 2 (null dueDate), 2 (same dueDate, lower priority), 3 (same dueDate, higher priority)
        Main.TaskView task1 = tasks.get(0);
        Main.TaskView task2 = tasks.get(1);
        Main.TaskView task3 = tasks.get(2);

        assertNull(task1.dueIso);
        assertNotNull(task2.dueIso);
        assertNotNull(task3.dueIso);
        assertEquals(2, task2.priority);
        assertEquals(3, task3.priority);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Test Task 3", 3, "2024-01-10", "Work", "Urgent");
        api.create("Test Task 2", 2, "2024-01-11", "Home", "Normal");
        api.create("Test Task 1", 2, null, "Project", "High");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = 
                "1|Test Task 3|3|2024-01-10|pending|high,urgent,work\n" +
                "2|Test Task 2|2|2024-01-11|pending|home,normal\n" +
                "3|Test Task 1|2||pending|high,project";

        assertEquals(expectedSummary, summary);
    }
}