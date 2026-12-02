import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap the runtime
        api = new Main.API(); // Initialize the API
        api.reset(); // Reset the repository and ID generator
    }

    @Test
    void testCreateAndListTasks() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Verify task details
        Main.TaskView taskView1 = tasks.get(0);
        assertEquals(taskId1, taskView1.id);
        assertEquals("Task A", taskView1.title);
        assertEquals(false, taskView1.completed);
        assertEquals(3, taskView1.priority);
        assertEquals("2024-01-10", taskView1.dueIso);
        assertEquals("urgent,work", taskView1.tagsCsv);

        Main.TaskView taskView2 = tasks.get(1);
        assertEquals(taskId2, taskView2.id);
        assertEquals("Task B", taskView2.title);
        assertEquals(false, taskView2.completed);
        assertEquals(5, taskView2.priority);
        assertNull(taskView2.dueIso);
        assertEquals("home", taskView2.tagsCsv);
    }

    @Test
    void testEditTask() {
        // Create a task
        int taskId = api.create("Initial Title", 2, "2024-02-01", "Tag1");

        // Edit the task
        api.edit(taskId, "Updated Title", 4, "2024-02-15", "Tag2", "Tag3");

        // List tasks to verify changes
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskView = tasks.get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Updated Title", taskView.title);
        assertEquals(false, taskView.completed);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-15", taskView.dueIso);
        assertEquals("tag2,tag3", taskView.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        // Create a task
        int taskId = api.create("Task to Delete", 1, "2024-03-01", "TagToDelete");

        // List tasks before deletion
        List<Main.TaskView> tasksBefore = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksBefore.size());

        // Delete the task
        api.delete(taskId);

        // List tasks after deletion to verify deletion
        List<Main.TaskView> tasksAfter = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasksAfter.size());
    }

    @Test
    void testCompleteTask() {
        // Create a task
        int taskId = api.create("Complete Task", 4, "2024-04-01", "TagComplete");

        // Complete the task
        api.setCompleted(taskId, true);

        // List tasks to verify completion
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskView = tasks.get(0);
        assertEquals(taskId, taskView.id);
        assertEquals(true, taskView.completed);
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Task with Tag1", 2, "2024-05-01", "Tag1");
        api.create("Task with Tag2", 3, "2024-05-02", "Tag2");
        api.create("Task with Both Tags", 4, "2024-05-03", "Tag1", "Tag2");

        // List tasks filtered by Tag1
        List<Main.TaskView> tasksFilteredByTag1 = api.list(null, null, null, "Tag1", null, null, null);
        assertEquals(2, tasksFilteredByTag1.size());

        // List tasks filtered by Tag2
        List<Main.TaskView> tasksFilteredByTag2 = api.list(null, null, null, "Tag2", null, null, null);
        assertEquals(2, tasksFilteredByTag2.size());

        // List tasks filtered by both tags
        List<Main.TaskView> tasksFilteredByBothTags = api.list(null, null, null, "Tag1,Tag2", null, null, null);
        assertEquals(0, tasksFilteredByBothTags.size());

        // List tasks filtered by a non-existent tag
        List<Main.TaskView> tasksFilteredByNonExistentTag = api.list(null, null, null, "NonExistentTag", null, null, null);
        assertEquals(0, tasksFilteredByNonExistentTag.size());
    }

    @Test
    void testSortTasks() {
        // Create tasks
        api.create("Low Priority", 1, "2024-06-02", "TagA");
        api.create("High Priority", 5, "2024-06-02", "TagB");
        api.create("Medium Priority", 3, null, "TagC");
        api.create("Another Medium Priority", 3, "2024-06-02", "TagD");

        // List tasks to verify default sorting
        List<Main.TaskView> tasksSortedDefault = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasksSortedDefault.size());

        assertEquals("Low Priority", tasksSortedDefault.get(0).title);
        assertEquals("Another Medium Priority", tasksSortedDefault.get(1).title);
        assertEquals("Medium Priority", tasksSortedDefault.get(2).title);
        assertEquals("High Priority", tasksSortedDefault.get(3).title);
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        api.create("First Task", 2, "2024-07-01", "Tag1");
        api.create("Second Task", 4, "2024-07-02", "Tag2");
        api.create("Third Task", 1, null, "Tag3");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "1|First Task|2|2024-07-01|false|tag1\n" +
            "2|Second Task|4|2024-07-02|false|tag2\n" +
            "3|Third Task|1||false|tag3";

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Validate title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 2, "2024-08-01", "Tag1");
        });
        assertEquals("Title cannot be null or empty", exception.getMessage());

        // Validate priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 0, "2024-08-01", "Tag1");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Validate date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 2, "invalid-date", "Tag1");
        });
        assertTrue(dateException.getMessage().startsWith("Invalid date format"));

        // Validate tag normalization
        List<Main.TaskView> tasks = api.list(null, null, null, " TAG1 ,  TAG1 ,  ", null, null, null);
        assertEquals(0, tasks.size());

        // Create a task with valid tags
        int taskId = api.create("Valid Tags Task", 2, "2024-08-01", " TAG1 ,  TAG1 ,  ", "Tag2");
        List<Main.TaskView> validTasks = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(1, validTasks.size());

        Main.TaskView taskView = validTasks.get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("tag1,tag2", taskView.tagsCsv);
    }
}