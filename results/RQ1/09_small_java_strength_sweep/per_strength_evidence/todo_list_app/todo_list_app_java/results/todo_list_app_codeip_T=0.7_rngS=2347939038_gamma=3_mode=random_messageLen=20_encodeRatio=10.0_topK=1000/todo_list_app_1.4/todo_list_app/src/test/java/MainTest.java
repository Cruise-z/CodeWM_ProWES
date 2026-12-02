import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
    public void testCreateTask() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);

        int taskId2 = api.create("Task B", 5, null, "Home");
        assertEquals(2, taskId2);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 2, "2024-02-15", "Tag1");

        // Edit all fields
        api.edit(taskId, "Updated Title", 4, "2024-03-15", "Tag2");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-03-15", updatedTask.dueIso);
        assertEquals("tag2", updatedTask.tagsCsv);

        // Edit partial fields
        api.edit(taskId, null, 3, null, "Tag3");
        updatedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(3, updatedTask.priority);
        assertEquals("2024-03-15", updatedTask.dueIso);
        assertEquals("tag3", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task C", 1, "2024-04-10", "Cleanup");
        assertFalse(api.list(null, null, null, null, null, null, null).isEmpty());

        api.delete(taskId);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task D", 5, "2024-05-10", "Important");
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertFalse(task.completed);

        api.setCompleted(taskId, true);
        task = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testListTasksWithFiltersAndSorting() {
        api.create("Task E", 2, "2024-06-10", "Work");
        api.create("Task F", 3, "2024-06-11", "Personal");
        api.create("Task G", 4, "2024-06-12", "Work");
        api.setCompleted(2, true);

        // List all incomplete tasks with priority >= 3
        List<Main.TaskView> tasks = api.list(false, 3, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task G", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-06-12", tasks.get(0).dueIso);
        assertEquals("work", tasks.get(0).tagsCsv);

        // List all tasks with tag 'Work'
        tasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task E", tasks.get(0).title);
        assertEquals("Task G", tasks.get(1).title);

        // List all tasks with due date before 2024-06-12
        tasks = api.list(null, null, null, null, "2024-06-11", null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task E", tasks.get(0).title);
        assertEquals("Task F", tasks.get(1).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task H", 5, "2024-07-10", "Urgent");
        api.create("Task I", 3, "2024-07-11", "Important", "Work");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task H|5|2024-07-10|false|urgent\n2|Task I|3|2024-07-11|true|important,work", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-08-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-08-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task J", 0, "2024-08-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task K", 6, "2024-08-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task L", 3, "invalid-date"));
    }
}