import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
    }

    @Test
    public void testCreateAndGetTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("task a", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("urgent,work", taskView.tagsCsv);

        id = api.create("Task B", 5, null, "Home");
        taskView = api.list(null, null, null, null, null, null, null).get(1);
        assertEquals(id, taskView.id);
        assertEquals("task b", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals(null, taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("home", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Initial Title", 4, "2024-02-15", "Tag1");
        api.edit(id, "Updated Title", 2, "2024-02-20", "Tag1", "Tag2");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("updated title", taskView.title);
        assertEquals(2, taskView.priority);
        assertEquals("2024-02-20", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("tag1,tag2", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task to Delete", 3, "2024-02-20");
        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Complete Me", 4, "2024-02-20");
        api.setCompleted(id, true);
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);

        api.setCompleted(id, false);
        taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertFalse(taskView.completed);
    }

    @Test
    public void testFiltering() {
        api.create("Task A", 4, "2024-02-20", "TagA");
        api.create("Task B", 2, "2024-02-25", "TagB");
        api.create("Completed Task", 3, "2024-02-30", "TagA");
        api.setCompleted(3, true);

        // Filter by completed
        List<Main.TaskView> filteredTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, filteredTasks.size());

        // Filter by tag
        filteredTasks = api.list(null, null, null, "TagA", null, null, null);
        assertEquals(2, filteredTasks.size());

        // Filter by priority range
        filteredTasks = api.list(null, 3, 4, null, null, null, null);
        assertEquals(2, filteredTasks.size());

        // Filter by due bounds
        filteredTasks = api.list(null, null, null, null, "2024-02-31", "2024-02-24", null);
        assertEquals(2, filteredTasks.size());

        // Filter multiple conditions
        filteredTasks = api.list(null, 4, 4, "TagA", "2024-02-31", "2024-02-19", null);
        assertEquals(1, filteredTasks.size());
    }

    @Test
    public void testSorting() {
        api.create("Z Task", 4, "2024-02-31");
        api.create("Y Task", 4, "2024-02-31");
        api.create("X Task", 4, null);
        api.create("W Task", 4, null);
        api.create("V Task", 4, "2024-02-31");

        // No sortSpec should use default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("x task", sortedTasks.get(0).title);
        assertEquals("w task", sortedTasks.get(1).title);
        assertEquals("v task", sortedTasks.get(2).title);
        assertEquals("y task", sortedTasks.get(3).title);
        assertEquals("z task", sortedTasks.get(4).title);
    }

    @Test
    public void testSummarize() {
        api.create("Summary Task 1", 4, "2024-02-31", "TagA", "TagB");
        api.create("Summary Task 2", 3, null, "TagA");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expected = "1|summary task 1|4|2024-02-31|false|taga,tagb\n" +
                          "2|summary task 2|3||true|taga";
        assertEquals(expected, summary);
    }

    @Test
    public void testValidation() {
        // Invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority Task", 6, "2024-02-31"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority Task", 0, "2024-02-31"));

        // Invalid date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 4, "invalid-date"));

        // Tag normalization
        int id = api.create("Normalize Tags Task", 4, "2024-02-31", " TAG1 ", "Tag1", " TAG2 ");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("tag1,tag2", taskView.tagsCsv);

        // Trim title and convert to lowercase
        id = api.create("   Title Task  ", 4, "2024-02-31");
        taskView = api.list(null, null, null, null, null, null, null).get(1);
        assertEquals("title task", taskView.title);
    }

    @Test
    public void testReset() {
        api.create("Task Before Reset", 4, "2024-02-31");
        api.reset();

        // After reset, list should be empty
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }
}