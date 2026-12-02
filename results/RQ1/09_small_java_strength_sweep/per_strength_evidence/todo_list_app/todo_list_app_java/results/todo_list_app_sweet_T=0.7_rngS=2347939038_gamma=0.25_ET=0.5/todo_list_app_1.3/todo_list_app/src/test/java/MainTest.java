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
        api.create("Low Priority", 5, "2024-12-31", "Tag1");
        api.create("High Priority", 1, "2024-01-01", "Tag2");
        api.create("Medium Priority", 3, null, "Tag3");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        assertEquals("High Priority", sortedTasks.get(0).title);
        assertEquals("Medium Priority", sortedTasks.get(1).title);
        assertEquals("Low Priority", sortedTasks.get(2).title);
    }

    @Test
    void testSummarizeTasks() {
        api.create("Task 1", 1, "2024-09-01", "TagA");
        api.create("Task 2", 2, "2024-10-01", "TagB");
        api.create("Task 3", 3, null, "TagA", "TagC");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task 1|1|2024-09-01|false|taga\n" +
                                 "2|Task 2|2|2024-10-01|false|tagb\n" +
                                 "3|Task 3|3||false|taga,tagc";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-01", "Tag");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-01", "Tag");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "Tag");
        });
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage());
    }
}