import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Ensure the main method is called to bootstrap
        api = new Main.API();
        api.reset(); // Reset the repository and id generator for each test
    }

    @Test
    public void testCreateValidTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Task A", taskView.title);
        assertEquals(false, taskView.completed);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testCreateInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task B", 6, null, "Home");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testCreateInvalidTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 3, null, "Home");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task C", 4, "2024-02-01", "Personal");
        api.edit(taskId, "Updated Task C", 5, "2024-02-02", "Updated", "Important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Updated Task C", taskView.title);
        assertEquals(false, taskView.completed);
        assertEquals(5, taskView.priority);
        assertEquals("2024-02-02", taskView.dueIso);
        assertEquals("important,personal,updated", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task D", 2, null, "Shopping");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task E", 1, "2024-03-01", "Errands");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(true, taskView.completed);
    }

    @Test
    public void testListWithFilters() {
        api.create("Task F", 3, "2024-04-01", "Work");
        api.create("Task G", 2, "2024-04-02", "Home");
        api.create("Task H", 3, "2024-04-01", "Work");
        api.setCompleted(3, true);

        List<Main.TaskView> tasks = api.list(
                false, // completed
                2,     // minPriority
                4,     // maxPriority
                "work",// tag
                "2024-04-02", // dueBeforeIso
                "2024-04-01", // dueAfterIso
                null   // sortSpec
        );

        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Task F", taskView.title);
    }

    @Test
    public void testSummarize() {
        api.create("Task I", 4, "2024-05-01", "Travel");
        api.create("Task J", 5, null, "Relax");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task I|4|2024-05-01|false|travel\n2|Task J|5||false|relax", summary);
    }

    @Test
    public void testDefaultSortOrder() {
        api.create("Task K", 3, "2024-06-01", "Study");
        api.create("Task L", 2, "2024-06-01", "Exercise");
        api.create("Task M", 5, null, "Play");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertEquals("Task M", tasks.get(0).title); // Null dueDate comes first
        assertEquals("Task L", tasks.get(1).title); // Same dueDate, higher priority comes first
        assertEquals("Task K", tasks.get(2).title); // Same dueDate, same priority, lower id comes first
    }
}