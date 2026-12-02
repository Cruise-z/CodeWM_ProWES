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

        // Edit title and priority
        api.edit(taskId, "Updated Title", 4, null, "Tag2");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Title", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("tag1,tag2", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 1, "2024-03-20");
        api.delete(taskId);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete Me", 3, "2024-04-25");
        api.setCompleted(taskId, true);
        Main.TaskView taskView = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Completed Task", 1, "2024-05-30");
        api.setCompleted(1, true);
        api.create("Incomplete Task", 5, "2024-06-30");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Completed Task", completedTasks.get(0).title);
        assertTrue(completedTasks.get(0).completed);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Incomplete Task", incompleteTasks.get(0).title);
        assertFalse(incompleteTasks.get(0).completed);
    }

    @Test
    public void testFilterByTag() {
        api.create("Tagged Task 1", 2, "2024-07-10", "Work");
        api.create("Tagged Task 2", 4, "2024-07-11", "Personal");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Tagged Task 1", workTasks.get(0).title);
        assertEquals("work", workTasks.get(0).tagsCsv);

        List<Main.TaskView> personalTasks = api.list(null, null, null, "personal", null, null, null);
        assertEquals(1, personalTasks.size());
        assertEquals("Tagged Task 2", personalTasks.get(0).title);
        assertEquals("personal", personalTasks.get(0).tagsCsv);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Low Priority Task", 1, "2024-08-15");
        api.create("High Priority Task", 5, "2024-08-16");

        List<Main.TaskView> midPriorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertTrue(midPriorityTasks.isEmpty());

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, allTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task Before", 3, "2024-09-01");
        api.create("Task After", 3, "2024-10-01");
        api.create("Task In Between", 3, "2024-09-15");

        List<Main.TaskView> tasksInBetween = api.list(null, null, null, null, "2024-09-30", "2024-09-10", null);
        assertEquals(1, tasksInBetween.size());
        assertEquals("Task In Between", tasksInBetween.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task C", 3, "2024-11-10");
        api.create("Task A", 5, "2024-11-10");
        api.create("Task B", 5, "2024-11-10");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task B", sortedTasks.get(0).title);
        assertEquals("Task A", sortedTasks.get(1).title);
        assertEquals("Task C", sortedTasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Summary Task 1", 1, "2024-12-01", "Tag1", "Tag2");
        api.create("Summary Task 2", 2, "2024-12-02");
        api.setCompleted(1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Summary Task 1|1|2024-12-01|true|tag1,tag2\n2|Summary Task 2|2|2024-12-02|false|", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date"));

        int validTaskId = api.create("Valid Title", 3, "2024-01-10");
        assertThrows(IllegalArgumentException.class, () -> api.edit(validTaskId, "", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(validTaskId, "Valid Title", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(validTaskId, "Valid Title", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(validTaskId, "Valid Title", 3, "invalid-date"));
    }
}