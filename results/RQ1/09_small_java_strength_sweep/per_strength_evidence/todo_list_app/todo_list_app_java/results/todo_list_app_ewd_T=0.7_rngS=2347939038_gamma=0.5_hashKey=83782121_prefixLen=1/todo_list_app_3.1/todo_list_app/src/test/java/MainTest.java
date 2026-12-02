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
    public void testCreateAndList() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        assertEquals(1, task1.id);
        assertEquals("Task A", task1.title);
        assertEquals(false, task1.completed);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertEquals("urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.get(1);
        assertEquals(2, task2.id);
        assertEquals("Task B", task2.title);
        assertEquals(false, task2.completed);
        assertEquals(5, task2.priority);
        assertEquals("", task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditAndDelete() {
        int id = api.create("Task C", 1, "2023-12-25", "Personal");

        api.edit(id, "Updated Task C", 5, "2023-12-31", "Fun");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, updatedTask.id);
        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(false, updatedTask.completed);
        assertEquals(5, updatedTask.priority);
        assertEquals("2023-12-31", updatedTask.dueIso);
        assertEquals("fun,personal", updatedTask.tagsCsv);

        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task D", 2, "2024-02-14", "Love");

        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);

        api.setCompleted(id, true);

        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed);
    }

    @Test
    public void testFiltering() {
        api.create("Task E", 1, "2024-03-15", "Work", "Important");
        api.create("Task F", 5, "2024-03-20", "Home", "Fun");

        List<Main.TaskView> filteredTasks = api.list(false, 1, 5, "Work", "2024-12-31", "2023-12-31", null);

        assertEquals(1, filteredTasks.size());

        Main.TaskView filteredTask = filteredTasks.get(0);

        assertEquals(1, filteredTask.id);
        assertEquals("Task E", filteredTask.title);
    }

    @Test
    public void testSorting() {
        api.create("Task G", 1, "2024-05-15", "Work");
        api.create("Task H", 5, "2024-05-10", "Home");
        api.create("Task I", 1, null, "Personal");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, sortedTasks.size());

        assertEquals(2, sortedTasks.get(0).id); // null dueDate first
        assertEquals(3, sortedTasks.get(1).id); // earlier dueDate
        assertEquals(1, sortedTasks.get(2).id); // later dueDate
    }

    @Test
    public void testSummarize() {
        api.create("Task J", 1, "2024-06-15", "Work");
        api.create("Task K", 5, "2024-06-10", "Home");

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        assertEquals("2|Task K|5|2024-06-10|false|home\n3|Task J|1|2024-06-15|false|work", summary);
    }

    @Test
    public void testValidation() {
        Exception exceptionTitle = assertThrows(IllegalArgumentException.class, () -> api.create("    ", 1, "2024-12-12", "Tag"));
        assertEquals("Title cannot be null or blank.", exceptionTitle.getMessage());

        Exception exceptionPriorityLow = assertThrows(IllegalArgumentException.class, () -> api.create("Task L", 0, "2024-12-12", "Tag"));
        assertEquals("Priority must be between 1 and 5.", exceptionPriorityLow.getMessage());

        Exception exceptionPriorityHigh = assertThrows(IllegalArgumentException.class, () -> api.create("Task L", 6, "2024-12-12", "Tag"));
        assertEquals("Priority must be between 1 and 5.", exceptionPriorityHigh.getMessage());

        Exception exceptionDateFormat = assertThrows(IllegalArgumentException.class, () -> api.create("Task L", 1, "2024-12-12T", "Tag"));
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exceptionDateFormat.getMessage());
    }
}