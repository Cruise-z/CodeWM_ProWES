import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Bootstrap the application
        api = new Main.API();
        api.reset(); // Reset state before each test
    }

    @Test
    public void testCreateTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = findTaskById(tasks, id1);
        assertNotNull(taskA);
        assertEquals("task a", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("home,urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = findTaskById(tasks, id2);
        assertNotNull(taskB);
        assertEquals("task b", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        
        api.edit(id, "Updated Task A", 2, "2024-01-11", "UpdatedTag");
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView taskA = findTaskById(tasks, id);
        assertNotNull(taskA);
        assertEquals("updated task a", taskA.title);
        assertEquals(2, taskA.priority);
        assertEquals("2024-01-11", taskA.dueIso);
        assertEquals("updatedtag,work", taskA.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        
        api.delete(id);
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView taskA = findTaskById(tasks, id);
        assertNull(taskA);
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        
        api.setCompleted(id, true);
        
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        Main.TaskView taskA = findTaskById(completedTasks, id);
        assertNotNull(taskA);
        assertTrue(taskA.completed);
    }

    @Test
    public void testFilters() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 2, "2024-01-11", "Home");
        
        List<Main.TaskView> filteredByPriority = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, filteredByPriority.size());

        List<Main.TaskView> filteredByTag = api.list(false, null, null, "Work", null, null, null);
        assertEquals(1, filteredByTag.size());
        Main.TaskView taskA = filteredByTag.get(0);
        assertNotNull(taskA);
        assertEquals(3, taskA.priority);

        List<Main.TaskView> filteredByDueDate = api.list(false, null, null, null, "2024-01-10", null, null);
        assertEquals(2, filteredByDueDate.size());

        List<Main.TaskView> filteredByCompletion = api.list(false, null, null, null, null, null, null);
        api.setCompleted(id1, true);
        List<Main.TaskView> activeTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, activeTasks.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        Main.TaskView completedTaskA = findTaskById(completedTasks, id1);
        assertNotNull(completedTaskA);
        assertTrue(completedTaskA.completed);
    }

    @Test
    public void testSorters() {
        int id1 = api.create("Task C", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task A", 2, "2024-01-11", "Home");
        int id3 = api.create("Task B", 2, "2024-01-11", "Home");
        
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());

        Main.TaskView taskA = findTaskById(sortedTasks, id2);
        Main.TaskView taskB = findTaskById(sortedTasks, id3);

        assertNotNull(taskA);
        assertNotNull(taskB);

        // Verify order: Task A (id=2), Task B (id=3), Task C (id=1)
        // Order by dueDate (asc), priority (desc), id (asc)
        assertEquals("task a", sortedTasks.get(0).title);
        assertEquals("task b", sortedTasks.get(1).title);
        assertEquals("task c", sortedTasks.get(2).title);
    }

    @Test
    public void testSummarization() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 2, "2024-01-11", "Home");
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        
        assertEquals(String.format("%d|task a|3|2024-01-10|false|home,urgent,work\n" +
                                   "%d|task b|2|2024-01-11|false|home", id1, id2), summary);
    }

    @Test
    public void testInvalidInput() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", e.getMessage());

        Exception e2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", e2.getMessage());

        Exception e3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "Invalid Date", "Work");
        });
        assertEquals("Date must be in ISO format (yyyy-MM-dd)", e3.getMessage());

        Exception e4 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "", null, ""); // Invalid empty tags
        });
        // No exception thrown for empty tags, but check if they are handled properly
        int id = api.create("Valid Title 2", 3, "2024-01-10", "");
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView task = findTaskById(tasks, id);
        assertNotNull(task);
        assertEquals("", task.tagsCsv);
    }

    private Main.TaskView findTaskById(List<Main.TaskView> tasks, int id) {
        return tasks.stream()
                   .filter(task -> task.id == id)
                   .findFirst()
                   .orElse(null);
    }
}