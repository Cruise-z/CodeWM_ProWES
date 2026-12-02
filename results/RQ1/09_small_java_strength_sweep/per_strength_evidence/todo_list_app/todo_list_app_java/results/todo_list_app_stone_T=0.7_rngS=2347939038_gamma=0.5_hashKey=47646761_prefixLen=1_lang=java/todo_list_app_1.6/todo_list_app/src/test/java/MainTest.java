import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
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
    public void testCreateTaskWithValidData() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Task A", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testEditTaskWithValidData() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Updated Task A", 5, "2024-01-15", "Home", "Updated");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertEquals("home,updated,work", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(taskId);
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertTrue(taskViews.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(taskId, true);
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId2, true);
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        List<Main.TaskView> taskViews = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        List<Main.TaskView> taskViews = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-20", "Home");
        List<Main.TaskView> taskViews = api.list(null, null, null, null, "2024-01-15", "2024-01-05", null);
        assertEquals(1, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 3, "2024-01-05", "Personal");
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals("Task C", taskViews.get(0).title);
        assertEquals("Task A", taskViews.get(1).title);
        assertEquals("Task B", taskViews.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|true|home", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work", "Urgent"));
    }
}