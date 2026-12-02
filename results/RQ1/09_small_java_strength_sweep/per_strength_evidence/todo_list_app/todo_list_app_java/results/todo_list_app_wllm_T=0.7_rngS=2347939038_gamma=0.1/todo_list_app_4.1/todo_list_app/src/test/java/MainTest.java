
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
    public void testCreateTaskWithValidInput() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertNotNull(api.findById(id));

        id = api.create("Task B", 5, null, "Home");
        assertNotNull(api.findById(id));

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals("Task A", taskA.getTitle());
        assertEquals(3, taskA.getPriority());
        assertEquals(LocalDate.parse("2024-01-10"), LocalDate.parse(taskA.getDueIso()));
        assertTrue(taskA.getTagsCsv().contains("work"));
        assertTrue(taskA.getTagsCsv().contains("urgent"));

        Main.TaskView taskB = tasks.get(1);
        assertEquals("Task B", taskB.getTitle());
        assertEquals(5, taskB.getPriority());
        assertNull(taskB.getDueIso());
        assertTrue(taskB.getTagsCsv().contains("home"));
    }

    @Test
    public void testEditTaskWithValidInput() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertNotNull(api.findById(id));

        api.edit(id, "Updated Task A", 4, "2024-02-15", "UpdatedTag1", "UpdatedTag2");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.parse("2024-02-15"), LocalDate.parse(updatedTask.getDueIso()));
        assertTrue(updatedTask.getTagsCsv().contains("updatedtag1"));
        assertTrue(updatedTask.getTagsCsv().contains("updatedtag2"));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10");
        assertNotNull(api.findById(id));

        api.delete(id);
        assertNull(api.findById(id));

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task A", 3, "2024-01-10");
        assertNotNull(api.findById(id));

        api.setCompleted(id, true);
        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.isCompleted());

        api.setCompleted(id, false);
        Main.TaskView incompleteTask = api.list(null, null, null, null, null, null, null).get(0);
        assertFalse(incompleteTask.isCompleted());
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10");
        int id2 = api.create("Task B", 4, "2024-02-15");

        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).getId());

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id2, incompleteTasks.get(0).getId());
    }

    @Test
    public void testFilterByTag() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 4, "2024-02-15", "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).getId());

        List<Main.TaskView> homeTasks = api.list(null, null, null, "Home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(id2, homeTasks.get(0).getId());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 1, "2024-01-10");
        api.create("Task B", 3, "2024-02-15");
        api.create("Task C", 5, "2024-03-20");

        List<Main.TaskView> priority1To3Tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, priority1To3Tasks.size());

        List<Main.TaskView> priority4To5Tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, priority4To5Tasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10");
        api.create("Task B", 4, "2024-02-15");
        api.create("Task C", 5, "2024-03-20");

        List<Main.TaskView> dueBeforeFeb15 = api.list(null, null, null, null, "2024-02-15", null, null);
        assertEquals(2, dueBeforeFeb15.size());

        List<Main.TaskView> dueAfterJan15 = api.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(2, dueAfterJan15.size());
    }

    @Test
    public void testSortingTasks() {
        api.create("Task A", 4, "2024-02-15", "Urgent");
        api.create("Task B", 3, "2024-02-15", "Normal");
        api.create("Task C", 4, "2024-02-15", "Urgent");
        api.create("Task D", 4, null, "Normal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals("Task D", tasks.get(0).getTitle());
        assertEquals("Task B", tasks.get(1).getTitle());
        assertEquals("Task A", tasks.get(2).getTitle());
        assertEquals("Task C", tasks.get(3).getTitle());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 4, "2024-02-15", "Urgent");
        api.create("Task B", 3, "2024-02-15", "Normal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals(
                "1|Task A|4|2024-02-15|false|urgent\n" +
                "2|Task B|3|2024-02-15|false|normal",
                summary
        );
    }

    @Test
    public void testValidatorWithInvalidInput() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 6, "invalid-date"));
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-02-31"));
        assertTrue(exception.getMessage().contains("Invalid date format, expected ISO YYYY-MM-DD"));
    }
}