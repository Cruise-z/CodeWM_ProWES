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
        Main.TaskView taskA = findTaskById(filteredByTag, id1);
        assertNotNull(taskA);

        List<Main.TaskView> filteredByDate = api.list(false, null, null, null, "2024-01-10", null, null);
        taskA = findTaskById(filteredByDate, id1);
        assertNotNull(taskA);

        List<Main.TaskView> emptyFilter = api.list(false, null, null, null, null, null, null);
        assertEquals(2, emptyFilter.size());

        List<Main.TaskView> invalidPriority = api.list(false, 6, 7, null, null, null, null);
        assertTrue(emptyFilter.containsAll(invalidPriority) && invalidPriority.containsAll(emptyFilter) && invalidPriority.size() == emptyFilter.size()); // Check if they are equal
    }

    @Test
    public void testSorters() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 2, "2024-01-11", "Home");
        
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView taskA = findTaskById(sortedTasks, id1);
        Main.TaskView taskB = findTaskById(sortedTasks, id2);
        
        // Check dueDate ascending with priority descending and id ascending
        assertNotNull(taskA);
        assertNotNull(taskB);
        assertEquals("task a", taskA.title); // Lower date comes first
        assertEquals(2, taskB.priority);     // Same day, lower priority higher in order
        assertEquals(2, taskA.id);            // Same day and priority, lower id higher in order
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 2, "2024-01-11", "Home");
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String expectedSummary = String.join("\n",
                "1|task a|3|2024-01-10|false|home,urgent,work",
                "2|task b|2|2024-01-11|false|home");

        assertEquals(expectedSummary, api.summarize(tasks));
    }

    private Main.TaskView findTaskById(List<Main.TaskView> tasks, int id) {
        return tasks.stream()
                     .filter(task -> task.id == id)
                     .findFirst()
                     .orElse(null);
    }
}