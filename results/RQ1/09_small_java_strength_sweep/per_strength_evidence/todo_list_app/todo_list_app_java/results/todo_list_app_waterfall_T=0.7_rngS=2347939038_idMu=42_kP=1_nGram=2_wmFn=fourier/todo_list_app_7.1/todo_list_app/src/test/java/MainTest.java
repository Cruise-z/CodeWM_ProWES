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
        assertFalse(tasks.get(0).completed);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);

        assertEquals(id2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertNull(tasks.get(1).dueIso);
        assertFalse(tasks.get(1).completed);
        assertEquals("home", tasks.get(1).tagsCsv);
    }

    @Test
    void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2023-12-31", "Tag1");

        // Edit the task
        api.edit(id, "Updated Title", 1, "2024-01-01", "Tag2");

        // Retrieve the task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert task was updated correctly
        assertEquals(1, tasks.size());
        assertEquals(id, tasks.get(0).id);
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(1, tasks.get(0).priority);
        assertEquals("2024-01-01", tasks.get(0).dueIso);
        assertFalse(tasks.get(0).completed);
        assertEquals("tag2", tasks.get(0).tagsCsv);
    }

    @Test
    void testDeleteTask() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Delete one task
        api.delete(id1);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert only one task remains
        assertEquals(1, tasks.size());
        assertEquals(id2, tasks.get(0).id);
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = api.create("Sample Task", 4, "2023-11-11", "Task");

        // Set task as completed
        api.setCompleted(id, true);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert task is completed
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);

        // Set task as not completed
        api.setCompleted(id, false);

        // List all tasks again
        List<Main.TaskView> tasksNotCompleted = api.list(null, null, null, null, null, null, null);

        // Assert task is not completed
        assertEquals(1, tasksNotCompleted.size());
        assertFalse(tasksNotCompleted.get(0).completed);
    }

    @Test
    void testFilterByCompleted() {
        // Create tasks
        api.create("Completed Task", 1, "2023-12-31", "Completed");
        api.create("Incomplete Task", 2, null, "Incomplete");

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        // Assert only completed task is listed
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);

        // Assert only incomplete task is listed
        assertEquals(1, incompleteTasks.size());
        assertFalse(incompleteTasks.get(0).completed);
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Task A", 1, "2023-12-31", "TagA");
        api.create("Task B", 2, null, "TagB", "TagA");
        api.create("Task C", 3, "2024-01-01", "TagC");

        // List tasks with TagA
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "TagA", null, null, null);

        // Assert tasks with TagA are listed
        assertEquals(2, taggedTasks.size());
        assertTrue(taggedTasks.stream().anyMatch(task -> task.id == 1));
        assertTrue(taggedTasks.stream().anyMatch(task -> task.id == 2));
    }

    @Test
    void testFilterByPriorityRange() {
        // Create tasks
        api.create("Low Priority", 1, "2023-12-31");
        api.create("Medium Priority", 3, null);
        api.create("High Priority", 5, "2024-01-01");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> filteredTasks = api.list(null, 2, 4, null, null, null, null);

        // Assert only medium priority task is listed
        assertEquals(1, filteredTasks.size());
        assertEquals(3, filteredTasks.get(0).priority);
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        api.create("Early Task", 1, "2023-12-31");
        api.create("Middle Task", 2, "2024-01-01");
        api.create("Late Task", 3, "2024-01-15");

        // List tasks due between 2023-12-30 and 2024-01-10
        List<Main.TaskView> filteredTasks = api.list(null, null, null, null, "2024-01-10", "2023-12-30", null);

        // Assert only early and middle tasks are listed
        assertEquals(2, filteredTasks.size());
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == 1));
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == 2));
    }

    @Test
    void testDefaultSorting() {
        // Create tasks
        api.create("Task A", 2, null, "TagA");
        api.create("Task B", 1, "2023-12-31", "TagB");
        api.create("Task C", 2, "2023-12-30", "TagC");
        api.create("Task D", 2, "2023-12-30", "TagD");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks are sorted by dueDate (nulls last), priority (desc), and id (asc)
        assertEquals(4, tasks.size());
        assertEquals(3, tasks.get(0).id); // Task C (2023-12-30, priority 2)
        assertEquals(4, tasks.get(1).id); // Task D (2023-12-30, priority 2)
        assertEquals(2, tasks.get(2).id); // Task B (2023-12-31, priority 1)
        assertEquals(1, tasks.get(3).id); // Task A (null, priority 2)
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 2, null, "TagA");
        api.create("Task B", 1, "2023-12-31", "TagB");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Assert summary is correct
        String expectedSummary = "3|Task A|2|null|false|taga\n2|Task B|1|2023-12-31|false|tagb";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidationFailures() {
        // Assert invalid title throws exception
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 2, null);
        });
        assertEquals("Title cannot be null or blank.", e.getMessage());

        // Assert invalid priority throws exception
        e = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, null);
        });
        assertEquals("Priority must be between 1 and 5.", e.getMessage());

        // Assert invalid date format throws exception
        e = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 2, "invalid-date");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", e.getMessage().substring(0, 37));
    }
}