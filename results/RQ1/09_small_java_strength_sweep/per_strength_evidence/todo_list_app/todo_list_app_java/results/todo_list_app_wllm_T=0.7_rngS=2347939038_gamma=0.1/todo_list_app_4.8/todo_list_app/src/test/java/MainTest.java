
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        // Initialize the API before each test
        api = new Main.API();
        api.reset(); // Ensure clean state before each test
    }

    @Test
    public void testCreateTask_ValidData_ShouldReturnValidId() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertNotNull(id, "Created task should have a valid ID");
        assertEquals(1, id, "First task created should have ID 1");

        id = api.create("Task B", 5, null, "Home");
        assertNotNull(id, "Created task with null dueDate should have a valid ID");
        assertEquals(2, id, "Second task created should have ID 2");
    }

    @Test
    public void testCreateTask_InvalidPriority_ShouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-11", "Error"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 0, "2024-01-11", "Error"));
    }

    @Test
    public void testCreateTask_InvalidTitle_ShouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-11", "Error"));
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11", "Error"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-11", "Error"));
    }

    @Test
    public void testEditTask_ValidData_ShouldUpdateTaskSuccessfully() {
        int id = api.create("Task E", 4, "2024-02-02", "Study");
        assertNotNull(id, "Created task should have a valid ID");

        api.edit(id, "Updated Task E", 4, "2024-02-02", "Study Updated");
        Main.TaskView view = new Main.TaskView(api.findById(id));

        assertNotNull(view, "Updated task should be retrievable");
        assertEquals("Updated Task E", view.getTitle(), "Updated title does not match expected value");
        assertEquals(4, view.getPriority(), "Updated priority does not match expected value");
        assertEquals("2024-02-02", view.getDueIso(), "Updated dueDate does not match expected value");
        assertEquals("study,study updated", view.getTagsCsv(), "Updated tags do not match expected value");
    }

    @Test
    public void testDeleteTask_ValidData_ShouldRemoveTaskSuccessfully() {
        int id = api.create("Task F", 4, "2024-02-02", "Travel");
        assertNotNull(id, "Created task should have a valid ID");

        api.delete(id);
        assertFalse(api.findById(id).isPresent(), "Deleted task should not be retrievable");
    }

    @Test
    public void testSetCompleted_ShouldToggleCompletionSuccessfully() {
        int id = api.create("Task G", 4, "2024-02-02", "Fitness");
        assertNotNull(id, "Created task should have a valid ID");

        api.setCompleted(id, true);
        assertTrue(api.findById(id).get().isCompleted(), "Completion should be toggled to true");

        api.setCompleted(id, false);
        assertFalse(api.findById(id).get().isCompleted(), "Completion should be toggled to false");
    }

    @Test
    public void testListTasks_FilterAndSort_DefaultConfiguration_ShouldRetrieveSortedFilteredTasks() {
        api.create("Task H", 4, "2024-02-02", "Fitness", "Urgent");
        api.create("Task I", 4, "2024-02-02", "Fitness");  // No tags
        api.create("Task J", 4, "2024-02-02", "Fitness");  // No tags
        api.create("Task K", 4, "2024-02-02", "Fitness");  // No tags
        api.create("Task L", 4, null,       "Fitness");  // No dueDate

        List<Main.TaskView> tasks = api.list(null, null, null, "fitness", null, null, null);

        assertNotNull(tasks, "Task list should not be null");
        assertEquals(5, tasks.size(), "Task count should match expected");

        // Verify sort order: id asc since no completed tasks set (default sort order: dueDate desc, prority desc, id asc)

        assertEquals(1, tasks.get(0).getId(), "Sorting order: id asc");
        assertEquals(2, tasks.get(1).getId(), "Sorting order: id asc");
        assertEquals(3, tasks.get(2).getId(), "Sorting order: id asc");
        assertEquals(4, tasks.get(3).getId(), "Sorting order: id asc");
        assertEquals(5, tasks.get(4).getId(), "Sorting order: id asc");
    }

    @Test
    public void testSummarizeTasks_MultipleTasks_ShouldGenerateCorrectOutput() {
        api.create("Task M", 4, "2024-02-02", "Fitness");  // id = 1
        api.create("Task N", 4, null,       "Fitness");  // id = 2
        api.create("Task P", 4, "2024-02-02", "Fitness");  // id = 3

        api.setCompleted(1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, "fitness", null, null, null);
        assertNotNull(tasks, "Task list should not be null");
        assertEquals(3, tasks.size(), "Task count should match expected");

        String summary = api.summarize(tasks);
        assertNotNull(summary, "Summary string should not be null");

        String expected =
                      "1|Task M|4|2024-02-02|true|fitness\n" +
                      "2|Task N|4|null|false|fitness\n" +
                      "3|Task P|4|2024-02-02|false|fitness";

        assertEquals(expected, summary, "Summary string does not match expected output");
    }

    private Main.Task findById(int id) {
        return api.repository.findById(id).orElse(null);
    }
}