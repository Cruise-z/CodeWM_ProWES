import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateAndRetrieveTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, id1);
        assertEquals(2, id2);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(task -> task.id == id1).findFirst().orElse(null);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("home,urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.stream().filter(task -> task.id == id2).findFirst().orElse(null);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id = api.create("Initial Title", 4, "2024-02-15", "Personal");
        api.edit(id, "Updated Title", 2, "2024-02-20", "Updated Tag");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).stream()
                .filter(t -> t.id == id)
                .findFirst()
                .orElse(null);

        assertNotNull(task);
        assertEquals("Updated Title", task.title);
        assertEquals(2, task.priority);
        assertEquals("2024-02-20", task.dueIso);
        assertEquals("personal,updated tag", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = api.create("Task to Delete", 1, "2024-03-01", "Cleanup");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Complete Me", 2, "2024-04-01", "Work");
        api.setCompleted(id, true);

        Main.TaskView task = api.list(null, null, null, null, null, null, null).stream()
                .filter(t -> t.id == id)
                .findFirst()
                .orElse(null);

        assertNotNull(task);
        assertTrue(task.completed);
    }

    @Test
    void testFiltering() {
        api.create("High Priority Task", 5, "2024-05-01", "Work");
        api.create("Low Priority Task", 1, "2024-05-02", "Home");
        api.create("Completed Task", 3, "2024-05-03", "Chores");
        api.setCompleted(3, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> mediumTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, mediumTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-05-02", "2024-05-02", null);
        assertEquals(1, dueTasks.size());
    }

    @Test
    void testSorting() {
        api.create("Task C", 4, "2024-06-01", "Tag1");
        api.create("Task A", 3, null, "Tag2");
        api.create("Task B", 2, "2024-06-02", "Tag3");
        api.create("Task D", 4, "2024-06-01", "Tag1");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Expected order: Task A (null due date), Task C/D (same due date, higher priority), Task B (latest due date)
        assertEquals("Task A", tasks.get(0).title);
        assertTrue(tasks.get(1).title.equals("Task C") || tasks.get(1).title.equals("Task D"));
        assertTrue(tasks.get(2).title.equals("Task C") || tasks.get(2).title.equals("Task D"));
        assertEquals("Task B", tasks.get(3).title);
    }

    @Test
    void testSummarize() {
        api.create("Task E", 5, "2024-07-01", "Tag1");
        api.create("Task F", 1, null, "Tag2");
        api.create("Task G", 3, "2024-07-02", "Tag3");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task F|true|null|true|tag2\n" +
                                 "2|Task E|false|2024-07-01|false|tag1\n" +
                                 "3|Task G|false|2024-07-02|false|tag3";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-08-01", "Invalid");
        });
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-08-01", "Invalid");
        });
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "Invalid");
        });
        assertTrue(exception3.getMessage().startsWith("Invalid date format, expected ISO yyyy-MM-dd"));

        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "2024-08-01", " ");
        });
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception4.getMessage());
    }
}