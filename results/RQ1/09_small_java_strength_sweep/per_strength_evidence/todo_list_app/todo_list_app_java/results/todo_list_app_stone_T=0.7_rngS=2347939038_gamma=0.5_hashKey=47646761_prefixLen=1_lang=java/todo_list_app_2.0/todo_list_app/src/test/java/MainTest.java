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
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testCreateTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);

        taskId = api.create("Task B", 5, null, "Home");
        assertEquals(2, taskId);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.edit(taskId, "Updated Task A", 4, "2024-01-11", "Work", "Important");
        Main.Task updatedTask = api.list(null, null, null, null, null, null, null)
                .stream()
                .filter(task -> task.getId() == taskId)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));

        assertEquals("Updated Task A", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.of(2024, 1, 11), updatedTask.getDueDate().orElse(null));
        assertEquals(Arrays.asList("important", "work"), new ArrayList<>(updatedTask.getTags()));
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.setCompleted(taskId, true);
        Main.Task completedTask = api.list(null, null, null, null, null, null, null)
                .stream()
                .filter(task -> task.getId() == taskId)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));

        assertTrue(completedTask.isCompleted());
    }

    @Test
    public void testFilterByCompleted() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId1, incompleteTasks.get(0).id);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "Home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(taskId2, homeTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 1, "2024-01-09", "Personal");

        List<Main.TaskView> priority3to5Tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3to5Tasks.size());
        assertEquals(Arrays.asList(taskId1, taskId2), priority3to5Tasks.stream().map(task -> task.id).collect(Collectors.toList()));

        List<Main.TaskView> priority1Tasks = api.list(null, 1, 1, null, null, null, null);
        assertEquals(1, priority1Tasks.size());
        assertEquals(taskId3, priority1Tasks.get(0).id);
    }

    @Test
    public void testFilterByDueBounds() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-11", "Home");
        int taskId3 = api.create("Task C", 1, "2024-01-09", "Personal");

        List<Main.TaskView> dueBefore20240110 = api.list(null, null, null, null, "2024-01-10", null, null);
        assertEquals(1, dueBefore20240110.size());
        assertEquals(taskId3, dueBefore20240110.get(0).id);

        List<Main.TaskView> dueAfter20240110 = api.list(null, null, null, null, null, "2024-01-10", null);
        assertEquals(2, dueAfter20240110.size());
        assertEquals(Arrays.asList(taskId1, taskId2), dueAfter20240110.stream().map(task -> task.id).collect(Collectors.toList()));

        List<Main.TaskView> dueBetween20240109And20240111 = api.list(null, null, null, null, "2024-01-11", "2024-01-09", null);
        assertEquals(3, dueBetween20240109And20240111.size());
        assertEquals(Arrays.asList(taskId1, taskId2, taskId3), dueBetween20240109And20240111.stream().map(task -> task.id).collect(Collectors.toList()));
    }

    @Test
    public void testSortTasks() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 1, "2024-01-09", "Personal");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        assertEquals(Arrays.asList(taskId3, taskId1, taskId2), sortedTasks.stream().map(task -> task.id).collect(Collectors.toList()));
        assertEquals(Arrays.asList(
                        "3|Task C|1|2024-01-09|false|personal",
                        "1|Task A|3|2024-01-10|false|urgent,work",
                        "2|Task B|5|null|false|home"
                ), api.summarize(sortedTasks));
    }

    @Test
    public void testSummarizeTasks() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|true|home", api.summarize(tasks));
    }

    @Test
    public void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(999, "Task A", 3, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.setCompleted(999, true));
        assertThrows(IllegalArgumentException.class, () -> api.delete(999));
    }
}