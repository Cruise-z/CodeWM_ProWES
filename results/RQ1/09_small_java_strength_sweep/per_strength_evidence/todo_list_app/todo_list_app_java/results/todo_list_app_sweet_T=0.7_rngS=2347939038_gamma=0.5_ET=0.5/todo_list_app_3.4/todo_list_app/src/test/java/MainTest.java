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
        int id = api.create("Initial Title", 2, "2024-02-15", "OldTag");

        // Edit the task
        api.edit(id, "Updated Title", 4, "2024-02-20", "NewTag");

        // List tasks to verify changes
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView updatedTask = findTaskById(tasks, id);
        assertNotNull(updatedTask);
        assertEquals("Updated Title", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals("2024-02-20", updatedTask.getDueIso());
        assertTrue(updatedTask.getTagsCsv().contains("newtag"));
        assertFalse(updatedTask.getTagsCsv().contains("oldtag"));
    }

    @Test
    void testDeleteTask() {
        // Create a task
        int id = api.create("Task C", 2, "2024-03-01", "Temporary");

        // Delete the task
        api.delete(id);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertNull(findTaskById(tasks, id));
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = api.create("Task D", 2, "2024-04-01", "Important");

        // Mark as completed
        api.setCompleted(id, true);

        // List tasks to verify completion
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView task = findTaskById(tasks, id);
        assertNotNull(task);
        assertTrue(task.isCompleted());

        // Mark as incomplete
        api.setCompleted(id, false);

        // List tasks to verify incompletion
        tasks = api.list(null, null, null, null, null, null, null);
        task = findTaskById(tasks, id);
        assertNotNull(task);
        assertFalse(task.isCompleted());
    }

    @Test
    void testFilterByCompleted() {
        // Create tasks
        int id1 = api.create("Task E", 2, "2024-05-01", "Personal");
        int id2 = api.create("Task F", 2, "2024-05-02", "Personal");
        api.setCompleted(id2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).getId());

        // List not completed tasks
        List<Main.TaskView> notCompletedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, notCompletedTasks.size());
        assertEquals(id1, notCompletedTasks.get(0).getId());
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        int id1 = api.create("Task G", 2, "2024-06-01", "Project", "Urgent");
        int id2 = api.create("Task H", 2, "2024-06-02", "Personal");
        int id3 = api.create("Task I", 2, "2024-06-03", "Project", "Review");

        // List tasks by tag "project"
        List<Main.TaskView> projectTasks = api.list(null, null, null, "project", null, null, null);
        assertEquals(2, projectTasks.size());
        assertTrue(projectTasks.stream().anyMatch(task -> task.getId() == id1));
        assertTrue(projectTasks.stream().anyMatch(task -> task.getId() == id3));
    }

    @Test
    void testFilterByPriorityRange() {
        // Create tasks
        int id1 = api.create("Task J", 1, "2024-07-01", "Chores");
        int id2 = api.create("Task K", 3, "2024-07-02", "Chores");
        int id3 = api.create("Task L", 5, "2024-07-03", "Chores");

        // List tasks by priority range 2 to 4
        List<Main.TaskView> priorityFilteredTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, priorityFilteredTasks.size());
        assertEquals(id2, priorityFilteredTasks.get(0).getId());
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        int id1 = api.create("Task M", 2, "2024-08-01", "Travel");
        int id2 = api.create("Task N", 2, "2024-08-15", "Travel");
        int id3 = api.create("Task O", 2, "2024-08-30", "Travel");

        // List tasks by due date bounds
        List<Main.TaskView> boundedTasks = api.list(null, null, null, null, "2024-08-16", "2024-08-29", null);
        assertEquals(1, boundedTasks.size());
        assertEquals(id2, boundedTasks.get(0).getId());
    }

    @Test
    void testSortingDefault() {
        // Create tasks
        api.create("Task P", 2, "2024-09-02", "Shopping");
        api.create("Task Q", 2, "2024-09-01", "Shopping");
        api.create("Task R", 2, "2024-09-02", "Shopping");

        // List tasks and verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2024-09-01", tasks.get(0).getDueIso());
        assertEquals("2024-09-02", tasks.get(1).getDueIso());
        assertEquals("2024-09-02", tasks.get(2).getDueIso());
        assertEquals(2, tasks.get(0).getId()); // Task Q comes first due to earlier id
        assertEquals(4, tasks.get(1).getId()); // Task P comes second due to earlier id
        assertEquals(5, tasks.get(2).getId()); // Task R comes last due to latest id
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task S", 2, "2024-10-01", "Bill");
        api.create("Task T", 2, "2024-10-02", "Bill");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "3|Task S|2|2024-10-01|false|bill\n" +
                               "4|Task T|2|2024-10-02|false|bill";
        assertEquals(expectedSummary, summary);
    }

    private Main.TaskView findTaskById(List<Main.TaskView> tasks, int id) {
        return tasks.stream()
                    .filter(task -> task.getId() == id)
                    .findFirst()
                    .orElse(null);
    }
}