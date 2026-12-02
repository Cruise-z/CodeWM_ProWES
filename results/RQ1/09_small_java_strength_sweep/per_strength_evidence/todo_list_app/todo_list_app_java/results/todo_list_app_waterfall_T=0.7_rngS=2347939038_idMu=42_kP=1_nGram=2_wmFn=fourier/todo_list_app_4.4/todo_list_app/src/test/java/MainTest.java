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
        assertEquals(2, tasks.get(0).id); // IDs are immutable
    }

    @Test
    void testSetCompleted() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Set one task as completed
        api.setCompleted(id1, true);

        // List and check the completed status
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        assertEquals(id1, tasks.get(0).id);
        assertTrue(tasks.get(0).completed);

        assertEquals(id2, tasks.get(1).id);
        assertFalse(tasks.get(1).completed);
    }

    @Test
    void testFilterByCompleted() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).id);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(1, incompleteTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List tasks with tag "work"
        List<Main.TaskView> tasksWithTagWork = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, tasksWithTagWork.size());
        assertEquals(1, tasksWithTagWork.get(0).id);

        // List tasks with tag "home"
        List<Main.TaskView> tasksWithTagHome = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, tasksWithTagHome.size());
        assertEquals(2, tasksWithTagHome.get(0).id);
    }

    @Test
    void testFilterByPriorityRange() {
        // Create tasks
        api.create("Task A", 1, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 3, null, "Home");
        api.create("Task C", 5, "2024-01-15", "Study");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> tasksInPriorityRange = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, tasksInPriorityRange.size());
        assertEquals(2, tasksInPriorityRange.get(0).id);
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        api.create("Task A", 1, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 3, null, "Home");
        api.create("Task C", 5, "2024-01-15", "Study");

        // List tasks with due date between 2024-01-10 and 2024-01-15
        List<Main.TaskView> tasksInDueBounds = api.list(null, null, null, null, "2024-01-15", "2024-01-10", null);
        assertEquals(2, tasksInDueBounds.size());
        assertEquals(1, tasksInDueBounds.get(0).id);
        assertEquals(3, tasksInDueBounds.get(1).id);
    }

    @Test
    void testDefaultSortOrder() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 1, null, "Home");
        api.create("Task C", 2, "2024-01-15", "Study");

        // List tasks and check the default sort order
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(2, tasks.get(0).id); // Null due date comes first
        assertEquals(1, tasks.get(1).id); // Lower priority
        assertEquals(3, tasks.get(2).id); // Higher id
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 1, null, "Home");

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Assert the summary is correct
        assertEquals("2|Task B|1||false|home\n1|Task A|3|2024-01-10|false|urgent,work", summary);
    }

    @Test
    void testValidationFailures() {
        // Validate priority range
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception1.getMessage());

        // Validate priority range
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception2.getMessage());

        // Validate title
        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank.", exception3.getMessage());

        // Validate date format
        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "2024-13-10", "Work", "Urgent");
        });
        assertEquals("Due date must be in ISO format (yyyy-MM-dd).", exception4.getMessage());

        // Validate date format
        Exception exception5 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "abcd", "Work", "Urgent");
        });
        assertEquals("Due date must be in ISO format (yyyy-MM-dd).", exception5.getMessage());
    }
}