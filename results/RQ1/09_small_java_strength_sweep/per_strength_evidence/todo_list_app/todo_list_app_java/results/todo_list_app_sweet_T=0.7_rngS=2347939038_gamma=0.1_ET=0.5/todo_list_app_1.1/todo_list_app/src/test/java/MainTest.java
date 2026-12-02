import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateAndRetrieveTask() {
        int id = api.create("Buy groceries", 3, "2023-12-31", "shopping", "essential");
        assertNotNull(api.findById(id));
        assertEquals("Buy groceries", api.findById(id).get().getTitle());
    }

    @Test
    public void testEditTask() {
        int id = api.create("Write report", 2, "2023-11-15", "work");
        api.edit(id, "Update report", 1, "2023-11-15", "work", "urgent");
        Main.Task updatedTask = api.findById(id).get();
        assertEquals("Update report", updatedTask.getTitle());
        assertEquals(1, updatedTask.getPriority());
        assertTrue(updatedTask.getTags().contains("urgent"));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Clean house", 4, "2023-12-10", "home");
        api.delete(id);
        assertFalse(api.findById(id).isPresent());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Read book", 5, null, "leisure");
        api.setCompleted(id, true);
        assertTrue(api.findById(id).get().isCompleted());
    }

    @Test
    public void testFilterTasksByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "home");
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, incompleteTasks.size());
        assertEquals(1, completeTasks.size());
        assertEquals(id1, incompleteTasks.get(0).id);
        assertEquals(id2, completeTasks.get(0).id);
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);

        assertEquals(1, workTasks.size());
        assertEquals("Work", workTasks.get(0).tagsCsv);
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");

        List<Main.TaskView> priorityTasks = api.list(null, 3, 4, null, null, null, null);

        assertEquals(1, priorityTasks.size());
        assertEquals(3, priorityTasks.get(0).priority);
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-15", "home");

        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-15", "2024-01-10", null);

        assertEquals(2, dueTasks.size());
    }

    @Test
    public void testSortTasksDefaultOrder() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 2, "2024-01-09", "leisure");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("Task C", tasks.get(0).title);
        assertEquals("Task A", tasks.get(1).title);
        assertEquals("Task B", tasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task A|3|2024-01-10|pending|urgent,work\n2|Task B|5||pending|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());
    }

    private Optional<Main.Task> findById(int id) {
        return api.repository.findById(id);
    }
}