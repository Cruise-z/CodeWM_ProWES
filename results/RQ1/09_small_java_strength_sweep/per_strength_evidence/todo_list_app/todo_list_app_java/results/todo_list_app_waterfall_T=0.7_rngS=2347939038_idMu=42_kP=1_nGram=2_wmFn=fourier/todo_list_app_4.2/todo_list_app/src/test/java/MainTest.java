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
        assertEquals("Task B", tasks.get(0).title);
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = api.create("Sample Task", 4, "2023-11-11", "Important");

        // Set the task as completed
        api.setCompleted(id, true);

        // List and check the completed status
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);

        // Set the task as not completed
        api.setCompleted(id, false);
        tasks = api.list(null, null, null, null, null, null, null);
        assertFalse(tasks.get(0).completed);
    }

    @Test
    void testFilterByCompleted() {
        // Create tasks
        api.create("Completed Task", 1, "2023-10-10", "Done");
        api.create("Pending Task", 5, null, "Pending");

        // Mark one task as completed
        api.setCompleted(1, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        // List pending tasks
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertFalse(pendingTasks.get(0).completed);
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Task A", 2, "2023-11-11", "Tag1", "Tag2");
        api.create("Task B", 3, null, "Tag2", "Tag3");

        // List tasks with Tag2
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "Tag2", null, null, null);
        assertEquals(2, taggedTasks.size());

        // List tasks with Tag3
        List<Main.TaskView> taggedTasks3 = api.list(null, null, null, "Tag3", null, null, null);
        assertEquals(1, taggedTasks3.size());
    }

    @Test
    void testFilterByPriorityRange() {
        // Create tasks
        api.create("Low Priority", 1, "2023-11-11");
        api.create("Medium Priority", 3, null);
        api.create("High Priority", 5, "2023-11-11");

        // List tasks with priority 2-4
        List<Main.TaskView> filteredTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Medium Priority", filteredTasks.get(0).title);
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        api.create("Early Task", 1, "2023-11-11");
        api.create("Middle Task", 3, "2023-11-15");
        api.create("Late Task", 5, "2023-11-30");

        // List tasks due between 2023-11-12 and 2023-11-20
        List<Main.TaskView> filteredTasks = api.list(null, null, null, null, "2023-11-20", "2023-11-12", null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Middle Task", filteredTasks.get(0).title);
    }

    @Test
    void testDefaultSorting() {
        // Create tasks
        api.create("Task A", 2, null, "Tag1");
        api.create("Task B", 1, "2023-11-11", "Tag2");
        api.create("Task C", 2, "2023-11-11", "Tag3");

        // List and check the default sort order
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task B", tasks.get(0).title); // Highest priority, due first
        assertEquals("Task C", tasks.get(1).title); // Same priority, due first, lower id
        assertEquals("Task A", tasks.get(2).title); // Lowest priority, no due date
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 2, "2023-11-11", "Tag1");
        api.create("Task B", 1, null, "Tag2");

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Assert the summary is correct
        assertEquals("1|Task B|1||false|tag2\n2|Task A|2|2023-11-11|false|tag1", summary);
    }

    @Test
    void testValidationFailures() {
        // Validate priority range
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority", 0, null);
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        // Validate title
        Exception emptyTitleException = assertThrows(IllegalArgumentException.class, () -> {
            api.create(" ", 1, null);
        });
        assertEquals("Title cannot be null or blank.", emptyTitleException.getMessage());

        // Validate date format
        Exception dateFormatException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date", 1, "2023-13-32");
        });
        assertEquals("Due date must be in ISO format (yyyy-MM-dd).", dateFormatException.getMessage().substring(0, 44));

        // Validate tag normalization
        api.create("Normalize Tags", 1, null, "   TagA   ", "TagB", "TAGb", "TAGc ");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("taga,tagb,tagc", tasks.get(0).tagsCsv);
    }
}