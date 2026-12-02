import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final Main.API api = new Main.API();

    @BeforeEach
    void setUp() {
        // Initialize before each test
        api.reset();
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create tasks with valid data
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1, "Task ID should start from 1");

        int taskId2 = api.create("Task B", 5, null, "home");
        assertEquals(2, taskId2, "Next Task ID should be incremented");

        // Attempt to create a task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, "2024-01-11", "Invalid");
        });

        // Attempt to create a task with invalid due date
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task Date", 3, "invalid-date", "Invalid");
        });

        // Edit task with valid data
        api.edit(taskId1, "Task A Updated", 2, "2024-02-10", "Workshop", "Important");
        Main.TaskView updatedTask = getTaskViewById(taskId1);
        assertEquals("Task A Updated", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("workshop,important", updatedTask.tagsCsv);

        // Delete task and verify
        api.delete(taskId2);
        Main.TaskView deletedTask = getTaskViewById(taskId2);
        assertNull(deletedTask);
    }

    @Test
    void testCompletionAndSorting() {
        // Create tasks for testing
        int taskId1 = api.create("Alpha Task", 3, "2024-03-10", "A");
        int taskId2 = api.create("Beta Task", 5, "2024-03-10", "B");
        int taskId3 = api.create("Gamma Task", 1, "2024-03-11", "C");

        // Complete one task and verify completion status
        api.setCompleted(taskId2, true);
        Main.TaskView betaTask = getTaskViewById(taskId2);
        assertTrue(betaTask.completed);

        // List all incomplete tasks sorted by default comparator
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());
        assertEquals("Gamma Task", incompleteTasks.get(0).title);
        assertEquals("Alpha Task", incompleteTasks.get(1).title);
    }

    @Test
    void testFiltering() {
        // Create tasks for testing
        int taskId1 = api.create("Alpha Task", 3, "2024-03-10", "A", "Tag1", "Tag2");
        int taskId2 = api.create("Beta Task", 5, "2024-03-11", "B", "Tag2");
        int taskId3 = api.create("Gamma Task", 1, "2024-03-12", "C");

        // List by tag and verify filter works
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "Tag2", null, null, null);
        assertEquals(2, taggedTasks.size());
        assertTrue(taggedTasks.stream().anyMatch(t -> t.id == taskId1));
        assertTrue(taggedTasks.stream().anyMatch(t -> t.id == taskId2));

        // List by due bounds and verify filter works
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-03-11", "2024-03-11", null);
        assertEquals(1, dueTasks.size());
        assertEquals(taskId2, dueTasks.get(0).id);

        // List by completed and verify filter works
        api.setCompleted(taskId2, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);
    }

    @Test
    void testSummarize() {
        // Create tasks for testing
        int taskId1 = api.create("Alpha Task", 3, "2024-03-10", "A");
        int taskId2 = api.create("Beta Task", 5, "2024-03-11", "B");
        int taskId3 = api.create("Gamma Task", 1, "2024-03-12", "C");

        // Complete one task to test summary format
        api.setCompleted(taskId2, true);

        // List all tasks for summarizing
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);

        // Get summary and verify format
        String summary = api.summarize(allTasks);
        assertEquals("3|Gamma Task|1|2024-03-12|false|c\n" +
                     "1|Alpha Task|3|2024-03-10|false|a\n" +
                     "2|Beta Task|5|2024-03-11|true|b", summary);
    }

    private Main.TaskView getTaskViewById(int id) {
        return api.list(null, null, null, null, null, null, null)
                  .stream()
                  .filter(tv -> tv.id == id)
                  .findFirst()
                  .orElse(null);
    }
}