import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset(); // Reset the state before each test
    }

    @Test
    void testCreateAndListTasks() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert task details
        assertEquals(2, tasks.size());
        assertEquals(taskId1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);
        assertFalse(tasks.get(0).completed);

        assertEquals(taskId2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertNull(tasks.get(1).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);
        assertFalse(tasks.get(1).completed);
    }

    @Test
    void testEditTask() {
        // Create a task
        int taskId = api.create("Initial Title", 2, "2023-12-01", "Tag1");

        // Edit the task
        api.edit(taskId, "Updated Title", 4, "2023-12-15", "Tag2");

        // Retrieve and assert the updated task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(taskId, tasks.get(0).id);
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2023-12-15", tasks.get(0).dueIso);
        assertEquals("tag2", tasks.get(0).tagsCsv);
    }

    @Test
    void testDeleteTask() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Delete one task
        api.delete(taskId1);

        // List remaining tasks and assert
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(taskId2, tasks.get(0).id);
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        // Mark task as completed
        api.setCompleted(taskId, true);

        // Retrieve and assert the completed task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);

        // Mark task as not completed
        api.setCompleted(taskId, false);

        // Retrieve and assert the task is not completed
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertFalse(tasks.get(0).completed);
    }

    @Test
    void testFilterByCompleted() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // List non-completed tasks
        List<Main.TaskView> nonCompletedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, nonCompletedTasks.size());
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List tasks with tag "work"
        List<Main.TaskView> tasksWithTagWork = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, tasksWithTagWork.size());

        // List tasks with tag "home"
        List<Main.TaskView> tasksWithTagHome = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, tasksWithTagHome.size());
    }

    @Test
    void testFilterByPriorityRange() {
        // Create tasks
        api.create("Task A", 1, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 3, null, "Home");
        api.create("Task C", 5, "2024-02-15", "Personal");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> tasksInPriorityRange = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, tasksInPriorityRange.size());
        assertEquals("Task B", tasksInPriorityRange.get(0).title);
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        api.create("Task A", 1, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 3, null, "Home");
        api.create("Task C", 5, "2024-02-15", "Personal");

        // List tasks due between 2024-01-01 and 2024-01-31
        List<Main.TaskView> tasksInDueBounds = api.list(null, null, null, null, "2024-01-31", "2024-01-01", null);
        assertEquals(1, tasksInDueBounds.size());
        assertEquals("Task A", tasksInDueBounds.get(0).title);
    }

    @Test
    void testSortTasks() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-10", "Personal");

        // List and assert default sort order (due date ascending, nulls last, then priority descending, then id ascending)
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task C", tasks.get(0).title); // Same due date, higher priority
        assertEquals("Task A", tasks.get(1).title); // Same due date, lower priority
        assertEquals("Task B", tasks.get(2).title); // No due date, last
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List tasks and generate summary
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Assert summary format and content
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Test invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));

        // Test invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work"));

        // Test invalid date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work"));
    }
}