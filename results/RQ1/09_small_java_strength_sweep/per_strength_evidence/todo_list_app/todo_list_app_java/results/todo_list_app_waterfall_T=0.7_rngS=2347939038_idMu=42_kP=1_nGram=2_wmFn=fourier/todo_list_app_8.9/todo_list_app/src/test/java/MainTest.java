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
        int id = api.create("Initial Title", 2, "2023-12-31", "Tag1", "Tag2");

        // Edit the task
        api.edit(id, "Updated Title", 5, "2024-01-01", "Tag1", "Tag3");

        // List the task to check if it's updated
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert the task is updated correctly
        assertEquals(1, tasks.size());
        assertEquals(id, tasks.get(0).id);
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(5, tasks.get(0).priority);
        assertEquals("2024-01-01", tasks.get(0).dueIso);
        assertFalse(tasks.get(0).completed);
        assertEquals("tag1,tag3", tasks.get(0).tagsCsv);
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
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Set one task as completed
        api.setCompleted(id1, true);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert the task is completed
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == id1 && task.completed));
        assertFalse(tasks.stream().anyMatch(task -> task.id == id2 && task.completed));
    }

    @Test
    void testFilterByCompleted() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // Set one task as completed
        api.setCompleted(2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        // Assert only the completed task is listed
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);

        // Assert only the incomplete task is listed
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

        // Assert only the task with tag "work" is listed
        assertEquals(1, tasksWithTagWork.size());
        assertEquals(1, tasksWithTagWork.get(0).id);

        // List tasks with tag "home"
        List<Main.TaskView> tasksWithTagHome = api.list(null, null, null, "home", null, null, null);

        // Assert only the task with tag "home" is listed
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

        // Assert only the task with priority 3 is listed
        assertEquals(1, tasksInPriorityRange.size());
        assertEquals(2, tasksInPriorityRange.get(0).id);

        // List tasks with priority less than or equal to 1
        List<Main.TaskView> tasksWithMaxPriorityOne = api.list(null, null, 1, null, null, null, null);

        // Assert only the task with priority 1 is listed
        assertEquals(1, tasksWithMaxPriorityOne.size());
        assertEquals(1, tasksWithMaxPriorityOne.get(0).id);

        // List tasks with priority greater than or equal to 5
        List<Main.TaskView> tasksWithMinPriorityFive = api.list(null, 5, null, null, null, null, null);

        // Assert only the task with priority 5 is listed
        assertEquals(1, tasksWithMinPriorityFive.size());
        assertEquals(3, tasksWithMinPriorityFive.get(0).id);
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        api.create("Task A", 1, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 3, null, "Home");
        api.create("Task C", 5, "2024-01-15", "Study");

        // List tasks due on or before January 11, 2024
        List<Main.TaskView> tasksDueBeforeJan11 = api.list(null, null, null, null, "2024-01-11", null, null);

        // Assert tasks A and B are listed
        assertEquals(2, tasksDueBeforeJan11.size());

        // List tasks due on or after January 11, 2024
        List<Main.TaskView> tasksDueAfterJan11 = api.list(null, null, null, null, null, "2024-01-11", null);

        // Assert tasks A, C, and B are listed
        assertEquals(3, tasksDueAfterJan11.size());

        // List tasks due between January 11, 2024 and January 15, 2024
        List<Main.TaskView> tasksDueBetweenDates = api.list(null, null, null, null, "2024-01-15", "2024-01-11", null);

        // Assert tasks A, C, and B are listed
        assertEquals(3, tasksDueBetweenDates.size());
    }

    @Test
    void testDefaultSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 1, null, "Home");
        api.create("Task C", 2, "2024-01-15", "Study");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks are sorted by dueDate (nulls last), priority (desc), and id (asc)
        assertEquals(3, tasks.size());
        assertEquals(2, tasks.get(0).id); // Null dueDate should be last, but higher priority
        assertEquals(1, tasks.get(1).id); // Earlier dueDate and lower priority
        assertEquals(3, tasks.get(2).id); // Later dueDate and lowest priority
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 1, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Assert the summary is correct
        String expectedSummary = "2|Task B|1|null|false|home\n1|Task A|3|2024-01-10|false|urgent,work";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Validate title
        Exception exceptionTitle = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank.", exceptionTitle.getMessage());

        // Validate priority
        Exception exceptionPriorityLow = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exceptionPriorityLow.getMessage());

        Exception exceptionPriorityHigh = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exceptionPriorityHigh.getMessage());

        // Validate dueDate
        Exception exceptionDate = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "2024-13-10", "Work", "Urgent");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exceptionDate.getMessage());

        // Validate tag normalization
        List<Main.TaskView> tasks = api.create("Task A", 3, "2024-01-10", " Work ", " Urgent ").tagsCsv;
        assertEquals("urgent,work", tasks);
    }
}