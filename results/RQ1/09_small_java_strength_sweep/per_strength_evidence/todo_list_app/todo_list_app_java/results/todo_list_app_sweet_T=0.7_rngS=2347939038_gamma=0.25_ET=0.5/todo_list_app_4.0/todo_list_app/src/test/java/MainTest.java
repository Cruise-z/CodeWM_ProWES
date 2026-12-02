import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.API.reset();
    }

    @Test
    void testMainEntryPoint() {
        Main.main(new String[]{});
        // No assertions needed as the main method should only initialize resources and return immediately
    }

    @Test
    void testCreateAndGetTasks() {
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        assertNotNull(Main.API.findById(id1).orElse(null));
        assertNotNull(Main.API.findById(id2).orElse(null));

        assertEquals(id1, 1);
        assertEquals(id2, 2);

        Main.API.edit(id1, "Updated Task A", 4, "2024-02-15", "UpdatedTag1", "UpdatedTag2");
        Main.API.edit(id2, "Updated Task B", null, null, "UpdatedTag3");

        Main.API.setCompleted(id2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(tasks.size(), 2);

        Main.API.delete(id1);
        Main.API.delete(id2);

        assertFalse(Main.API.findById(id1).isPresent());
        assertFalse(Main.API.findById(id2).isPresent());
    }

    @Test
    void testInvalidInputValidation() {
        // Testing invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority Task", 6, "2024-01-10");
        });
        assertNotNull(exception.getMessage());

        // Testing empty title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10");
        });
        assertNotNull(exception.getMessage());

        // Testing invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date Task", 3, "invalid-date");
        });
        assertNotNull(exception.getMessage());

        // Testing edit with empty title
        Main.API.create("Editable Task", 3, "2024-01-10");
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(1, "", null, null);
        });
        assertNotNull(exception.getMessage());

        // Testing edit with invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(1, "Editable Task", 6, null);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    void testFilterAndSortTasks() {
        Main.API.create("Task 1", 3, "2024-01-10", "Tag1", "Tag2");
        Main.API.create("Task 2", 5, null, "Tag1");
        Main.API.create("Task 3", 4, "2024-02-15", "Tag3");
        Main.API.create("Task 4", 4, "2024-02-15", "Tag1");

        Main.API.setCompleted(2, true);

        // Testing by completed
        List<Main.TaskView> tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(tasks.size(), 1);

        // Testing by tag
        tasks = Main.API.list(null, null, null, "Tag1", null, null, null);
        assertEquals(tasks.size(), 3);

        // Testing by priority range
        tasks = Main.API.list(null, 4, 5, null, null, null, null);
        assertEquals(tasks.size(), 2);

        // Testing by due bounds
        tasks = Main.API.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(tasks.size(), 2);

        // Testing full filter and sort
        tasks = Main.API.list(false, 3, 5, "Tag1", "2024-02-15", "2024-01-10", null);
        assertEquals(tasks.size(), 1);
        assertEquals(tasks.get(0).id, 4);

        // Testing default sorting
        Main.API.create("Task 5", 4, "2024-02-15", "Tag1");
        Main.API.create("Task 6", 4, null, "Tag1");
        Main.API.create("Task 7", 4, "2024-02-15", "Tag1");

        tasks = Main.API.list(null, 4, 4, "Tag1", null, null, null);
        assertEquals(tasks.get(0).id, 6);
        assertEquals(tasks.get(1).id, 4);
        assertEquals(tasks.get(2).id, 7);
    }

    @Test
    void testSummarizeTasks() {
        Main.API.create("Task 1", 3, "2024-01-10", "Tag1", "Tag2");
        Main.API.create("Task 2", 5, null, "Tag1");
        Main.API.create("Task 3", 4, "2024-02-15", "Tag3");
        Main.API.create("Task 4", 4, "2024-02-15", "Tag1");

        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        String expectedSummary = "1|Task 1|3|2024-01-10|false|tag1,tag2\n" +
                                "2|Task 2|5||true|tag1\n" +
                                "3|Task 3|4|2024-02-15|false|tag3\n" +
                                "4|Task 4|4|2024-02-15|false|tag1";
        assertEquals(summary, expectedSummary);
    }
}