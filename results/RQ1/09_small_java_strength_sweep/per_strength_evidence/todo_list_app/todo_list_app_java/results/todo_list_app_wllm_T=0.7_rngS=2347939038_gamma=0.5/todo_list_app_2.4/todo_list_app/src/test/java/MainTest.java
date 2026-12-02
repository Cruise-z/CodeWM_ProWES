import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCRUDAndValidation() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate task creation
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Personal", "Important");

        // Validate task edit
        Main.TaskView editedTaskA = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", editedTaskA.title);
        assertEquals(4, editedTaskA.priority);
        assertEquals("2024-02-15", editedTaskA.dueIso);
        assertEquals("important,personal", editedTaskA.tagsCsv);

        // Delete task
        api.delete(id2);

        // Validate task deletion
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());

        // Validate invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, null));
        assertEquals("Title cannot be blank", exception.getMessage());

        // Validate invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 2, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        int id1 = api.create("Task C", 2, "2024-03-20", "Shopping");
        int id2 = api.create("Task D", 4, "2024-02-15", "Health");
        int id3 = api.create("Task E", 1, "2024-01-10", "Fitness");
        int id4 = api.create("Task F", 3, "2024-02-15", "Fitness");

        // Complete some tasks
        api.setCompleted(id1, true);
        api.setCompleted(id2, true);

        // Validate completion
        assertTrue(api.list(true, null, null, null, null, null, null).stream().anyMatch(task -> task.id == id1));
        assertTrue(api.list(true, null, null, null, null, null, null).stream().anyMatch(task -> task.id == id2));

        // Filter by completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());

        // Filter by tag
        List<Main.TaskView> healthTasks = api.list(null, null, null, "Health", null, null, null);
        assertEquals(1, healthTasks.size());

        // Filter by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(2, lowPriorityTasks.size());

        // Filter by due date bounds
        List<Main.TaskView> midFebruaryTasks = api.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(2, midFebruaryTasks.size());

        // Validate default sorting
        List<Main.TaskView> allTasksSorted = api.list(null, null, null, null, null, null, null);
        assertEquals(id4, allTasksSorted.get(0).id); // Task F: Priority 3, Due 2024-02-15, ID 4
        assertEquals(id2, allTasksSorted.get(1).id); // Task D: Priority 4, Due 2024-02-15, ID 2
        assertEquals(id1, allTasksSorted.get(2).id); // Task C: Priority 2, Due 2024-03-20, ID 1 (completed)
        assertEquals(id3, allTasksSorted.get(3).id); // Task E: Priority 1, Due 2024-01-10, ID 3

        // Validate custom sorting
        List<Main.TaskView> allTasksCustomSorted = api.list(null, null, null, null, null, null, "due,priority,id");
        assertEquals(id4, allTasksCustomSorted.get(0).id); // Task F: Priority 3, Due 2024-02-15, ID 4
        assertEquals(id2, allTasksCustomSorted.get(1).id); // Task D: Priority 4, Due 2024-02-15, ID 2
        assertEquals(id1, allTasksCustomSorted.get(2).id); // Task C: Priority 2, Due 2024-03-20, ID 1 (completed)
        assertEquals(id3, allTasksCustomSorted.get(3).id); // Task E: Priority 1, Due 2024-01-10, ID 3
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Summary Task 1", 2, "2024-02-15", "Work");
        api.create("Summary Task 2", 4, "2024-02-15", "Health");
        api.create("Summary Task 3", 1, "2024-01-10", "Fitness");
        api.create("Summary Task 4", 3, "2024-02-15", "Fitness");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "3|Summary Task 3|1|2024-01-10|false|fitness\n" +
                               "4|Summary Task 4|3|2024-02-15|false|fitness\n" +
                               "1|Summary Task 1|2|2024-02-15|false|work\n" +
                               "2|Summary Task 2|4|2024-02-15|false|health";

        // Validate deterministic summary
        assertEquals(expectedSummary, summary);
    }
}