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
        assertEquals(1, filteredTasks.get(0).id); // dueDate 2024-01-10 < dueDate null
        assertEquals(3, filteredTasks.get(1).id); // dueDate null < dueDate null and id 3 < id 4
    }

    @Test
    void testSummarize() {
        Main.API.create("Complete presentation", 4, "2024-02-24", "work");
        Main.API.create("Relax evening", 1, "2024-02-24", "fun");

        List<TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Complete presentation|4|2024-02-24|false|work\n2|Relax evening|1|2024-02-24|false|fun";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Testing for null or empty title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 4, "2024-02-31");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Testing for null or invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority", 6, "2024-02-31");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Testing for null or invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date", 4, "invalid-date");
        });
        assertEquals("Invalid date format, must be ISO yyyy-MM-dd", exception.getMessage().replaceAll(":.*",""));

        // Testing for null tags
        Main.API.create("No Tags", 4, null); // No exception should be thrown
    }

    @Test
    void testFindById() {
        int id = Main.API.create("Check inventory", 4, "2024-02-31", "store", "essential");
        assertNotNull(Main.API.findById(id));

        id = Main.API.create("Check inventory", 4, "2024-02-31", "store", "essential");
        assertNotNull(Main.API.findById(id));

        assertFalse(Main.API.findById(-1).isPresent()); // Non-existing id
    }
}