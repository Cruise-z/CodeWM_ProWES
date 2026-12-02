import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final API api = new API();

    // Basic runtime initialization test
    @BeforeAll
    static void setup() {
        Main.main(new String[]{});
        API.reset();
        assertEquals(API.list(null, null, null, null, null, null, null).size(), 0, "Repository should start empty");
    }

    // CRUD and validation tests
    @Test
    void testCrudAndValidation() {
        // Create tasks with valid data
        inttaskIdA = API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(taskIdA, 1, "Task ID should start from 1 and auto-increment");
        assertEquals(API.list(null, null, null, null, null, null, null).size(), 1, "Should have 1 task after creating");

        int taskIdB = API.create("Task B", 5, null, "home");
        assertEquals(taskIdB, 2, "Next Task ID should be incremented to 2");
        assertEquals(API.list(null, null, null, null, null, null, null).size(), 2, "Should have 2 tasks after creating");

        // Attempt to create with invalid priority
        assertThrowsExactly(RuntimeException.class, () -> API.create("Invalid Task", 6, "2024-01-11", "Invalid"),
            "Should throw exception for invalid priority");

        // Attempt to create with invalid due date
        assertThrowsExactly(DateTimeParseException.class, () -> API.create("Invalid Task Date", 3, "not-a-date"),
            "Should throw exception for invalid due date");

        // Edit a task
        API.edit(taskIdA, "Task A Edited", 4, "2024-01-11", "Workshop");
        TaskView editedTask = API.list(null, null, null, null, null, null, null).stream().findFirst().get();
        assertEquals(editedTask.title, "Task A Edited", "Task title should match edited value");
        assertEquals(editedTask.priority, 4, "Task priority should match edited value");
        assertEquals(editedTask.dueIso, "2024-01-11", "Task due date should match edited value");
        assertEquals(editedTask.tagsCsv, "home,workshop,work", "Task tags should match normalized, merged, sorted values");

        // Delete a task
        API.delete(taskIdB);
        assertEquals(API.list(null, null, null, null, null, null, null).size(), 1, "Should have 1 remaining task after delete");

        // Attempt to delete non-existing task should raise an exception
        assertThrowsExactly(IllegalArgumentException.class, () -> API.delete(999),
            "Should throw exception for non-existing ID during delete");

        // Attempt to update non-existing task should raise an exception
        assertThrowsExactly(IllegalArgumentException.class, () -> API.edit(999, "Non-Existent Task", 5, "2024-12-12"),
            "Should throw exception for non-existing ID during edit");
    }

    // Completion state and filtering tests
    @Test
    void testCompletedStateAndFiltering() {
        // Create tasks for testing
        API.reset();
        API.create("Complete Task A", 2, "2024-12-12");
        API.setCompleted(API.create("Complete Task B", 1, "2024-12-13", "Done"), true);
        API.setCompleted(API.create("Complete Task C", 3, null), false);

        // List all completed tasks
        assertEquals(API.list(true, null, null, null, null, null, null).size(), 1, "Should have 1 completed task");
        assertEquals(API.list(false, null, null, null, null, null, null).size(), 2, "Should have 2 incomplete tasks");

        // List by tag, including normalization check for case-insensitivity
        assertEquals(API.list(null, null, null, "done", null, null, null).size(), 1, "Should find 1 tagged as 'Done'");
        assertEquals(API.list(null, null, null, "DONE", null, null, null).size(), 1, "Should find 1 tagged as 'DONE'");
        assertEquals(API.list(null, null, null, "done,", null, null, null).size(), 1, "Should find 1 tagged as ',' Done");
        assertEquals(API.list(null, null, null, "done,", null, null, null).size(), 1, "Should find 1 tagged as ',' Done");
        assertEquals(API.list(null, null, null, "done,done,", null, null, null).size(), 1, "Should find 1 tagged as ',' Done,");
        
        // List by due bounds and null handling, including edge cases for nulls and inclusive filtering
        assertEquals(API.list(null, null, null, null, "2024-12-12", "2024-12-13", null).size(), 2, "Should find 2 tasks between bounds");
        assertEquals(API.list(null, null, null, null, "2024-12-13", "2024-12-13", null).size(), 1, "Should find 1 task exactly matching upper bound");
        assertEquals(API.list(null, null, null, null, "2024-12-11", "2024-12-11", null).size(), 0, "Should find 0 task outside of bounds");
        assertEquals(API.list(null, null, null, null, null, null, null).size(), 3, "Should find 3 tasks with no due bounds");

        // List by due null handling for null due dates
        assertEquals(API.list(null, null, null, null, null, null, null).size(), 3, "Should find 3 tasks with no due bounds");
        assertEquals(API.list(null, null, null, null, "2099-12-12", null, null).size(), 3, "Should find 3 tasks with no due bounds and no lower bound");

    }

    // Sorting tests
    @Test
    void testSorting() {
        API.reset();
        API.create("Low Priority Task A", 1, "2024-12-13");
        API.create("High Priority Task A", 5, "2024-12-12");
        API.create("High Priority Task B", 5, "2024-12-12");
        API.create("No Due Date Task A", 3, null);

        // List by default comparator
        assertEquals(API.list(null, null, null, null, null, null, null).size(), 4, "Should have 4 tasks after creating");

        // Check default sorting (due asc (nulls last), prio desc, id desc) in detail
        assertEquals(API.list(null, null, null, null, null, null, null).get(0).id, 2, "Task with earlier due date should have higher rank");
        assertEquals(API.list(null, null, null, null, null, null, null).get(1).id, 3, "Task with earlier due date should have higher rank");
        assertEquals(API.list(null, null, null, null, null, null, null).get(2).id, 4, "Task with no due date should rank after non-nulls");
        assertEquals(API.list(null, null, null, null, null, null, null).get(3).id, 1, "Task with lower priority should have lower rank");
    }

    // Summary tests
    @Test
    void testSummary() {
        API.reset();
        API.setCompleted(API.create("Summary Task A", 1, "2024-12-13", "Tagged"), true);
        API.setCompleted(API.create("Summary Task B", 5, "2024-12-12"), false);

        // Verify deterministic summary output format and content across re-runs
        assertEquals(API.summarize(API.list(null, null, null, null, null, null, null)), "2|Summary Task A|1|2024-12-13|true|tagged\n1|Summary Task B|5|2024-12-12|false|");
        assertEquals(API.summarize(API.list(null, null, null, null, null, null, null)), "2|Summary Task A|1|2024-12-13|true|tagged\n1|Summary Task B|5|2024-12-12|false|");
    }

}