import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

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
    public void testCrudAndValidation() {
        // Create valid task
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);

        int taskId2 = api.create("Task B", 5, null, "home");
        assertEquals(2, taskId2);

        // Attempt to create invalid task with wrong priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-11", "Home"));

        // Attempt to create invalid task with wrong due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "   ", "Home"));

        // Attempt to create invalid task with wrong title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-11", "Home"));

        // Edit valid task
        api.edit(taskId1, "Updated Task A", 4, "2024-01-11", "Work", "Personal");
        List<Main.TaskView> tasksAfterEdit = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasksAfterEdit.size());
        assertEquals("Updated Task A", tasksAfterEdit.get(0).title);
        assertEquals(4, tasksAfterEdit.get(0).priority);
        assertEquals("2024-01-11", tasksAfterEdit.get(0).dueIso);
        assertEquals("personal,work", tasksAfterEdit.get(0).tagsCsv);

        // Delete task
        api.delete(taskId1);
        List<Main.TaskView> tasksAfterDelete = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");
        int taskId3 = api.create("Task C", 1, "2024-01-11", "Personal");
        int taskId4 = api.create("Task D", 2, "2024-01-11", "Home");

        // Set completion state
        api.setCompleted(taskId1, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task A", completedTasks.get(0).title);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, incompleteTasks.size());

        // Filter by tag
        List<Main.TaskView> homeTasks = api.list(false, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("Task B", homeTasks.get(0).title);

        List<Main.TaskView> personalTasks = api.list(false, null, null, "personal", null, null, null);
        assertEquals(1, personalTasks.size());
        assertEquals("Task C", personalTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> priority2to5Tasks = api.list(false, 2, 5, null, null, null, null);
        assertEquals(2, priority2to5Tasks.size());
        assertEquals("Task B", priority2to5Tasks.get(0).title);
        assertEquals("Task D", priority2to5Tasks.get(1).title);

        List<Main.TaskView> priority1Tasks = api.list(false, 1, 1, null, null, null, null);
        assertEquals(1, priority1Tasks.size());
        assertEquals("Task C", priority1Tasks.get(0).title);

        // Filter by due bounds
        List<Main.TaskView> dueBefore20240111Tasks = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(1, dueBefore20240111Tasks.size());
        assertEquals("Task A", dueBefore20240111Tasks.get(0).title);

        List<Main.TaskView> dueAfter20240111Tasks = api.list(false, null, null, null, null, "2024-01-11", null);
        assertEquals(1, dueAfter20240111Tasks.size());
        assertEquals("Task B", dueAfter20240111Tasks.get(0).title);

        List<Main.TaskView> betweenDueDatesTasks = api.list(false, null, null, null, "2024-01-11", "2024-01-11", null);
        assertEquals(2, betweenDueDatesTasks.size());
        assertEquals("Task C", betweenDueDatesTasks.get(0).title);
        assertEquals("Task D", betweenDueDatesTasks.get(1).title);

        // Default sort order: dueDate (nulls last), priority desc, id asc
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals("Task B", sortedTasks.get(0).title);
        assertEquals("Task C", sortedTasks.get(1).title);
        assertEquals("Task D", sortedTasks.get(2).title);
        assertEquals("Task A", sortedTasks.get(3).title);
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");
        int taskId3 = api.create("Task C", 1, "2024-01-11", "Personal");
        int taskId4 = api.create("Task D", 2, "2024-01-11", "Home");

        List<Main.TaskView> tasksToSummarize = api.list(false, null, null, null, null, null, null);
        assertEquals(4, tasksToSummarize.size());

        String summary = api.summarize(tasksToSummarize);
        assertEquals("2|Task B|5||false|home\n3|Task C|1|2024-01-11|false|personal\n4|Task D|2|2024-01-11|false|home\n1|Task A|3|2024-01-10|false|urgent", summary);

        api.setCompleted(taskId1, true);

        List<Main.TaskView> updatedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, updatedTasks.size());

        String updatedSummary = api.summarize(updatedTasks);
        assertEquals("2|Task B|5||false|home\n3|Task C|1|2024-01-11|false|personal\n4|Task D|2|2024-01-11|false|home", updatedSummary);
    }
}