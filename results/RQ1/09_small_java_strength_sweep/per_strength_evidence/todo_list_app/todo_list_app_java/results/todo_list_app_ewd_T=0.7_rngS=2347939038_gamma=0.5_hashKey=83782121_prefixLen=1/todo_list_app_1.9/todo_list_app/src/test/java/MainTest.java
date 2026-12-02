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
        assertEquals(id1, task1.id);
        assertEquals("Task A", task1.title);
        assertEquals(false, task1.completed);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertEquals("urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.get(1);
        assertEquals(id2, task2.id);
        assertEquals("Task B", task2.title);
        assertEquals(false, task2.completed);
        assertEquals(5, task2.priority);
        assertEquals("", task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditAndDelete() {
        int id = api.create("Task C", 2, "2024-02-15", "Project");

        api.edit(id, "Updated Task C", 4, "2024-02-20", "UpdatedTag");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-20", updatedTask.dueIso);
        assertEquals("updatedtag", updatedTask.tagsCsv);

        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testCompletionAndFilters() {
        int id1 = api.create("Task D", 1, "2024-03-01", "Personal");
        int id2 = api.create("Task E", 5, "2024-03-02", "Work");

        api.setCompleted(id1, true);

        List<Main.TaskView> tasks = api.list(false, 1, 5, "work", null, null, null);

        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(id2, task.id);
        assertEquals(false, task.completed);
    }

    @Test
    public void testSortingAndSummarize() {
        api.create("Task F", 3, "2024-03-10", "Tag1");
        api.create("Task G", 5, "2024-03-10", "Tag2");
        api.create("Task H", 1, null, "Tag3");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);

        assertEquals(
                "3|Task H|1||false|tag3\n" +
                "1|Task F|3|2024-03-10|false|tag1\n" +
                "2|Task G|5|2024-03-10|false|tag2",
                summary
        );
    }

    @Test
    public void testValidation() {
        Exception exception;

        exception = assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-03-10", "Tag1"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task I", 0, "2024-03-10", "Tag1"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task I", 6, "2024-03-10", "Tag1"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task I", 3, "2024-02-30", "Tag1"));
        assertEquals("Invalid date format", exception.getMessage());
    }
}