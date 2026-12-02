import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateValidTask() {
        int taskId = api.create("Sample Task", 3, "2023-12-31", "work", "urgent");
        assertNotNull(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Sample Task", task.title);
        assertEquals(3, task.priority);
        assertEquals("2023-12-31", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    public void testCreateInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority Task", 6, "2023-12-31", "work", "urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testCreateInvalidTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 3, "2023-12-31", "work", "urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testCreateInvalidDueDate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 3, "invalid-date", "work", "urgent");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 3, "2023-12-31", "work", "urgent");
        api.edit(taskId, "Updated Title", 5, "2024-01-01", "personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Updated Title", task.title);
        assertEquals(5, task.priority);
        assertEquals("2024-01-01", task.dueIso);
        assertEquals("personal", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 3, "2023-12-31", "work", "urgent");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete This Task", 3, "2023-12-31", "work", "urgent");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testListTasksWithFilters() {
        api.create("Task 1", 3, "2023-12-31", "work", "urgent");
        api.create("Task 2", 5, "2024-01-01", "home", "chores");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, 3, 5, "work", null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Task 1", task.title);
    }

    @Test
    public void testListTasksWithSorting() {
        api.create("Task 1", 3, "2023-12-31", "work", "urgent");
        api.create("Task 2", 5, null, "home", "chores");
        api.create("Task 3", 2, "2023-12-30", "work", "urgent");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        assertEquals("Task 3", tasks.get(0).title);
        assertEquals("Task 1", tasks.get(1).title);
        assertEquals("Task 2", tasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2023-12-31", "work", "urgent");
        api.create("Task 2", 5, null, "home", "chores");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task 1|3|2023-12-31|false|urgent,work\n2|Task 2|5||false|chores,home", summary);
    }
}