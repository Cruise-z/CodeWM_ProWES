import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap the runtime
        api = new Main.API();
        api.reset(); // Ensure clean state before each test
    }

    @Test
    void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Verify task details
        assertEquals(2, tasks.size());
        Main.TaskView taskA = findTaskById(tasks, id1);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.getTitle());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());
        assertTrue(taskA.getTagsCsv().contains("work"));
        assertTrue(taskA.getTagsCsv().contains("urgent"));

        Main.TaskView taskB = findTaskById(tasks, id2);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.getTitle());
        assertEquals(5, taskB.getPriority());
        assertNull(taskB.getDueIso());
        assertTrue(taskB.getTagsCsv().contains("home"));
    }

    @Test
    void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2024-02-15", "Tag1");

        // Edit the task
        api.edit(id, "Updated Title", 4, "2024-02-20", "Tag2", "Tag3");

        // List tasks to verify update
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView updatedTask = findTaskById(tasks, id);
        assertNotNull(updatedTask);
        assertEquals("Updated Title", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals("2024-02-20", updatedTask.getDueIso());
        assertTrue(updatedTask.getTagsCsv().contains("tag2"));
        assertTrue(updatedTask.getTagsCsv().contains("tag3"));
    }

    @Test
    void testDeleteTask() {
        // Create a task
        int id = api.create("Task C", 1, "2024-03-30", "TagA");

        // Delete the task
        api.delete(id);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertNull(findTaskById(tasks, id));
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = api.create("Task D", 4, "2024-04-30", "TagB");

        // Set task as completed
        api.setCompleted(id, true);

        // List tasks to verify completion
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        Main.TaskView completedTask = findTaskById(tasks, id);
        assertNotNull(completedTask);
        assertTrue(completedTask.isCompleted());
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Task E", 2, "2024-05-30", "TagA", "TagB");
        api.create("Task F", 2, "2024-06-30", "TagB");
        api.create("Task G", 2, "2024-07-30", "TagC");

        // List tasks filtered by tag
        List<Main.TaskView> tasks = api.list(null, null, null, "tagb", null, null, null);

        // Verify filtered tasks
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.getTitle().equals("Task E")));
        assertTrue(tasks.stream().anyMatch(task -> task.getTitle().equals("Task F")));
    }

    @Test
    void testSortByDueDateAndPriority() {
        // Create tasks
        api.create("Task H", 2, "2024-08-30", "TagA");
        api.create("Task I", 4, "2024-09-30", "TagB");
        api.create("Task J", 4, "2024-09-30", "TagC");
        api.create("Task K", 2, null, "TagD");

        // List tasks sorted by default comparator (dueDate ascending, priority descending, id ascending)
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Verify sorted order
        assertEquals(4, tasks.size());
        assertEquals("Task H", tasks.get(0).getTitle());
        assertEquals("Task I", tasks.get(1).getTitle());
        assertEquals("Task J", tasks.get(2).getTitle());
        assertEquals("Task K", tasks.get(3).getTitle());
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task L", 2, "2024-10-30", "TagA", "TagB");
        api.create("Task M", 4, "2024-11-30", "TagB");
        api.create("Task N", 4, "2024-11-30", "TagC");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Verify summary content
        String[] expectedLines = {
                "1|Task L|2|2024-10-30|false|taga,tagb",
                "2|Task M|4|2024-11-30|false|tagb",
                "3|Task N|4|2024-11-30|false|tagc"
        };
        String expectedSummary = String.join("\n", expectedLines);
        assertEquals(expectedSummary, summary);
    }

    private Main.TaskView findTaskById(List<Main.TaskView> tasks, int id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElse(null);
    }
}