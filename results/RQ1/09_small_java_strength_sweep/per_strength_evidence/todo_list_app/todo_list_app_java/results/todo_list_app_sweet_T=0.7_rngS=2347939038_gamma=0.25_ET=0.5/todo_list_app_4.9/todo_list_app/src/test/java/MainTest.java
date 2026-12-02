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
    void testCreateAndGetTask() {
        int id = Main.API.create("Buy groceries", 3, "2024-01-15", "shopping", "essential");
        assertNotNull(Main.API.findById(id));

        TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertEquals("essential,shopping", taskView.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id = Main.API.create("Walk the dog", 4, "2024-02-01", "petcare");
        Main.API.edit(id, "Play with the dog", 5, "2024-02-02", "fun", "pet");

        TaskView editedTask = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, editedTask.id);
        assertEquals("Play with the dog", editedTask.title);
        assertEquals(5, editedTask.priority);
        assertEquals("2024-02-02", editedTask.dueIso);
        assertEquals("fun,pet", editedTask.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = Main.API.create("Attend meeting", 2, "2024-02-09", "work");
        Main.API.delete(id);
        assertFalse(Main.API.findById(id).isPresent());
    }

    @Test
    void testSetCompleted() {
        int id = Main.API.create("Complete project report", 4, "2024-02-12", "work");
        Main.API.setCompleted(id, true);

        TaskView completedTask = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.completed);
    }

    @Test
    void testListWithFiltersAndSorting() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 4, "2024-02-01", "Work");

        Main.API.setCompleted(2, true);

        List<TaskView> filteredTasks = Main.API.list(false, 3, 5, "work", "2024-02-31", "2024-01-01", null);
        assertEquals(2, filteredTasks.size());

        // Verify default sorting by dueDate (ascending) followed by priority (descending) followed by id (ascending)
        // Task A comes first as due date is earlier, followed by Task C with later due date but higher priority
        assertEquals("Task A", filteredTasks.get(0).title);
        assertEquals("Task C", filteredTasks.get(1).title);
    }

    @Test
    void testSummarize() {
        Main.API.create("Task X", 4, "2024-02-02", "Learning", "java");
        Main.API.create("Task Y", 2, "2024-02-02", "Learning", "c++");
        Main.API.create("Task Z", 4, null, "Learning", "javascript");

        String summary = Main.API.summarize(Main.API.list(null, null, null, "learning", "2024-02-31", "2024-02-01", null));
        String expectedSummary = "1|Task X|4|2024-02-02|false|java\n" +
                                "2|Task Y|2|2024-02-02|false|c++\n" +
                                "3|Task Z|4||false|javascript";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Invalid Title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 4, "2024-02-02");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid Priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 6, "2024-02-02");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid Due Date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 4, "invalid-date");
        });
        assertEquals("Invalid date format, must be ISO yyyy-MM-dd", exception.getMessage().substring(0, 42)); // Trim exception stack message
    }
}