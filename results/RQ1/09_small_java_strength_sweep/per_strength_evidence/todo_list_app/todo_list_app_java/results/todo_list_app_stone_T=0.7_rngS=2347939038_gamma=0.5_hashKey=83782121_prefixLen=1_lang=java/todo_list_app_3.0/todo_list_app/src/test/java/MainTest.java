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
        assertNull(task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditAndDelete() {
        int id = api.create("Task C", 2, "2023-12-12", "Personal");

        api.edit(id, "Updated Task C", 1, "2023-12-13", "UpdatedTag");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, updatedTask.priority);
        assertEquals("2023-12-13", updatedTask.dueIso);
        assertEquals("updatedtag", updatedTask.tagsCsv);

        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompletedAndFiltering() {
        int id1 = api.create("Task D", 1, "2023-12-25", "Christmas");
        int id2 = api.create("Task E", 5, "2023-12-26", "NewYear");
        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, completedTasks.get(0).id);

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(5, highPriorityTasks.get(0).priority);

        List<Main.TaskView> taggedTasks = api.list(null, null, null, "christmas", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals(1, taggedTasks.get(0).id);
    }

    @Test
    public void testSortingAndSummarize() {
        int id1 = api.create("Task F", 1, "2023-12-25", "Work");
        int id2 = api.create("Task G", 5, "2023-12-25", "Home");
        int id3 = api.create("Task H", 3, null, "Personal");

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        assertEquals(String.join("\n",
                "1|Task F|1|2023-12-25|false|work",
                "2|Task G|5|2023-12-25|false|home",
                "3|Task H|3|null|false|personal"
        ), summary);
    }

    @Test
    public void testValidation() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 1, "2023-12-25");
        });
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task I", 0, "2023-12-25");
        });
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task I", 6, "2023-12-25");
        });
        assertEquals("Priority must be between 1 and 5", exception3.getMessage());

        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task I", 1, "2023-12-25-invalid");
        });
        assertTrue(exception4.getMessage().startsWith("Invalid date format"));
    }
}