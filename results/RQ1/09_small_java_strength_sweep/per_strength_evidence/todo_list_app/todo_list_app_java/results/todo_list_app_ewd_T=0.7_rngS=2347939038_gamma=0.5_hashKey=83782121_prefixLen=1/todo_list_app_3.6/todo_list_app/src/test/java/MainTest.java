import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.Repository repository = new Main.InMemoryRepository(new Main.IdGenerator());
        Main.Validator validator = new Main.Validator();
        Main.Filters filters = new Main.Filters();
        Main.Sorters sorters = new Main.Sorters();
        api = new Main.API(repository, validator, filters, sorters);

        // Reset state before each test
        api.reset();
    }

    @Test
    public void testCreateAndList() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(false, taskA.completed);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(false, taskB.completed);
        assertEquals(5, taskB.priority);
        assertEquals("", taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testEditAndDelete() {
        int id1 = api.create("Task C", 2, "2023-12-25", "Christmas");

        api.edit(id1, "Updated Task C", 1, null, "Personal");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, updatedTask.id);
        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(1, updatedTask.priority);
        assertEquals("", updatedTask.dueIso);
        assertEquals("christmas,personal", updatedTask.tagsCsv);

        api.delete(id1);

        assertEquals(0, api.list(null, null, null, null, null, null, null).size());
    }

    @Test
    public void testSetCompletedAndFiltering() {
        int id1 = api.create("Task D", 4, "2023-11-11", "Shopping");
        int id2 = api.create("Task E", 5, "2023-11-12", "Travel");
        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());

        Main.TaskView completedTask = completedTasks.get(0);

        assertEquals(1, completedTask.id);
        assertEquals(true, completedTask.completed);

        List<Main.TaskView> tasksWithTagShopping = api.list(null, null, null, "shopping", null, null, null);

        assertEquals(1, tasksWithTagShopping.size());

        Main.TaskView shoppingTask = tasksWithTagShopping.get(0);

        assertEquals(1, shoppingTask.id);

        List<Main.TaskView> tasksInPriorityRange = api.list(null, 1, 3, null, null, null, null);

        assertEquals(1, tasksInPriorityRange.size());

        Main.TaskView priorityTask = tasksInPriorityRange.get(0);

        assertEquals(1, priorityTask.id);

        LocalDate dueDateAfter = LocalDate.parse("2023-11-11");
        LocalDate dueDateBefore = LocalDate.parse("2023-11-12");

        List<Main.TaskView> tasksInDueBounds = api.list(null, null, null, null, dueDateAfter, dueDateBefore, null);

        assertEquals(2, tasksInDueBounds.size());

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        assertEquals("1|Updated Task C|1||false|personal,shopping\n2|Task E|5|2023-11-12|false|travel", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception;

        exception = assertThrows(IllegalArgumentException.class, () -> api.create(null, 1, "2023-12-25"));
        assertEquals("Title cannot be null", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("    ", 1, "2023-12-25"));
        assertEquals("Title cannot be blank after trimming", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task G", 0, "2023-12-25"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task G", 6, "2023-12-25"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task G", 1, "25-Dec-2023"));
        assertEquals("Invalid due date format. Expected ISO yyyy-MM-dd", exception.getMessage());
    }
}