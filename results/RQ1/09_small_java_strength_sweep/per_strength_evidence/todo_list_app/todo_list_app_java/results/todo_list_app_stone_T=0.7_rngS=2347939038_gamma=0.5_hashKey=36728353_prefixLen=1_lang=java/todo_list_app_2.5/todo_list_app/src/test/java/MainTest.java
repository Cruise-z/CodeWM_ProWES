import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testTaskCreation() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(task -> task.getId() == 1).findFirst().orElse(null);
        Main.TaskView taskB = tasks.stream().filter(task -> task.getId() == 2).findFirst().orElse(null);

        assertEquals("Task A", taskA.getTitle());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());
        assertEquals("home", taskB.getTagsCsv());
        assertEquals(2, taskB.getId());
        assertEquals(5, taskB.getPriority());
        assertEquals(null, taskB.getDueIso());
    }

    @Test
    public void testTaskEditAndValidation() {
        int taskId = api.create("Task Edit", 4, "2023-12-31");

        // Valid edit
        api.edit(taskId, "Updated Title", 5, "2024-01-01", "Tag1", "Tag2");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView editedTask = tasks.stream().filter(task -> task.getId() == taskId).findFirst().orElse(null);
        assertEquals("Updated Title", editedTask.getTitle());
        assertEquals(5, editedTask.getPriority());
        assertEquals("2024-01-01", editedTask.getDueIso());
        assertEquals("tag1,tag2", editedTask.getTagsCsv());

        // Invalid edit - priority out of range
        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Another Title", 6, null);
        });

        // Invalid edit - null title
        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, null, 3, null);
        });

        // Invalid edit - invalid date
        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Another Title", 3, "invalid-date");
        });
    }

    @Test
    public void testTaskDeletion() {
        int taskId = api.create("Task to Delete", 3, "2023-12-31");

        List<Main.TaskView> tasksBeforeDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksBeforeDelete.size());

        api.delete(taskId);
        List<Main.TaskView> tasksAfterDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasksAfterDelete.size());
    }

    @Test
    public void testTaskCompletionAndFilters() {
        int taskId1 = api.create("Task 1", 3, "2023-12-31", "Work");
        int taskId2 = api.create("Task 2", 5, "2024-01-01", "Home");

        api.setCompleted(taskId2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task 2", completedTasks.get(0).getTitle());

        List<Main.TaskView> pendingTasksByTag = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, pendingTasksByTag.size());
        assertEquals("Task 1", pendingTasksByTag.get(0).getTitle());

        List<Main.TaskView> tasksByPriorityRange = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, tasksByPriorityRange.size());

        List<Main.TaskView> tasksByDueBounds = api.list(null, null, null, null, "2023-12-31", null, null);
        assertEquals(1, tasksByDueBounds.size());
        assertEquals("Task 1", tasksByDueBounds.get(0).getTitle());
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task 1", 3, null, "Tag");
        int taskId2 = api.create("Task 2", 5, "2023-12-31", "Tag");
        int taskId3 = api.create("Task 3", 4, "2023-12-30", "Tag");
        int taskId4 = api.create("Task 4", 4, "2023-12-30", "Tag");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals("Task 3", tasks.get(0).getTitle());
        assertEquals("Task 4", tasks.get(1).getTitle());
        assertEquals("Task 2", tasks.get(2).getTitle());
        assertEquals("Task 1", tasks.get(3).getTitle());
    }

    @Test
    public void testSummarizer() {
        api.create("Task 1", 3, "2023-12-31", "Tag");
        api.create("Task 2", 5, "2024-01-01", "Tag");
        api.create("Task 3", 4, "2023-12-30", "Tag");
        api.create("Task 4", 4, "2023-12-30", "Tag");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "3|Task 3|4|2023-12-30|false|tag\n" +
            "4|Task 4|4|2023-12-30|false|tag\n" +
            "2|Task 2|5|2024-01-01|true|tag\n" +
            "1|Task 1|3|null|false|tag";

        assertEquals(expectedSummary, summary);
    }
}