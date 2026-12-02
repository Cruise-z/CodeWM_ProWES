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
        int id = Main.API.create("Walk the dog", 4, "2024-01-20", "petcare");
        Main.API.edit(id, "Play with the dog", 4, "2024-01-20", "fun", "petcare");

        TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Play with the dog", taskView.title);
        assertEquals("2024-01-20", taskView.dueIso);
        assertEquals("fun,petcare", taskView.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = Main.API.create("Complete project report", 5, "2024-01-30", "work");
        Main.API.delete(id);
        assertFalse(Main.API.findById(id).isPresent());
    }

    @Test
    void testSetCompleted() {
        int id = Main.API.create("Attend meeting", 2, "2024-01-25", "meetings");
        Main.API.setCompleted(id, true);

        TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    void testListWithFilters() {
        int task1Id = Main.API.create("Task 1", 1, "2024-02-01", "tag1");
        int task2Id = Main.API.create("Task 2", 4, "2024-02-02", "tag2");
        Main.API.setCompleted(task2Id, true);

        List<TaskView> filteredTasks = Main.API.list(false, 2, 4, null, null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals(task2Id, filteredTasks.get(0).id); // task2 is completed, so it should not be in the list
    }

    @Test
    void testSortedList() {
        Main.API.create("Task A", 3, "2024-02-15", "low");
        Main.API.create("Task B", 4, "2024-02-15", "mid");
        Main.API.create("Task C", 4, "2024-02-15", "high");
        Main.API.create("Task D", 4, null, "mid"); // No due date should come last

        List<TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("Task C", sortedTasks.get(0).title); // higher priority
        assertEquals("Task B", sortedTasks.get(1).title); // same priority but higher id in next task
        assertEquals("Task A", sortedTasks.get(2).title); // same priority but higher id in next task
        assertEquals("Task D", sortedTasks.get(3).title); // no due date should come last
    }

    @Test
    void testSummarize() {
        Main.API.create("Summary Task 1", 4, "2024-02-15", "low");
        Main.API.create("Summary Task 2", 4, "2024-02-15", "mid");
        Main.API.create("Summary Task 3", 4, null, "mid"); // No due date should come last

        List<TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Summary Task 1|4|2024-02-15|false|low\n" +
                                "2|Summary Task 2|4|2024-02-15|false|mid\n" +
                                "3|Summary Task 3|4||false|mid";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Test title validation
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("", 4, "2024-02-15", "invalid"));
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("   ", 4, "2024-02-15", "invalid"));

        // Test priority validation
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Invalid Priority", 6, "2024-02-15", "invalid"));
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Invalid Priority", 0, "2024-02-15", "invalid"));

        // Test date validation
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Invalid Date", 4, "invalid-date", "invalid"));
    }

    private Optional<Task> findById(int id) {
        return Main.API.repository.findById(id);
    }
}