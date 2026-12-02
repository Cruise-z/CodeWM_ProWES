import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        // Reset the API before each test
        Main.API.reset();
    }

    @Test
    void testCreateAndListTasks() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());

        // Task 1 details
        assertEquals(id1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertFalse(tasks.get(0).completed);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);

        // Task 2 details
        assertEquals(id2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertFalse(tasks.get(1).completed);
        assertEquals(5, tasks.get(1).priority);
        assertNull(tasks.get(1).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);
    }

    @Test
    void testEditTask() {
        // Create a task
        int id = Main.API.create("Initial Title", 2, "2023-12-31", "Tag1");

        // Edit the task
        Main.API.edit(id, "Updated Title", 1, "2024-01-01", "Tag2");

        // List the task
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());

        // Updated task details
        assertEquals(id, tasks.get(0).id);
        assertEquals("Updated Title", tasks.get(0).title);
        assertFalse(tasks.get(0).completed);
        assertEquals(1, tasks.get(0).priority);
        assertEquals("2024-01-01", tasks.get(0).dueIso);
        assertEquals("tag2", tasks.get(0).tagsCsv);
    }

    @Test
    void testDeleteTask() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Delete one task
        Main.API.delete(id1);

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());

        // Task 2 details
        assertEquals(id2, tasks.get(0).id);
        assertEquals("Task B", tasks.get(0).title);
        assertFalse(tasks.get(0).completed);
        assertEquals(5, tasks.get(0).priority);
        assertNull(tasks.get(0).dueIso);
        assertEquals("home", tasks.get(0).tagsCsv);
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = Main.API.create("Sample Task", 4, "2023-11-11", "Task");

        // Mark the task as completed
        Main.API.setCompleted(id, true);

        // List the task
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);

        // Mark the task as not completed
        Main.API.setCompleted(id, false);

        // List the task again
        List<Main.TaskView> tasksNotCompleted = Main.API.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasksNotCompleted.size());
        assertFalse(tasksNotCompleted.get(0).completed);
    }

    @Test
    void testFilterByCompleted() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Mark one task as completed
        Main.API.setCompleted(id1, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        // List not completed tasks
        List<Main.TaskView> notCompletedTasks = Main.API.list(false, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, notCompletedTasks.size());
        assertEquals(id2, notCompletedTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // List tasks with tag "Work"
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "Work", null, null, null);

        // Assertions
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).id);

        // List tasks with tag "Home"
        List<Main.TaskView> homeTasks = Main.API.list(null, null, null, "Home", null, null, null);

        // Assertions
        assertEquals(1, homeTasks.size());
        assertEquals(id2, homeTasks.get(0).id);

        // List tasks with non-existent tag
        List<Main.TaskView> nonExistentTagTasks = Main.API.list(null, null, null, "NonExistentTag", null, null, null);

        // Assertions
        assertEquals(0, nonExistentTagTasks.size());
    }

    @Test
    void testFilterByPriorityRange() {
        // Create tasks
        int id1 = Main.API.create("Task A", 1, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 3, null, "Home");
        int id3 = Main.API.create("Task C", 5, "2023-12-31", "Task");

        // List tasks with priority range 2-4
        List<Main.TaskView> priorityRangeTasks = Main.API.list(null, 2, 4, null, null, null, null);

        // Assertions
        assertEquals(1, priorityRangeTasks.size());
        assertEquals(id2, priorityRangeTasks.get(0).id);

        // List tasks with priority range 1-5
        List<Main.TaskView> fullRangeTasks = Main.API.list(null, 1, 5, null, null, null, null);

        // Assertions
        assertEquals(3, fullRangeTasks.size());

        // List tasks with priority range 6-10
        List<Main.TaskView> outOfRangeTasks = Main.API.list(null, 6, 10, null, null, null, null);

        // Assertions
        assertEquals(0, outOfRangeTasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        int id1 = Main.API.create("Task A", 1, "2023-12-30", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 3, "2024-01-15", null, "Home");
        int id3 = Main.API.create("Task C", 5, "2024-02-15", "Task");

        // List tasks due between 2023-12-30 and 2024-01-15
        List<Main.TaskView> dueBetweenTasks = Main.API.list(null, null, null, null, "2024-01-15", "2023-12-30", null);

        // Assertions
        assertEquals(2, dueBetweenTasks.size());
        assertEquals(id1, dueBetweenTasks.get(0).id);
        assertEquals(id2, dueBetweenTasks.get(1).id);

        // List tasks due before 2023-12-31
        List<Main.TaskView> dueBeforeTasks = Main.API.list(null, null, null, null, "2023-12-31", null, null);

        // Assertions
        assertEquals(1, dueBeforeTasks.size());
        assertEquals(id1, dueBeforeTasks.get(0).id);

        // List tasks due after 2024-01-15
        List<Main.TaskView> dueAfterTasks = Main.API.list(null, null, null, null, null, "2024-01-15", null);

        // Assertions
        assertEquals(2, dueAfterTasks.size());
        assertEquals(id2, dueAfterTasks.get(0).id);
        assertEquals(id3, dueAfterTasks.get(1).id);

        // List tasks with no due date
        List<Main.TaskView> noDueTasks = Main.API.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(3, noDueTasks.size());
    }

    @Test
    void testDefaultSortOrder() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 1, null, "Home");
        Main.API.create("Task C", 2, "2023-12-31", "Task");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Assertions for default sort order: dueDate (asc, nulls last), priority (desc), id (asc)
        assertEquals(3, tasks.size());
        assertEquals("2023-12-31", tasks.get(0).dueIso);
        assertEquals(2, tasks.get(0).priority);
        assertEquals(3, tasks.get(0).id);

        assertEquals("2024-01-10", tasks.get(1).dueIso);
        assertEquals(3, tasks.get(1).priority);
        assertEquals(1, tasks.get(1).id);

        assertNull(tasks.get(2).dueIso);
        assertEquals(1, tasks.get(2).priority);
        assertEquals(2, tasks.get(2).id);
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 1, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize the tasks
        String summary = Main.API.summarize(tasks);

        // Assertions
        assertEquals(
                String.join("\n",
                        "3|Task A|3|2024-01-10|false|urgent,work",
                        "2|Task B|1||false|home"
                ),
                summary
        );
    }

    @Test
    void testValidationRules() {
        // Validate priority range
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 0, null, "Tag");
        });
        assertEquals("Priority must be between 1 and 5.", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 6, null, "Tag");
        });
        assertEquals("Priority must be between 1 and 5.", exception2.getMessage());

        // Validate title non-null and non-blank
        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 1, null, "Tag");
        });
        assertEquals("Title cannot be null or blank.", exception3.getMessage());

        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("   ", 1, null, "Tag");
        });
        assertEquals("Title cannot be null or blank.", exception4.getMessage());

        // Validate date format
        Exception exception5 = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 1, "2023-13-32", "Tag");
        });
        assertEquals("Due date must be in ISO format (yyyy-MM-dd).", exception5.getMessage());

        // Validate tag normalization (trim, lowercase, dedupe)
        int id = Main.API.create("Task A", 1, null, "Tag", "TAG", "  Tag ", "UniqueTag");
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Assertions for tag normalization
        assertEquals(1, tasks.size());
        assertEquals("tag,uniquetag", tasks.get(0).tagsCsv);
    }
}