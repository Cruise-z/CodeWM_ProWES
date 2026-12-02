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

        Main.TaskView taskA = tasks.get(0);
        assertEquals(id1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(false, taskA.completed);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals(id2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(false, taskB.completed);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id = api.create("Initial Title", 2, "2024-01-15", "Tag1", "Tag2");

        api.edit(id, "Updated Title", 4, "2024-02-15", "NewTag1", "NewTag2");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(id, updatedTask.id);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-15", updatedTask.dueIso);
        assertEquals("newtag1,newtag2", updatedTask.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = api.create("Task To Delete", 1, "2024-01-20", "Temp");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Complete Me", 5, "2024-01-25", "Important");
        api.setCompleted(id, true);

        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.completed);
    }

    @Test
    void testFilterByCompleted() {
        int id1 = api.create("Task 1", 3, "2024-02-01");
        int id2 = api.create("Task 2", 4, "2024-02-02");

        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(id2, pendingTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        int id1 = api.create("Task 1", 2, "2024-02-03", "TagA");
        int id2 = api.create("Task 2", 2, "2024-02-04", "TagB");

        List<Main.TaskView> taggedATasks = api.list(null, null, null, "taga", null, null, null);
        assertEquals(1, taggedATasks.size());
        assertEquals(id1, taggedATasks.get(0).id);

        List<Main.TaskView> taggedBTasks = api.list(null, null, null, "tagb", null, null, null);
        assertEquals(1, taggedBTasks.size());
        assertEquals(id2, taggedBTasks.get(0).id);
    }

    @Test
    void testFilterByPriorityRange() {
        int id1 = api.create("Task 1", 1, "2024-02-05");
        int id2 = api.create("Task 2", 3, "2024-02-06");
        int id3 = api.create("Task 3", 5, "2024-02-07");

        List<Main.TaskView> priority1to3Tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, priority1to3Tasks.size());

        List<Main.TaskView> priority4to5Tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, priority4to5Tasks.size());
        assertEquals(id3, priority4to5Tasks.get(0).id);
    }

    @Test
    void testFilterByDueBounds() {
        int id1 = api.create("Task 1", 2, "2024-02-08");
        int id2 = api.create("Task 2", 2, "2024-02-10");
        int id3 = api.create("Task 3", 2, "2024-02-12");

        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-02-10", null, null);
        assertEquals(2, dueBeforeTasks.size());

        List<Main.TaskView> dueAfterTasks = api.list(null, null, null, null, null, "2024-02-10", null);
        assertEquals(2, dueAfterTasks.size());

        List<Main.TaskView> betweenTasks = api.list(null, null, null, null, "2024-02-11", "2024-02-11", null);
        assertTrue(betweenTasks.isEmpty());
    }

    @Test
    void testSortDefault() {
        int id1 = api.create("Task A", 3, "2024-02-15", "TagA");
        int id2 = api.create("Task B", 2, "2024-02-15", "TagB");
        int id3 = api.create("Task C", 3, null, "TagC");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(id3, tasks.get(0).id); // Null due dates last
        assertEquals(id2, tasks.get(1).id); // Lower priority comes later
        assertEquals(id1, tasks.get(2).id); // Higher id comes later within same priority
    }

    @Test
    void testSummarize() {
        int id1 = api.create("Task A", 3, "2024-02-20", "TagA");
        int id2 = api.create("Task B", 2, "2024-02-21", "TagB");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-02-20|false|taga\n2|Task B|2|2024-02-21|false|tagb", summary);
    }

    @Test
    void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-02-25"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2024-02-25"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-02-25"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date"));
        assertEquals("Invalid date format. Expected yyyy-MM-dd", exception.getMessage());
    }
}