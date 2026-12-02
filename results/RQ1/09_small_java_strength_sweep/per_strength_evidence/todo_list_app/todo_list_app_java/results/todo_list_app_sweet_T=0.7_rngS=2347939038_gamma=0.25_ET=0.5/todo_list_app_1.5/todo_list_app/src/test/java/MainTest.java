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
        assertFalse(task.completed);
        assertEquals("updated tag", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = api.create("Task to Delete", 4, "2024-03-01", "Delete Tag");

        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Complete Me", 3, "2024-04-01", "Complete Tag");

        api.setCompleted(id, true);

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(task.completed);
    }

    @Test
    void testFilterByCompleted() {
        int id1 = api.create("Completed Task", 4, "2024-05-01", "Complete");
        api.setCompleted(id1, true);
        int id2 = api.create("Pending Task", 3, "2024-06-01", "Pending");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(id2, pendingTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        int id1 = api.create("Tagged Task 1", 4, "2024-07-01", "Tag1", "Tag2");
        int id2 = api.create("Tagged Task 2", 3, "2024-08-01", "Tag2", "Tag3");

        List<Main.TaskView> tasksWithTag1 = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(1, tasksWithTag1.size());
        assertEquals(id1, tasksWithTag1.get(0).id);

        List<Main.TaskView> tasksWithTag2 = api.list(null, null, null, "tag2", null, null, null);
        assertEquals(2, tasksWithTag2.size());

        List<Main.TaskView> tasksWithTag3 = api.list(null, null, null, "tag3", null, null, null);
        assertEquals(1, tasksWithTag3.size());
        assertEquals(id2, tasksWithTag3.get(0).id);
    }

    @Test
    void testFilterByPriorityRange() {
        int id1 = api.create("Low Priority", 1, "2024-09-01", "Low");
        int id2 = api.create("Medium Priority", 3, "2024-10-01", "Medium");
        int id3 = api.create("High Priority", 5, "2024-11-01", "High");

        List<Main.TaskView> mediumHighTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, mediumHighTasks.size());
        assertEquals(id2, mediumHighTasks.get(0).id);
        assertEquals(id3, mediumHighTasks.get(1).id);

        List<Main.TaskView> lowTasks = api.list(null, 1, 1, null, null, null, null);
        assertEquals(1, lowTasks.size());
        assertEquals(id1, lowTasks.get(0).id);
    }

    @Test
    void testFilterByDueBounds() {
        int id1 = api.create("Due Soon", 2, "2024-12-01", "Soon");
        int id2 = api.create("Over Due", 4, "2023-12-01", "Over");
        int id3 = api.create("Not Due Yet", 3, "2025-12-01", "Later");

        List<Main.TaskView> tasksIn2024 = api.list(null, null, null, null, "2024-12-31", "2024-01-01", null);
        assertEquals(1, tasksIn2024.size());
        assertEquals(id1, tasksIn2024.get(0).id);

        List<Main.TaskView> tasksBefore2024 = api.list(null, null, null, null, "2023-12-31", null, null);
        assertEquals(1, tasksBefore2024.size());
        assertEquals(id2, tasksBefore2024.get(0).id);

        List<Main.TaskView> tasksAfter2024 = api.list(null, null, null, null, null, "2024-12-31", null);
        assertEquals(1, tasksAfter2024.size());
        assertEquals(id3, tasksAfter2024.get(0).id);
    }

    @Test
    void testSortTasks() {
        int id1 = api.create("Task C", 3, "2024-01-10", "Tag1");
        int id2 = api.create("Task A", 5, "2024-01-10", "Tag2");
        int id3 = api.create("Task B", 4, null, "Tag3");
        int id4 = api.create("Task D", 4, "2024-01-10", "Tag4");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, sortedTasks.size());
        assertEquals(id3, sortedTasks.get(0).id); // Null due date comes first
        assertEquals(id2, sortedTasks.get(1).id); // Higher priority
        assertEquals(id1, sortedTasks.get(2).id); // Lower priority
        assertEquals(id4, sortedTasks.get(3).id); // Same priority, lower id
    }

    @Test
    void testSummarizeTasks() {
        int id1 = api.create("Summary Task 1", 3, "2024-01-10", "Tag1", "Tag2");
        int id2 = api.create("Summary Task 2", 5, null, "Tag3");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "3|Summary Task 1|3|2024-01-10|false|tag1,tag2\n" +
                               "4|Summary Task 2|5||false|tag3";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Tag");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-10", "Tag");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "Tag");
        });
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage());
    }
}