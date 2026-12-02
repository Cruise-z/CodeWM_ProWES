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
    public void testCreateAndListTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(id1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertFalse(taskA.completed);
        assertEquals("home,urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals(id2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertEquals("", taskB.dueIso);
        assertFalse(taskB.completed);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Initial Title", 1, "2023-12-12", "Tag1");

        api.edit(id, "Updated Title", 5, "2023-12-13", "Tag2");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(id, updatedTask.id);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(5, updatedTask.priority);
        assertEquals("2023-12-13", updatedTask.dueIso);
        assertFalse(updatedTask.completed);
        assertEquals("tag1,tag2", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task to Delete", 2, "2024-02-02", "DeleteMe");

        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Complete Me", 4, "2023-11-11", "Complete");

        api.setCompleted(id, true);

        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(completedTask.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task 1", 1, "2023-01-01");
        api.create("Task 2", 2, "2023-02-02");
        api.setCompleted(2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 1, "2023-01-01", "TagA", "TagB");
        api.create("Task B", 2, "2023-02-02", "TagB");

        List<Main.TaskView> taggedTasks = api.list(null, null, null, "tagB", null, null, null);
        assertEquals(2, taggedTasks.size());

        List<Main.TaskView> specificTaggedTasks = api.list(null, null, null, "tagA", null, null, null);
        assertEquals(1, specificTaggedTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Low Priority", 1, "2023-01-01");
        api.create("High Priority", 5, "2023-02-02");

        List<Main.TaskView> midPriorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertTrue(midPriorityTasks.isEmpty());

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 1, "2023-01-01");
        api.create("Task B", 2, "2023-03-03");

        List<Main.TaskView> tasksInMarch = api.list(null, null, null, null, "2023-03-31", "2023-03-01", null);
        assertEquals(1, tasksInMarch.size());

        List<Main.TaskView> allTasks = api.list(null, null, null, null, "2023-12-31", "2023-01-01", null);
        assertEquals(2, allTasks.size());
    }

    @Test
    public void testSorting() {
        api.create("Task C", 5, "2023-02-02", "TagA");
        api.create("Task B", 4, "2023-02-02", "TagB");
        api.create("Task A", 3, "2023-01-01", "TagA", "TagB");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);
    }

    @Test
    public void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task A|3|2024-01-10|false|home,urgent,work\n2|Task B|5||true|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception;

        exception = assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-10", "Work"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-10", "Work"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task", 0, "2024-01-10", "Work"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task", 6, "2024-01-10", "Work"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task", 3, "invalid-date", "Work"));
        assertEquals("Invalid date format", exception.getMessage());
    }
}