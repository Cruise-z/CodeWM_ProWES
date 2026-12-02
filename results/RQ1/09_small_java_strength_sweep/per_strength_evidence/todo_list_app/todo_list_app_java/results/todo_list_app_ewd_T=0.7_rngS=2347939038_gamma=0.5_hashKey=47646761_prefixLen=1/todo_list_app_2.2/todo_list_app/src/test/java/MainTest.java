import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateAndListTasks() {
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());
        assertEquals(taskId1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);

        assertEquals(taskId2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertNull(tasks.get(1).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = Main.API.create("Task C", 2, "2024-01-15", "Work");

        Main.API.edit(taskId, "Updated Task C", 4, "2024-01-20", "Personal");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals(taskId, tasks.get(0).id);
        assertEquals("Updated Task C", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-01-20", tasks.get(0).dueIso);
        assertEquals("personal", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = Main.API.create("Task D", 1, "2024-01-25", "Shopping");

        Main.API.delete(taskId);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompletedTask() {
        int taskId = Main.API.create("Task E", 5, "2024-01-30", "Travel");

        Main.API.setCompleted(taskId, true);

        List<Main.TaskView> tasks = Main.API.list(Boolean.TRUE, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals(taskId, tasks.get(0).id);
        assertTrue(tasks.get(0).completed);
        assertEquals("Travel", tasks.get(0).tagsCsv);
    }

    @Test
    public void testFilterByCompleted() {
        int taskId1 = Main.API.create("Task F1", 3, "2024-02-01", "Work");
        int taskId2 = Main.API.create("Task F2", 5, null, "Home");
        Main.API.setCompleted(taskId2, true);

        List<Main.TaskView> incompleteTasks = Main.API.list(Boolean.FALSE, null, null, null, null, null, null);
        List<Main.TaskView> completedTasks = Main.API.list(Boolean.TRUE, null, null, null, null, null, null);

        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId1, incompleteTasks.get(0).id);
        assertFalse(incompleteTasks.get(0).completed);

        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);
        assertTrue(completedTasks.get(0).completed);
    }

    @Test
    public void testFilterByTag() {
        int taskId1 = Main.API.create("Task G1", 2, "2024-03-01", "Work", "Meeting");
        int taskId2 = Main.API.create("Task G2", 5, null, "Home", "Cooking");
        int taskId3 = Main.API.create("Task G3", 4, "2024-03-02", "Work", "Presentation");

        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);

        assertEquals(2, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);
        assertEquals(taskId3, workTasks.get(1).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        int taskId1 = Main.API.create("Task H1", 1, "2024-04-01", "Health");
        int taskId2 = Main.API.create("Task H2", 3, null, "Hobby");
        int taskId3 = Main.API.create("Task H3", 5, "2024-04-03", "Housework");

        List<Main.TaskView> midPriorityTasks = Main.API.list(null, 2, 4, null, null, null, null);

        assertEquals(1, midPriorityTasks.size());
        assertEquals(taskId2, midPriorityTasks.get(0).id);
        assertEquals(3, midPriorityTasks.get(0).priority);
    }

    @Test
    public void testFilterByDueBounds() {
        int taskId1 = Main.API.create("Task I1", 1, "2024-05-01", "Exercise");
        int taskId2 = Main.API.create("Task I2", 5, "2024-05-03", "Vacation");
        int taskId3 = Main.API.create("Task I3", 2, "2024-05-02", "Reading");

        List<Main.TaskView> tasksInBounds = Main.API.list(null, null, null, null, "2024-05-03", "2024-05-01", null);

        assertEquals(3, tasksInBounds.size());
        assertEquals(taskId1, tasksInBounds.get(0).id);
        assertEquals(taskId3, tasksInBounds.get(1).id);
        assertEquals(taskId2, tasksInBounds.get(2).id);
    }

    @Test
    public void testSummarizeTasks() {
        int taskId1 = Main.API.create("Task J1", 3, "2024-06-01", "Work", "Meeting");
        int taskId2 = Main.API.create("Task J2", 5, null, "Home", "Cooking");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        assertEquals("1|Task J1|3|2024-06-01|false|meeting,work\n2|Task J2|5||false|cooking,home", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception;

        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("", 3, "2024-07-01"));
        assertEquals("Title cannot be empty or whitespace", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task K1", 6, "2024-07-01"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task L1", 3, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());
    }
}