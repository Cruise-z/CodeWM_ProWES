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

        assertNotNull(Main.API.repository.findById(id1).orElse(null));
        assertNotNull(Main.API.repository.findById(id2).orElse(null));
    }

    @Test
    void testEditTask() {
        int id = Main.API.create("Initial Title", 4, "2024-02-15", "Tag1");
        Main.API.edit(id, "Updated Title", 4, "2024-02-20", "Tag2");

        Task updatedTask = Main.API.repository.findById(id).orElse(null);
        assertNotNull(updatedTask);
        assertEquals("Updated Title", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.parse("2024-02-20"), updatedTask.getDueDate());
        assertTrue(updatedTask.getTags().contains("tag2"));
        assertFalse(updatedTask.getTags().contains("tag1"));
    }

    @Test
    void testDeleteTask() {
        int id = Main.API.create("To Be Deleted", 2, "2024-02-15", "Tag1");
        Main.API.delete(id);

        assertFalse(Main.API.repository.findById(id).isPresent());
    }

    @Test
    void testSetTaskCompleted() {
        int id = Main.API.create("Complete This", 4, "2024-02-15", "Tag1");
        Main.API.setCompleted(id, true);

        Task task = Main.API.repository.findById(id).orElse(null);
        assertNotNull(task);
        assertTrue(task.isCompleted());
    }

    @Test
    void testFilterAndSortTasks() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 4, "2024-02-15", "Tag1", "Tag2");
        Main.API.create("Task D", 4, "2024-02-15", "Tag1");

        // Filter completed and sort default
        List<TaskView> filteredTasks = Main.API.list(false, 4, 5, "tag1", null, null, null);

        assertEquals(2, filteredTasks.size());
        assertEquals("Task C", filteredTasks.get(0).title);
        assertEquals("Task D", filteredTasks.get(1).title);
    }

    @Test
    void testSummarizeTasks() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 4, "2024-02-15", "Tag1", "Tag2");
        Main.API.create("Task D", 4, "2024-02-15", "Tag1");

        List<TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        String expectedSummary = "1|Task A|3|2024-01-10|false|work,urgent\n" +
                                "2|Task B|5||false|home\n" +
                                "3|Task C|4|2024-02-15|false|tag1,tag2\n" +
                                "4|Task D|4|2024-02-15|false|tag1";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testInvalidTitleThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be blank", exception.getMessage());
    }

    @Test
    void testInvalidPriorityThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    void testInvalidDateThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format, must be ISO 8601 yyyy-MM-dd", exception.getMessage());
    }

    @Test
    void testDuplicateTitleThrowsException() {
        Main.API.create("Duplicate Title", 3, "2024-01-10", "Work");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Duplicate Title", 4, "2024-02-15", "Tag1");
        });
        assertEquals("Duplicate title: `Duplicate Title` after normalizing", exception.getMessage());
    }
}