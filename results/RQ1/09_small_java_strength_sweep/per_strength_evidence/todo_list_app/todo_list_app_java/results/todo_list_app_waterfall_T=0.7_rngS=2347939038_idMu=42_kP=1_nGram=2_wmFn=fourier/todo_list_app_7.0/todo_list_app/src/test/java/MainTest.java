import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset(); // Reset state before each test
    }

    @Test
    void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks created correctly
        assertEquals(2, tasks.size());
        assertEquals(id1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);

        assertEquals(id2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertNull(tasks.get(1).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);
    }

    @Test
    void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2023-12-31", "Tag1", "Tag2");

        // Edit the task
        api.edit(id, "Updated Title", 1, "2024-01-01", "TagA", "TagB");

        // List and check the edited task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id, tasks.get(0).id);
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(1, tasks.get(0).priority);
        assertEquals("2024-01-01", tasks.get(0).dueIso);
        assertEquals("tag1,tag2,taga,tagb", tasks.get(0).tagsCsv);
    }

    @Test
    void testDeleteTask() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // Delete one task
        api.delete(id1);

        // List and check the remaining task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(2, tasks.get(0).id); // Assuming IDs start from 1 and increment sequentially
    }

    @Test
    void testSetCompleted() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Mark one task as completed
        api.setCompleted(id1, true);

        // List and check the completed status
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> task.id == id1 && task.completed));
        assertFalse(tasks.stream().anyMatch(task -> task.id == id2 && task.completed));

        // List only completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List tasks by tag "work"
        List<Main.TaskView> filteredTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("work", filteredTasks.get(0).tagsCsv);

        // List tasks by non-existent tag
        List<Main.TaskView> nonExistentTagTasks = api.list(null, null, null, "NonExistentTag", null, null, null);
        assertEquals(0, nonExistentTagTasks.size());
    }

    @Test
    void testFilterByPriority() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List tasks by priority range 2-4
        List<Main.TaskView> filteredTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals(3, filteredTasks.get(0).priority);

        // List tasks by priority range 1-5
        List<Main.TaskView> fullRangeTasks = api.list(null, 1, 5, null, null, null, null);
        assertEquals(2, fullRangeTasks.size());

        // List tasks by priority range outside existing range
        List<Main.TaskView> outOfRangeTasks = api.list(null, 6, 10, null, null, null, null);
        assertEquals(0, outOfRangeTasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List tasks by due bounds
        List<Main.TaskView> filteredTasks = api.list(null, null, null, null, "2024-01-15", "2023-12-30", null);
        assertEquals(1, filteredTasks.size());
        assertEquals("2024-01-10", filteredTasks.get(0).dueIso);

        // List tasks with no due date within bounds
        List<Main.TaskView> noDueTasks = api.list(null, null, null, null, "2023-12-30", "2023-12-30", null);
        assertEquals(0, noDueTasks.size());
    }

    @Test
    void testDefaultSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-11", "Home");

        // List and check sorting: dueDate asc (nulls last), priority desc, id asc
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(2, tasks.get(0).id); // Null dueDate should be last, higher priority
        assertEquals(3, tasks.get(1).id); // Earlier dueDate
        assertEquals(1, tasks.get(2).id); // Later dueDate
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Assert summary content
        String expectedSummary = "2|Task B|5||false|home\n3|Task A|3|2024-01-10|false|urgent,work";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidationFailures() {
        // Validate invalid title
        Exception exceptionTitle = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank.", exceptionTitle.getMessage());

        // Validate invalid priority
        Exception exceptionPriorityLow = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exceptionPriorityLow.getMessage());

        Exception exceptionPriorityHigh = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exceptionPriorityHigh.getMessage());

        // Validate invalid date format
        Exception exceptionDate = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "2024-13-10", "Work", "Urgent");
        });
        assertEquals("Invalid date format. Expected ISO format (yyyy-MM-dd).", exceptionDate.getMessage());

        // Validate non-existent task edit
        Exception exceptionNonExistentEdit = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Non Existent Task", 1, "2024-01-01");
        });
        assertEquals("Task with id 999 not found.", exceptionNonExistentEdit.getMessage());

        // Validate non-existent task delete
        Exception exceptionNonExistentDelete = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(999);
        });
        assertEquals("Task with id 999 not found.", exceptionNonExistentDelete.getMessage());

        // Validate non-existent task update completion status
        Exception exceptionNonExistentCompletion = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(999, true);
        });
        assertEquals("Task with id 999 not found.", exceptionNonExistentCompletion.getMessage());
    }
}