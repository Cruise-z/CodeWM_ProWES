import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateAndListTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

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
        int id = api.create("Initial Title", 1, "2024-01-01", "Initial Tag");

        api.edit(id, "Updated Title", 2, "2024-02-01", "Updated Tag");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Title", task.title);
        assertEquals(2, task.priority);
        assertEquals("2024-02-01", task.dueIso);
        assertEquals("updated tag", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = api.create("Task to Delete", 4, "2024-03-01", "Delete Me");

        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Complete Me", 3, "2024-04-01", "Complete");

        api.setCompleted(id, true);

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(task.completed);
    }

    @Test
    void testFilterTasks() {
        api.create("Task 1", 1, "2024-05-01", "Tag1");
        api.create("Task 2", 2, "2024-06-01", "Tag2");
        api.create("Task 3", 3, "2024-07-01", "Tag1");

        List<Main.TaskView> filteredTasks = api.list(null, 2, 3, "tag1", "2024-08-01", "2024-04-01", null);

        assertEquals(2, filteredTasks.size());
        assertEquals("Task 1", filteredTasks.get(0).title);
        assertEquals("Task 3", filteredTasks.get(1).title);
    }

    @Test
    void testSortTasks() {
        api.create("Task 1", 3, "2024-07-01", "Tag1");
        api.create("Task 2", 2, "2024-06-01", "Tag2");
        api.create("Task 3", 3, "2024-06-01", "Tag3");
        api.create("Task 4", 4, null, "Tag4");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, sortedTasks.size());
        assertEquals("Task 2", sortedTasks.get(0).title);
        assertEquals("Task 3", sortedTasks.get(1).title);
        assertEquals("Task 1", sortedTasks.get(2).title);
        assertEquals("Task 4", sortedTasks.get(3).title);
    }

    @Test
    void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home", summary);
    }

    @Test
    void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Tag"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-01-10", "Tag"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2024-01-10", "Tag"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date", "Tag"));
    }
}