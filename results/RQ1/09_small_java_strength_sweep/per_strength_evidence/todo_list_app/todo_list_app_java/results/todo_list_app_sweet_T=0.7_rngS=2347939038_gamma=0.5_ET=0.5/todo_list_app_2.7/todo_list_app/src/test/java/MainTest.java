import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.API.reset();
    }

    @Test
    void testCreateValidTask() {
        int id = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Task A", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertTrue(task.tagsCsv.contains("work"));
        assertTrue(task.tagsCsv.contains("urgent"));
        assertFalse(task.completed);
    }

    @Test
    void testCreateInvalidTask() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 6, "invalid-date", "Tag");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank") ||
                   exception.getMessage().contains("Priority must be between 1 and 5") ||
                   exception.getMessage().contains("Invalid date format"));
    }

    @Test
    void testEditTask() {
        int id = Main.API.create("Initial Task", 2, "2024-02-15", "Initial");
        Main.API.edit(id, "Updated Task", 4, "2024-02-16", "Updated");

        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-16", task.dueIso);
        assertTrue(task.tagsCsv.contains("updated"));
    }

    @Test
    void testDeleteTask() {
        int id = Main.API.create("Task to Delete", 1, "2024-03-01");
        Main.API.delete(id);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testSetCompleted() {
        int id = Main.API.create("Complete Task", 3, "2024-04-01");
        Main.API.setCompleted(id, true);

        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertTrue(task.completed);
    }

    @Test
    void testFilterByCompleted() {
        Main.API.create("Completed Task", 2, "2024-05-01");
        Main.API.setCompleted(1, true);
        Main.API.create("Pending Task", 2, "2024-05-02");

        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    void testFilterByTag() {
        Main.API.create("Tagged Task 1", 2, "2024-06-01", "TagA", "TagB");
        Main.API.create("Tagged Task 2", 2, "2024-06-02", "TagB");
        Main.API.create("Untagged Task", 2, "2024-06-03");

        List<Main.TaskView> filteredTasks = Main.API.list(null, null, null, "tagb", null, null, null);
        assertEquals(2, filteredTasks.size());
    }

    @Test
    void testFilterByPriorityRange() {
        Main.API.create("Low Priority", 1, "2024-07-01");
        Main.API.create("Medium Priority", 3, "2024-07-02");
        Main.API.create("High Priority", 5, "2024-07-03");

        List<Main.TaskView> filteredTasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Medium Priority", filteredTasks.get(0).title);
    }

    @Test
    void testFilterByDueBounds() {
        Main.API.create("Past Due", 2, "2024-08-01");
        Main.API.create("Due Now", 2, "2024-08-02");
        Main.API.create("Future Due", 2, "2024-08-03");

        List<Main.TaskView> filteredTasks = Main.API.list(null, null, null, null, "2024-08-02", "2024-08-02", null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Due Now", filteredTasks.get(0).title);
    }

    @Test
    void testSortingDefault() {
        Main.API.create("Task C", 2, "2024-09-02", "Tag1");
        Main.API.create("Task A", 4, null, "Tag2");
        Main.API.create("Task B", 2, "2024-09-01", "Tag3");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("Task B", tasks.get(0).title);
        assertEquals("Task C", tasks.get(1).title);
        assertEquals("Task A", tasks.get(2).title);
    }

    @Test
    void testSummarize() {
        Main.API.create("Summary Task 1", 2, "2024-10-01", "TagA");
        Main.API.create("Summary Task 2", 4, null, "TagB");
        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Summary Task 1|2|2024-10-01|false|taga\n2|Summary Task 2|4||true|tagb";
        assertEquals(expectedSummary, summary);
    }
}