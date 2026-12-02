import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Personal");
        api.create("Task D", 1, "2024-01-09", "Work", "Project");
        api.create("Task E", 4, "2024-01-09", "Home", "Chores");
        api.create("Task F", 5, "2024-01-09", "Work", "Meeting");
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[0]);
        // Since Main.main does nothing, we just assert true to confirm it runs without errors.
        assertTrue(true);
    }

    @Test
    public void testCrudOperations() {
        assertEquals(6, api.list(null, null, null, null, null, null, null).size());

        int newTaskId = api.create("Task G", 5, "2024-01-11", "Work", "Research");
        assertEquals(7, api.list(null, null, null, null, null, null, null).size());

        api.edit(newTaskId, "Task G Updated", 4, "2024-01-12", "Work", "Research", "Updated");
        List<Main.TaskView> updatedTask = api.list(null, 4, 4, "updated", null, null, null);
        assertEquals(1, updatedTask.size());
        assertEquals("Task G Updated", updatedTask.get(0).title);

        api.delete(newTaskId);
        assertEquals(6, api.list(null, null, null, null, null, null, null).size());
    }

    @Test
    public void testCompletionAndFilters() {
        api.setCompleted(2, true);
        api.setCompleted(4, true);

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(6, allTasks.size());

        List<Main.TaskView> completedTasks = api.list(Boolean.TRUE, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);
        assertEquals(4, completedTasks.get(1).id);

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(4, workTasks.size());
        for (Main.TaskView task : workTasks) {
            assertTrue(task.tagsCsv.contains("work"));
        }

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());
        for (Main.TaskView task : highPriorityTasks) {
            assertTrue(task.priority >= 4);
        }

        List<Main.TaskView> dueOnJan9Tasks = api.list(null, null, null, null, "2024-01-09", "2024-01-09", null);
        assertEquals(4, dueOnJan9Tasks.size());
        for (Main.TaskView task : dueOnJan9Tasks) {
            assertEquals("2024-01-09", task.dueIso);
        }
    }

    @Test
    public void testSorting() {
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("2024-01-09", tasks.get(0).dueIso);
        assertEquals(5, tasks.get(0).priority);
        assertEquals(4, tasks.get(0).id);  // Task D

        assertEquals("2024-01-09", tasks.get(1).dueIso);
        assertEquals(4, tasks.get(1).priority);
        assertEquals(6, tasks.get(1).id);  // Task E

        assertEquals("2024-01-09", tasks.get(2).dueIso);
        assertEquals(4, tasks.get(2).priority);
        assertEquals(7, tasks.get(2).id);  // Task E

        assertEquals("2024-01-09", tasks.get(3).dueIso);
        assertEquals(2, tasks.get(3).priority);
        assertEquals(3, tasks.get(3).id);  // Task C

        assertEquals("2024-01-10", tasks.get(4).dueIso);
        assertEquals(3, tasks.get(4).priority);
        assertEquals(1, tasks.get(4).id);  // Task A

        assertNull(tasks.get(5).dueIso);
        assertEquals(5, tasks.get(5).priority);
        assertEquals(2, tasks.get(5).id);  // Task B
    }

    @Test
    public void testSummarize() {
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);
        String expectedSummary =
                "1|Task A|3|2024-01-10|false|work,urgent\n" +
                "2|Task B|5|null|true|home\n" +
                "3|Task C|2|2024-01-09|false|work,personal\n" +
                "4|Task D|1|2024-01-09|true|work,project\n" +
                "5|Task E|4|2024-01-09|false|home,chores\n" +
                "6|Task F|5|2024-01-09|false|work,meeting";

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-01", "Invalid");
        });
        assertEquals("Title cannot be null or empty.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task X", 6, "2024-01-01", "Invalid");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task X", 3, "invalid-date", "Invalid");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Nonexistent Task", 3, "2024-01-01", "Invalid");
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.update(new Main.Task(999, "Nonexistent Task", false, 3, null, new TreeSet<>()));
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(999);
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(999, true);
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());

        api.create("Task Y", 5, null, "Valid");
        api.edit(7, null, null, null);
        assertEquals("Task Y", api.list(null, null, null, null, null, null, null).get(6).title);
    }
}