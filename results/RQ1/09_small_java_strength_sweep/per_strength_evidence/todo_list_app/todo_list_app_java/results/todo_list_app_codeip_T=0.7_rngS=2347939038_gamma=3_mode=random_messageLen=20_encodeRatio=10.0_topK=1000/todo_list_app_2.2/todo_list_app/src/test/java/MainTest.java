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
    void testCrudOperationsAndValidation() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");

        // Validate IDs
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-01-11", "Work", "Important");

        // Delete task
        api.delete(taskId2);

        // Attempt to delete non-existing task should throw exception
        assertThrows(IllegalArgumentException.class, () -> api.delete(taskId2));

        // Attempt to edit non-existing task should throw exception
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId2, "Nonexistent Task", 2, "2024-01-12"));

        // Validation failures
        assertThrows(IllegalArgumentException.class, () -> api.create("", 1, "2024-01-13")); // Blank title
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-01-14")); // Priority out of range
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 1, "invalid-date")); // Invalid date format
    }

    @Test
    void testCompletionAndFiltersSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-12", "home");
        int taskId3 = api.create("Task C", 2, "2024-01-11", "Work");

        // Toggle completion
        api.setCompleted(taskId2, true);

        // List all incomplete tasks with "Work" tag, priority 2-5
        List<Main.TaskView> filteredTasks = api.list(false, 2, 5, "Work", null, null, null);

        // Validate list result
        assertEquals(1, filteredTasks.size());
        Main.TaskView taskView = filteredTasks.get(0);
        assertEquals(taskId3, taskView.id);
        assertEquals("Task C", taskView.title);
        assertEquals(false, taskView.completed);
        assertEquals(2, taskView.priority);
        assertEquals("2024-01-11", taskView.dueIso);
        assertEquals("work", taskView.tagsCsv);

        // List all tasks sorted by default comparator
        List<Main.TaskView> allTasksSorted = api.list(null, null, null, null, null, null, null);

        // Validate sorted result
        assertEquals(2, allTasksSorted.size());
        assertEquals(taskId1, allTasksSorted.get(0).id); // Due date 2024-01-10, priority 3
        assertEquals(taskId3, allTasksSorted.get(1).id); // Due date 2024-01-11, priority 2
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");
        int taskId3 = api.create("Task C", 2, "2024-01-11", "Work");

        // Toggle completion
        api.setCompleted(taskId2, true);

        // List all tasks
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(allTasks);

        // Validate summary result
        String expectedSummary = String.join("\n",
                "1|Task A|3|2024-01-10|false|urgent,work",
                "2|Task B|5|null|true|home",
                "3|Task C|2|2024-01-11|false|work"
        );

        assertEquals(expectedSummary, summary);
    }
}