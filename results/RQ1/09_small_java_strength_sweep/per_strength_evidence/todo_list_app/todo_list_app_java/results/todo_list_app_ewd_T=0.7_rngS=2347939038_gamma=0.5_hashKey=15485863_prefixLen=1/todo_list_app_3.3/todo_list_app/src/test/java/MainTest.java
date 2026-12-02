import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {
    private Main.API api;

    @BeforeEach
    public void setup() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCRUDOperations() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task 2", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        api.edit(taskId1, "Task 1 Updated", null, null, "Work", "Personal");
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task 1 Updated", tasks.stream().filter(task -> task.id == 1).findFirst().get().title);
        assertTrue(tasks.get(0).tagsCsv.contains("personal"));

        api.delete(taskId2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "invalid-date"));

        int taskId = api.create("Task 1", 3, "2024-01-10");
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "", 3, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task 1 Edited", -1, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task 1 Edited", 7, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task 1 Edited", 3, "invalid-date"));

        assertThrows(IllegalArgumentException.class, () -> api.edit(999999, "Task 999999", 3, "2024-01-11"));
    }

    @Test
    public void testFilteringAndSorting() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task 2", 5, null, "Home");
        int taskId3 = api.create("Task 3", 2, "2024-01-11", "Work", "Personal");
        int taskId4 = api.create("Task 4", 4, "2024-01-09", "Home", "Important");

        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks;

        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(1, tasks.stream().filter(task -> task.id == 1).findFirst().get().id);

        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(2, tasks.stream().filter(task -> task.id == 2).findFirst().get().id);

        tasks = api.list(false, 2, 4, "Work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(1, tasks.stream().filter(task -> task.id == 1).findFirst().get().id);

        tasks = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(2, tasks.size());
        assertEquals(1, tasks.stream().filter(task -> task.id == 1).findFirst().get().id);
        assertEquals(3, tasks.stream().filter(task -> task.id == 3).findFirst().get().id);

        tasks = api.list(false, null, null, null, null, "2024-01-09", null);
        assertEquals(2, tasks.size());
        assertEquals(1, tasks.stream().filter(task -> task.id == 1).findFirst().get().id);
        assertEquals(4, tasks.stream().filter(task -> task.id == 4).findFirst().get().id);

        tasks = api.list(false, null, null, null, null, null, "dueasc,priodesc");
        assertEquals(4, tasks.size());
        assertEquals(4, tasks.stream().filter(task -> task.id == 4).findFirst().get().id);
        assertEquals(1, tasks.stream().filter(task -> task.id == 1).findFirst().get().id);
        assertEquals(3, tasks.stream().filter(task -> task.id == 3).findFirst().get().id);
        assertEquals(2, tasks.stream().filter(task -> task.id == 2).findFirst().get().id);
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task 2", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task 1|3|2024-01-10|false|urgent,work\n2|Task 2|5||false|home", summary);

        api.setCompleted(taskId1, true);

        tasks = api.list(true, null, null, null, null, null, null);
        summary = api.summarize(tasks);

        assertEquals("1|Task 1|3|2024-01-10|true|urgent,work", summary);
    }
}