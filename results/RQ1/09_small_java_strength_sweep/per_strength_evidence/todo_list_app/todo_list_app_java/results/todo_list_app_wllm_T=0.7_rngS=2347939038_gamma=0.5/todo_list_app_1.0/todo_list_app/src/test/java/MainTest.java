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
        int id = api.create("Initial Title", 2, "2024-01-15", "Initial Tag");

        api.edit(id, "Updated Title", 4, "2024-02-15", "Updated Tag");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(id, updatedTask.id);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(false, updatedTask.completed);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-15", updatedTask.dueIso);
        assertEquals("updated tag", updatedTask.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = api.create("Task to Delete", 1, "2024-01-01", "Delete Tag");

        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Complete This Task", 3, "2024-01-12", "Complete Tag");

        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView completedTask = tasks.get(0);
        assertEquals(id, completedTask.id);
        assertEquals("Complete This Task", completedTask.title);
        assertEquals(true, completedTask.completed);
        assertEquals(3, completedTask.priority);
        assertEquals("2024-01-12", completedTask.dueIso);
        assertEquals("complete tag", completedTask.tagsCsv);
    }

    @Test
    void testFilterByCompleted() {
        int id1 = api.create("Completed Task", 4, "2024-02-01", "Completed Tag");
        api.setCompleted(id1, true);
        int id2 = api.create("Pending Task", 2, "2024-02-02", "Pending Tag");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(id2, pendingTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        int id1 = api.create("Task with Tag1", 3, "2024-02-01", "Tag1");
        int id2 = api.create("Task with Tag2", 2, "2024-02-02", "Tag2");

        List<Main.TaskView> tasksWithTag1 = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(1, tasksWithTag1.size());
        assertEquals(id1, tasksWithTag1.get(0).id);

        List<Main.TaskView> tasksWithTag2 = api.list(null, null, null, "tag2", null, null, null);
        assertEquals(1, tasksWithTag2.size());
        assertEquals(id2, tasksWithTag2.get(0).id);
    }

    @Test
    void testFilterByPriorityRange() {
        int id1 = api.create("Low Priority", 1, "2024-02-01", "Low");
        int id2 = api.create("High Priority", 5, "2024-02-02", "High");

        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals(id1, lowPriorityTasks.get(0).id);

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(id2, highPriorityTasks.get(0).id);
    }

    @Test
    void testFilterByDueBounds() {
        int id1 = api.create("Past Due", 2, "2024-01-01", "Past");
        int id2 = api.create("Current", 3, "2024-02-01", "Current");
        int id3 = api.create("Future Due", 4, "2024-03-01", "Future");

        List<Main.TaskView> tasksBeforeFeb15 = api.list(null, null, null, null, "2024-02-15", null, null);
        assertEquals(2, tasksBeforeFeb15.size());
        assertTrue(tasksBeforeFeb15.stream().anyMatch(task -> task.id == id1));
        assertTrue(tasksBeforeFeb15.stream().anyMatch(task -> task.id == id2));

        List<Main.TaskView> tasksAfterJan15 = api.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(2, tasksAfterJan15.size());
        assertTrue(tasksAfterJan15.stream().anyMatch(task -> task.id == id2));
        assertTrue(tasksAfterJan15.stream().anyMatch(task -> task.id == id3));
    }

    @Test
    void testSortTasks() {
        int id1 = api.create("Task C", 3, "2024-01-15", "Tag3");
        int id2 = api.create("Task A", 4, "2024-01-10", "Tag1");
        int id3 = api.create("Task B", 4, "2024-01-10", "Tag2");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());

        assertEquals(id2, sortedTasks.get(0).id); // Higher priority
        assertEquals(id3, sortedTasks.get(1).id); // Same priority, lower id
        assertEquals(id1, sortedTasks.get(2).id); // Lower priority
    }

    @Test
    void testSummarizeTasks() {
        int id1 = api.create("Task X", 2, "2024-02-01", "TagX");
        api.setCompleted(id1, true);
        int id2 = api.create("Task Y", 3, null, "TagY");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task X|2|2024-02-01|true|tagx\n2|Task Y|3||false|tagy";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-02-01", "Tag");
        });
        assertEquals("Title cannot be null or empty", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-02-01", "Tag");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "Tag");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}