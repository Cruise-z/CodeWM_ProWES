import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(task -> task.getId() == taskId1).findFirst().orElse(null);
        Main.TaskView taskB = tasks.stream().filter(task -> task.getId() == taskId2).findFirst().orElse(null);

        assertEquals(1, taskA.getId());
        assertEquals("Task A", taskA.getTitle());
        assertEquals(false, taskA.isCompleted());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());
        assertEquals("urgent,work", taskA.getTagsCsv());

        assertEquals(2, taskB.getId());
        assertEquals("Task B", taskB.getTitle());
        assertEquals(false, taskB.isCompleted());
        assertEquals(5, taskB.getPriority());
        assertEquals(null, taskB.getDueIso());
        assertEquals("home", taskB.getTagsCsv());
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Updated Task A", 5, "2024-01-20", "Personal", "Important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView updatedTask = tasks.stream().filter(task -> task.getId() == taskId).findFirst().orElse(null);

        assertEquals(1, updatedTask.getId());
        assertEquals("Updated Task A", updatedTask.getTitle());
        assertEquals(false, updatedTask.isCompleted());
        assertEquals(5, updatedTask.getPriority());
        assertEquals("2024-01-20", updatedTask.getDueIso());
        assertEquals("important,personal", updatedTask.getTagsCsv());
    }

    @Test
    public void testDeleteTask() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        api.delete(taskId1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        List<Integer> taskIds = tasks.stream().map(Main.TaskView::getId).collect(Collectors.toList());

        assertEquals(1, tasks.size());
        assertEquals(true, taskIds.contains(taskId2));
        assertEquals(false, taskIds.contains(taskId1));
    }

    @Test
    public void testSetTaskCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView completedTask = tasks.stream().filter(task -> task.getId() == taskId).findFirst().orElse(null);

        assertEquals(true, completedTask.isCompleted());
    }

    @Test
    public void testListTasksWithFilters() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-20", "Home", "Personal", "Important");
        int taskId3 = api.create("Task C", 5, "2024-01-25", "Work", "Personal");

        List<Main.TaskView> filteredTasks = api.list(
                false,
                3,
                5,
                "work",
                "2024-01-25",
                "2024-01-09",
                null
        );

        List<Integer> filteredTaskIds = filteredTasks.stream().map(Main.TaskView::getId).collect(Collectors.toList());

        assertEquals(2, filteredTasks.size());
        assertEquals(true, filteredTaskIds.contains(taskId1));
        assertEquals(true, filteredTaskIds.contains(taskId3));
        assertEquals(false, filteredTaskIds.contains(taskId2));
    }

    @Test
    public void testSummarizeTasks() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("1|Task A|3|2024-01-10|false|urgent,work%n" +
                                              "2|Task B|5|null|false|home");

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationRules() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });

        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "", 3, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Task A", 0, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Task A", 6, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Task A", 3, "invalid-date", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(-1, "Task A", 3, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.delete(-1);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(-1, true);
        });
    }
}