import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap the application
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
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("home,urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = findTaskById(tasks, id2);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2024-02-15", "Initial Tag");

        // Edit the task
        api.edit(id, "Updated Title", 4, "2024-02-16", "Updated Tag");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Verify task details
        assertEquals(1, tasks.size());
        Main.TaskView task = findTaskById(tasks, id);
        assertNotNull(task);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-16", task.dueIso);
        assertEquals("initial tag,updated tag", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        // Create tasks
        int id1 = api.create("Task C", 2, "2024-02-20", "Tag1");
        int id2 = api.create("Task D", 4, "2024-02-21", "Tag2");

        // Delete a task
        api.delete(id1);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Verify task details
        assertEquals(1, tasks.size());
        Main.TaskView task = findTaskById(tasks, id2);
        assertNotNull(task);
        assertEquals("Task D", task.title);
        assertNull(findTaskById(tasks, id1));
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = api.create("Task E", 2, "2024-02-25", "Tag3");

        // Set task as completed
        api.setCompleted(id, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Verify task details
        assertEquals(1, tasks.size());
        Main.TaskView task = findTaskById(tasks, id);
        assertNotNull(task);
        assertTrue(task.completed);
    }

    @Test
    void testFilterByCompleted() {
        // Create tasks
        int id1 = api.create("Task F", 2, "2024-03-01", "Tag4");
        int id2 = api.create("Task G", 4, "2024-03-02", "Tag5");
        api.setCompleted(id2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertNotNull(findTaskById(completedTasks, id2));

        // List not completed tasks
        List<Main.TaskView> notCompletedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, notCompletedTasks.size());
        assertNotNull(findTaskById(notCompletedTasks, id1));
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        int id1 = api.create("Task H", 2, "2024-03-05", "Tag6");
        int id2 = api.create("Task I", 4, "2024-03-06", "Tag7");
        int id3 = api.create("Task J", 3, "2024-03-07", "Tag6");

        // List tasks by tag
        List<Main.TaskView> tasksByTag = api.list(null, null, null, "tag6", null, null, null);
        assertEquals(2, tasksByTag.size());
        assertNotNull(findTaskById(tasksByTag, id1));
        assertNotNull(findTaskById(tasksByTag, id3));
    }

    @Test
    void testFilterByPriorityRange() {
        // Create tasks
        int id1 = api.create("Task K", 2, "2024-03-10", "Tag8");
        int id2 = api.create("Task L", 4, "2024-03-11", "Tag9");
        int id3 = api.create("Task M", 3, "2024-03-12", "Tag10");

        // List tasks by priority range
        List<Main.TaskView> tasksByPriority = api.list(null, 2, 4, null, null, null, null);
        assertEquals(3, tasksByPriority.size());
        assertNotNull(findTaskById(tasksByPriority, id1));
        assertNotNull(findTaskById(tasksByPriority, id2));
        assertNotNull(findTaskById(tasksByPriority, id3));
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        int id1 = api.create("Task N", 2, "2024-03-15", "Tag11");
        int id2 = api.create("Task O", 4, "2024-03-16", "Tag12");
        int id3 = api.create("Task P", 3, "2024-03-14", "Tag13");

        // List tasks by due date bounds
        List<Main.TaskView> tasksByDue = api.list(null, null, null, null, "2024-03-16", "2024-03-14", null);
        assertEquals(3, tasksByDue.size());
        assertNotNull(findTaskById(tasksByDue, id1));
        assertNotNull(findTaskById(tasksByDue, id2));
        assertNotNull(findTaskById(tasksByDue, id3));
    }

    @Test
    void testSortTasks() {
        // Create tasks
        api.create("Task Q", 2, "2024-03-20", "Tag14");
        api.create("Task R", 4, "2024-03-19", "Tag15");
        api.create("Task S", 3, "2024-03-19", "Tag16");

        // List tasks and verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task S", tasks.get(0).title); // Same due date, higher priority
        assertEquals("Task R", tasks.get(1).title); // Same due date, lower priority
        assertEquals("Task Q", tasks.get(2).title); // Later due date
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        int id1 = api.create("Task T", 2, "2024-03-25", "Tag17");
        int id2 = api.create("Task U", 4, "2024-03-24", "Tag18");
        api.setCompleted(id2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task T|2|2024-03-25|false|tag17\n2|Task U|4|2024-03-24|true|tag18";
        assertEquals(expectedSummary, summary);
    }

    private Main.TaskView findTaskById(List<Main.TaskView> tasks, int id) {
        for (Main.TaskView task : tasks) {
            if (task.id == id) {
                return task;
            }
        }
        return null;
    }
}