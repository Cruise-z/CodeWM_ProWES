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
    public void testDeleteTaskValid() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.delete(id);
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompletedTaskValid() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id, true);
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testListTasksFilteredByPriority() {
        api.create("Low Priority", 1, "2024-01-10", "Low");
        api.create("High Priority", 5, "2024-01-10", "High");

        List<Main.TaskView> highPriorityTasks = api.list(false, 4, 6, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        Main.TaskView task = highPriorityTasks.get(0);
        assertEquals(5, task.priority);

        List<Main.TaskView> lowPriorityTasks = api.list(false, 0, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        task = lowPriorityTasks.get(0);
        assertEquals(1, task.priority);
    }

    @Test
    public void testListTasksFilteredByTag() {
        api.create("Work Task", 3, "2024-01-10", "Work", "Urgent");
        api.create("Personal Task", 3, "2024-01-10", "Home");
        
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        Main.TaskView task = workTasks.get(0);
        assertEquals("Work", task.tagsCsv.split(",")[0]);

        List<Main.TaskView> personalTasks = api.list(false, null, null, "home", null, null, null);
        assertEquals(1, personalTasks.size());
        task = personalTasks.get(0);
        assertEquals("home", task.tagsCsv.split(",")[0]);
    }

    @Test
    public void testListTasksFilteredByCompletion() {
        int id1 = api.create("Completed Task", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Pending Task", 3, "2024-01-10", "Home");
        
        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        Main.TaskView task = completedTasks.get(0);
        assertTrue(task.completed);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        task = pendingTasks.get(0);
        assertFalse(task.completed);
    }

    @Test
    public void testListTasksFilteredByDueDate() {
        api.create("Past Task", 3, "2023-12-01", "Work");
        api.create("Current Task", 3, "2024-01-10", "Home");
        api.create("Future Task", 3, "2024-02-01", "Shopping");

        List<Main.TaskView> currentTasks = api.list(false, null, null, null, "2024-01-10", "2024-01-10", null);
        assertEquals(1, currentTasks.size());

        List<Main.TaskView> upcomingTasks = api.list(false, null, null, null, "2024-02-01", null, null);
        assertEquals(2, upcomingTasks.size());

        List<Main.TaskView> pastAndCurrentTasks = api.list(false, null, null, null, "2024-01-10", null, null);
        assertEquals(2, pastAndCurrentTasks.size());

        List<Main.TaskView> pastTasks = api.list(false, null, null, null, null, "2023-12-01", null);
        assertEquals(2, pastTasks.size());

        List<Main.TaskView> futureTasks = api.list(false, null, null, null, null, "2024-02-01", null);
        assertEquals(2, futureTasks.size());

        List<Main.TaskView> allTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());
    }

    @Test
    public void testSortTasksDefaultOrder() {
        api.create("High Priority", 5, "2024-01-10", "High");
        api.create("Low Priority", 1, "2024-01-10", "Low");
        api.create("Medium Priority", 3, "2024-01-10", "Medium");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(5, tasks.get(0).priority); // Highest priority first
        assertEquals(3, tasks.get(1).priority); 
        assertEquals(1, tasks.get(2).priority); // Lowest priority last
    }

    @Test
    public void testSortTasksWithNullDueDate() {
        api.create("No Due Date Task", 3, null, "NoDue");
        api.create("Past Due Task", 3, "2023-01-01", "Past");
        api.create("Future Due Task", 3, "2025-01-01", "Future");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Past", tasks.get(0).tagsCsv.split(",")[0]); // Tasks with due dates come first
        assertEquals("NoDue", tasks.get(1).tagsCsv.split(",")[0]); // Tasks with null due dates come last
        assertEquals("Future", tasks.get(2).tagsCsv.split(",")[0]); // Tasks with due dates come first
    }

    @Test
    public void testSummarizeTasks() {
        int id1 = api.create("Completed Task", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Pending Task", 3, "2024-01-10", "Home");
        
        api.setCompleted(id1, true);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = id2 + "|Pending Task|3|2024-01-10|pending|home";
        assertEquals(expectedSummary, summary);
    }
}