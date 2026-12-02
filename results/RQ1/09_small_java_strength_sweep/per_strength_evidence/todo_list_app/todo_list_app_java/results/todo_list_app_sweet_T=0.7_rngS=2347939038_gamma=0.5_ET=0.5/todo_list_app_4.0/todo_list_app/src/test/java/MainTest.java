import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap the main entry point
        api = Main.API.class.getDeclaredConstructor().newInstance(); // Initialize API
        api.reset(); // Ensure a clean state for each test
    }

    @Test
    void testCreateValidTask() {
        int id = api.create("Learn Java", 3, "2024-01-15", "Study", "Important");
        assertNotNull(id);
        assertEquals(1, id);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals("Learn Java", task.getTitle());
        assertEquals(3, task.getPriority());
        assertEquals("2024-01-15", task.getDueIso());
        assertEquals("important,study", task.getTagsCsv());
    }

    @Test
    void testInvalidTaskCreation() {
        // Invalid due date
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 2, "2024-30-30");
        });
        assertTrue(exception.getMessage().contains("Due date must be in ISO format"));

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, "2024-01-15");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Empty title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 2, "2024-01-15");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));
    }

    @Test
    void testEditTask() {
        int id = api.create("Initial Title", 4, "2024-02-01", "Initial Tag");
        assertNotNull(id);
        assertEquals(1, id);

        api.edit(id, "Updated Title", 2, "2024-02-15", "Updated Tag");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals("Updated Title", task.getTitle());
        assertEquals(2, task.getPriority());
        assertEquals("2024-02-15", task.getDueIso());
        assertEquals("updated tag", task.getTagsCsv());
    }

    @Test
    void testDeleteTask() {
        int id = api.create("To Be Deleted", 4, "2024-02-01");
        assertNotNull(id);
        assertEquals(1, id);

        api.delete(id);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testCompleteTask() {
        int id = api.create("Complete Me", 2, "2024-02-01");
        assertNotNull(id);
        assertEquals(1, id);

        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.isCompleted());
    }

    @Test
    void testFilterByTag() {
        api.create("Task with Tag A", 2, "2024-02-01", "TagA");
        api.create("Task with Tag B", 4, "2024-02-02", "TagB");

        List<Main.TaskView> tasksByTagA = api.list(false, null, null, "TagA", null, null, null);
        assertEquals(1, tasksByTagA.size());

        List<Main.TaskView> tasksByTagB = api.list(false, null, null, "TagB", null, null, null);
        assertEquals(1, tasksByTagB.size());
    }

    @Test
    void testFilterByPriorityRange() {
        api.create("Low Priority", 1, "2024-02-01");
        api.create("Medium Priority", 3, "2024-02-02");
        api.create("High Priority", 5, "2024-02-03");

        List<Main.TaskView> tasksByPriority3To5 = api.list(false, 3, 5, null, null, null, null);
        assertEquals(2, tasksByPriority3To5.size());

        List<Main.TaskView> tasksByPriority1To3 = api.list(false, 1, 3, null, null, null, null);
        assertEquals(2, tasksByPriority1To3.size());
    }

    @Test
    void testFilterByDueBounds() {
        api.create("Due Before", 2, "2024-02-01");
        api.create("Due Between", 4, "2024-02-15");
        api.create("Due After", 2, "2024-02-28");

        List<Main.TaskView> tasksBetween = api.list(false, null, null, null, "2024-02-30", "2024-02-01", null);
        assertEquals(1, tasksBetween.size());

        List<Main.TaskView> tasksAfter = api.list(false, null, null, null, null, "2024-02-15", null);
        assertEquals(2, tasksAfter.size());

        List<Main.TaskView> tasksBefore = api.list(false, null, null, null, "2024-02-15", null, null);
        assertEquals(2, tasksBefore.size());
    }

    @Test
    void testSortingDefault() {
        api.create("Z Last", 2, "2024-02-28");
        api.create("Y Middle", 4, "2024-02-15");
        api.create("X First", 2, "2024-02-01");
        api.create("W No Due Date", 4, null);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals("W No Due Date", tasks.get(0).getTitle());
        assertEquals("X First", tasks.get(1).getTitle());
        assertEquals("Y Middle", tasks.get(2).getTitle());
        assertEquals("Z Last", tasks.get(3).getTitle());
    }

    @Test
    void testSummarize() {
        api.create("Summary Task 1", 2, "2024-02-01", "Tag1");
        api.create("Summary Task 2", 4, "2024-02-15", "Tag2");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Summary Task 1|2|2024-02-01|false|tag1\n" +
                                 "2|Summary Task 2|4|2024-02-15|false|tag2";
        assertEquals(expectedSummary, summary);
    }
}