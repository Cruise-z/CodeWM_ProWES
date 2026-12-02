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
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals(false, taskA.completed);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertEquals("", taskB.dueIso);
        assertEquals(false, taskB.completed);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task C", 2, "2024-02-15", "Project");
        api.edit(taskId, "Updated Task C", 4, "2024-03-15", "Updated Project");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(1, task.id);
        assertEquals("Updated Task C", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-03-15", task.dueIso);
        assertEquals(false, task.completed);
        assertEquals("updated project", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task D", 1, "2024-04-01", "Personal");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task E", 5, "2024-05-01", "Shopping");
        api.setCompleted(taskId, true);

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(1, task.id);
        assertEquals(true, task.completed);
    }

    @Test
    public void testFilterTasks() {
        api.create("Task F", 3, "2024-01-10", "Work");
        api.create("Task G", 2, "2024-02-15", "Home");
        api.create("Task H", 5, "2024-03-15", "Work");

        List<Main.TaskView> filteredTasks = api.list(null, 2, 5, "Work", "2024-02-15", "2024-04-01", null);
        assertEquals(2, filteredTasks.size());

        Main.TaskView taskF = filteredTasks.get(0);
        assertEquals(1, taskF.id);
        assertEquals("Task F", taskF.title);
        assertEquals(3, taskF.priority);
        assertEquals("2024-01-10", taskF.dueIso);
        assertEquals(false, taskF.completed);
        assertEquals("work", taskF.tagsCsv);

        Main.TaskView taskH = filteredTasks.get(1);
        assertEquals(3, taskH.id);
        assertEquals("Task H", taskH.title);
        assertEquals(5, taskH.priority);
        assertEquals("2024-03-15", taskH.dueIso);
        assertEquals(false, taskH.completed);
        assertEquals("work", taskH.tagsCsv);
    }

    @Test
    public void testSortTasks() {
        api.create("Task I", 2, "2024-02-15", "Home");
        api.create("Task J", 5, "2024-01-10", "Work");
        api.create("Task K", 3, null, "Shopping");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());

        Main.TaskView taskJ = sortedTasks.get(0);
        assertEquals(2, taskJ.id);
        assertEquals("Task J", taskJ.title);
        assertEquals(5, taskJ.priority);
        assertEquals("2024-01-10", taskJ.dueIso);
        assertEquals(false, taskJ.completed);
        assertEquals("work", taskJ.tagsCsv);

        Main.TaskView taskI = sortedTasks.get(1);
        assertEquals(1, taskI.id);
        assertEquals("Task I", taskI.title);
        assertEquals(2, taskI.priority);
        assertEquals("2024-02-15", taskI.dueIso);
        assertEquals(false, taskI.completed);
        assertEquals("home", taskI.tagsCsv);

        Main.TaskView taskK = sortedTasks.get(2);
        assertEquals(3, taskK.id);
        assertEquals("Task K", taskK.title);
        assertEquals(3, taskK.priority);
        assertEquals("", taskK.dueIso);
        assertEquals(false, taskK.completed);
        assertEquals("shopping", taskK.tagsCsv);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task L", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task M", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task L|3|2024-01-10|false|urgent,work\n2|Task M|5||true|home", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task N", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception3.getMessage());

        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task O", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception4.getMessage());

        Exception exception5 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task P", 3, "invalid-date", "Work");
        });
        assertTrue(exception5.getMessage().startsWith("Invalid date format: invalid-date"));

        Exception exception6 = assertThrows(RuntimeException.class, () -> {
            api.edit(999, "Task Q", 3, "2024-01-10", "Work");
        });
        assertEquals("Task not found", exception6.getMessage());

        Exception exception7 = assertThrows(RuntimeException.class, () -> {
            api.delete(999);
        });
        assertEquals("Task not found", exception7.getMessage());

        Exception exception8 = assertThrows(RuntimeException.class, () -> {
            api.setCompleted(999, true);
        });
        assertEquals("Task not found", exception8.getMessage());
    }
}