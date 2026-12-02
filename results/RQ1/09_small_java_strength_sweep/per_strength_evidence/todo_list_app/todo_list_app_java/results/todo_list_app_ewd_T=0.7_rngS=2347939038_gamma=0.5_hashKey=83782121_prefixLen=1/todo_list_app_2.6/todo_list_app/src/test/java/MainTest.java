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
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertFalse(taskA.completed);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertFalse(taskB.completed);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testEditTask() {
        Main.API.create("Task C", 2, "2023-12-15", "Shopping", "Errand");

        Main.API.edit(1, "Updated Task C", 4, "2023-12-20", "Grocery");

        Main.TaskView updatedTask = Main.API.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, updatedTask.id);
        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2023-12-20", updatedTask.dueIso);
        assertFalse(updatedTask.completed);
        assertEquals("errand,grocery,shopping", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        Main.API.create("Task D", 1, "2023-11-25");
        Main.API.delete(1);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        Main.API.create("Task E", 5, "2023-11-25");
        Main.API.setCompleted(1, true);

        Main.TaskView completedTask = Main.API.list(null, null, null, null, null, null, null).get(0);

        assertTrue(completedTask.completed);
    }

    @Test
    public void testFilterByCompleted() {
        Main.API.create("Task F", 5, "2023-11-25");
        Main.API.setCompleted(1, true);

        Main.API.create("Task G", 5, "2023-11-26");

        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    public void testFilterByTag() {
        Main.API.create("Task H", 5, "2023-11-25", "Work", "Important");
        Main.API.create("Task I", 5, "2023-11-26", "Home");

        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> homeTasks = Main.API.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());

        List<Main.TaskView> noMatchTasks = Main.API.list(null, null, null, "shopping", null, null, null);
        assertTrue(noMatchTasks.isEmpty());
    }

    @Test
    public void testFilterByPriorityRange() {
        Main.API.create("Task J", 1, "2023-11-25");
        Main.API.create("Task K", 5, "2023-11-26");

        List<Main.TaskView> priority1to3Tasks = Main.API.list(null, 1, 3, null, null, null, null);
        assertEquals(1, priority1to3Tasks.size());

        List<Main.TaskView> priority3to5Tasks = Main.API.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3to5Tasks.size());

        List<Main.TaskView> priority5Tasks = Main.API.list(null, 5, 5, null, null, null, null);
        assertEquals(1, priority5Tasks.size());

        List<Main.TaskView> noMatchPriorityTasks = Main.API.list(null, 2, 2, null, null, null, null);
        assertTrue(noMatchPriorityTasks.isEmpty());
    }

    @Test
    public void testFilterByDueBounds() {
        Main.API.create("Task L", 5, "2023-11-25");
        Main.API.create("Task M", 5, "2023-11-26");
        Main.API.create("Task N", 5, "2023-11-27");

        List<Main.TaskView> tasksBefore26 = Main.API.list(null, null, null, null, "2023-11-26", null, null);
        assertEquals(2, tasksBefore26.size());

        List<Main.TaskView> tasksAfter25 = Main.API.list(null, null, null, null, null, "2023-11-25", null);
        assertEquals(3, tasksAfter25.size());

        List<Main.TaskView> tasksBetween25and26 = Main.API.list(null, null, null, null, "2023-11-26", "2023-11-25", null);
        assertEquals(3, tasksBetween25and26.size());

        List<Main.TaskView> noMatchDueTasks = Main.API.list(null, null, null, null, "2023-11-22", "2023-11-23", null);
        assertTrue(noMatchDueTasks.isEmpty());
    }

    @Test
    public void testSortTasks() {
        Main.API.create("Task O", 5, "2023-11-25");
        Main.API.create("Task P", 5, null);
        Main.API.create("Task Q", 5, "2023-11-26");
        Main.API.create("Task R", 5, "2023-11-25");
        Main.API.create("Task S", 5, null);

        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(5, tasks.size());

        assertEquals(2, tasks.get(0).id); // Completed task, null dueDate
        assertEquals(5, tasks.get(1).id); // Completed task, null dueDate
        assertEquals(1, tasks.get(2).id); // Pending task, 2023-11-25
        assertEquals(4, tasks.get(3).id); // Pending task, 2023-11-25
        assertEquals(3, tasks.get(4).id); // Pending task, 2023-11-26
    }

    @Test
    public void testSummarizeTasks() {
        Main.API.create("Task T", 5, "2023-11-25");
        Main.API.create("Task U", 5, null);

        String summary = Main.API.summarize(Main.API.list(null, null, null, null, null, null, null));

        assertEquals("1|Task T|5|2023-11-25|false|\n2|Task U|5||false|", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 5, "2023-11-25");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task V", 0, "2023-11-25");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task W", 6, "2023-11-25");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task X", 5, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}