import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateEditDelete() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        api.edit(taskId1, "Updated Task A", 4, "2024-01-15", "Work", "Important");
        Main.TaskView taskView1 = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", taskView1.getTitle());
        assertEquals(4, taskView1.getPriority());
        assertEquals("2024-01-15", taskView1.getDueIso());
        assertEquals("important,work", taskView1.getTagsCsv());

        api.delete(taskId2);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).getTitle());
    }

    @Test
    void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        int taskId = api.create("Task E", 3, "2024-01-10", "   ", "Invalid Tag");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("invalid tag", taskView.getTagsCsv());
    }

    @Test
    void testCompletionAndFilters() {
        api.create("Task F", 3, "2024-01-10", "Work");
        api.create("Task G", 5, "2024-01-11", "Home");
        api.create("Task H", 4, null, "Work");

        api.setCompleted(2, true);

        List<Main.TaskView> tasksByTag = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasksByTag.size());

        List<Main.TaskView> tasksByPriority = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, tasksByPriority.size());

        List<Main.TaskView> tasksByDate = api.list(null, null, null, null, "2024-01-10", "2024-01-11", null);
        assertEquals(2, tasksByDate.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());
    }

    @Test
    void testSorting() {
        api.create("Task I", 3, "2024-01-10", "Work");
        api.create("Task J", 5, null, "Home");
        api.create("Task K", 4, "2024-01-09", "Work");
        api.create("Task L", 3, "2024-01-10", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("K", tasks.get(0).getTitle()); // dueDate: 2024-01-09
        assertEquals("I", tasks.get(1).getTitle()); // dueDate: 2024-01-10, priority: 3
        assertEquals("L", tasks.get(2).getTitle()); // dueDate: 2024-01-10, priority: 3
        assertEquals("J", tasks.get(3).getTitle()); // dueDate: null, priority: 5
    }

    @Test
    void testSummarize() {
        api.create("Task M", 3, "2024-01-10", "Work");
        api.create("Task N", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task M|false|2024-01-10|false|work\n2|Task N|false||false|home", summary);
    }
}