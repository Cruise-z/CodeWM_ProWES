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
        Main.TaskView taskView1 = findTaskById(tasks, id1);
        assertNotNull(taskView1);
        assertEquals("Task A", taskView1.title);
        assertEquals(3, taskView1.priority);
        assertEquals("2024-01-10", taskView1.dueIso);
        assertTrue(taskView1.tagsCsv.contains("work"));
        assertTrue(taskView1.tagsCsv.contains("urgent"));

        Main.TaskView taskView2 = findTaskById(tasks, id2);
        assertNotNull(taskView2);
        assertEquals("Task B", taskView2.title);
        assertEquals(5, taskView2.priority);
        assertNull(taskView2.dueIso);
        assertTrue(taskView2.tagsCsv.contains("home"));
    }

    @Test
    void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2024-02-01", "Initial Tag");

        // Edit the task
        api.edit(id, "Updated Title", 4, "2024-02-15", "Updated Tag");

        // List tasks to verify changes
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView taskView = findTaskById(tasks, id);
        assertNotNull(taskView);
        assertEquals("Updated Title", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-15", taskView.dueIso);
        assertTrue(taskView.tagsCsv.contains("updated tag"));
        assertFalse(taskView.tagsCsv.contains("initial tag"));
    }

    @Test
    void testDeleteTask() {
        // Create a task
        int id = api.create("Task C", 2, "2024-02-02", "Temporary");

        // Delete the task
        api.delete(id);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertNull(findTaskById(tasks, id));
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = api.create("Task D", 2, "2024-02-03", "Important");

        // Mark task as completed
        api.setCompleted(id, true);

        // List tasks to verify completion state
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        Main.TaskView taskView = findTaskById(tasks, id);
        assertNotNull(taskView);
        assertTrue(taskView.completed);

        // List tasks to verify incomplete state
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertNull(findTaskById(incompleteTasks, id));
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Task E", 2, "2024-02-04", "Office");
        api.create("Task F", 2, "2024-02-05", "Office");

        // List tasks filtered by tag
        List<Main.TaskView> tasks = api.list(null, null, null, "office", null, null, null);
        assertEquals(2, tasks.size());
        for (Main.TaskView taskView : tasks) {
            assertTrue(taskView.tagsCsv.contains("office"));
        }
    }

    @Test
    void testFilterByPriorityRange() {
        // Create tasks
        api.create("Task G", 1, "2024-02-06", "Low");
        api.create("Task H", 4, "2024-02-07", "High");
        api.create("Task I", 4, "2024-02-08", "High");

        // List tasks filtered by priority range
        List<Main.TaskView> tasks = api.list(null, 2, 5, null, null, null, null);
        assertEquals(2, tasks.size());
        for (Main.TaskView taskView : tasks) {
            assertTrue(taskView.priority >= 2 && taskView.priority <= 5);
        }
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        api.create("Task J", 2, "2024-02-09", "Near Term");
        api.create("Task K", 2, "2024-02-11", "Mid Term");
        api.create("Task L", 2, "2024-02-12", "Long Term");

        // List tasks filtered by due date bounds
        List<Main.TaskView> tasks = api.list(null, null, null, null, "2024-02-11", "2024-02-11", null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Task K", taskView.title);
    }

    @Test
    void testSortByDefaultComparator() {
        // Create tasks
        api.create("Task M", 2, "2024-02-15", "A");
        api.create("Task N", 4, "2024-02-15", "B");
        api.create("Task O", 4, "2024-02-15", "C");
        api.create("Task P", 2, null, "D"); // Null due date, should be last

        // List tasks to verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task N", tasks.get(0).title); // Priority 4
        assertEquals("Task O", tasks.get(1).title); // Priority 4
        assertEquals("Task M", tasks.get(2).title); // Priority 2
        assertEquals("Task P", tasks.get(3).title); // Null due date, last
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task Q", 2, "2024-02-16", "Tag1");
        api.create("Task R", 4, "2024-02-16", "Tag2");

        // List tasks and summarize
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Verify summary content
        assertEquals("3|Task Q|2|2024-02-16|false|tag1\n4|Task R|4|2024-02-16|false|tag2", summary);
    }

    private Main.TaskView findTaskById(List<Main.TaskView> tasks, int id) {
        for (Main.TaskView taskView : tasks) {
            if (taskView.id == id) {
                return taskView;
            }
        }
        return null;
    }
}