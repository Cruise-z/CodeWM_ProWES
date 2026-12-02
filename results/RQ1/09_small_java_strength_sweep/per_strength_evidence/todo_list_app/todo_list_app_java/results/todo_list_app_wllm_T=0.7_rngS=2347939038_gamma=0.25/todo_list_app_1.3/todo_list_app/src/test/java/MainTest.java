import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateAndListTasks() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Verify task count
        assertEquals(2, tasks.size());

        // Verify task details
        Main.TaskView task1 = tasks.stream().filter(task -> task.id == id1).findFirst().orElse(null);
        assertNotNull(task1);
        assertEquals("Task A", task1.title);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertEquals("home,urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.stream().filter(task -> task.id == id2).findFirst().orElse(null);
        assertNotNull(task2);
        assertEquals("Task B", task2.title);
        assertEquals(5, task2.priority);
        assertNull(task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditTask() {
        // Create a task
        int id = Main.API.create("Initial Title", 2, "2024-02-15", "Tag1");

        // Edit the task
        Main.API.edit(id, "Updated Title", 4, "2024-02-16", "Tag1", "Tag2");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Verify task details
        Main.TaskView task = tasks.stream().filter(t -> t.id == id).findFirst().orElse(null);
        assertNotNull(task);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-16", task.dueIso);
        assertEquals("tag1,tag2", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int id = Main.API.create("Task to Delete", 1, "2024-03-20", "Cleanup");

        // Delete the task
        Main.API.delete(id);

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Verify task count
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompletedAndFilterByCompleted() {
        // Create tasks
        Main.API.create("Task C", 3, "2024-04-01", "Work");
        Main.API.create("Task D", 4, "2024-04-02", "Home");

        // Set completion
        Main.API.setCompleted(1, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);

        // Verify completed task count
        assertEquals(1, completedTasks.size());

        // Verify completed task details
        Main.TaskView completedTask = completedTasks.get(0);
        assertEquals("Task C", completedTask.title);
        assertTrue(completedTask.completed);

        // List non-completed tasks
        List<Main.TaskView> nonCompletedTasks = Main.API.list(false, null, null, null, null, null, null);

        // Verify non-completed task count
        assertEquals(1, nonCompletedTasks.size());

        // Verify non-completed task details
        Main.TaskView nonCompletedTask = nonCompletedTasks.get(0);
        assertEquals("Task D", nonCompletedTask.title);
        assertFalse(nonCompletedTask.completed);
    }

    @Test
    public void testFilterByPriorityAndTag() {
        // Create tasks
        Main.API.create("Task E", 1, "2024-05-01", "TagA");
        Main.API.create("Task F", 3, "2024-05-02", "TagB");
        Main.API.create("Task G", 5, "2024-05-03", "TagA", "TagB");

        // Filter by priority range
        List<Main.TaskView> priorityFilteredTasks = Main.API.list(null, 2, 4, null, null, null, null);

        // Verify priority filtered task count
        assertEquals(1, priorityFilteredTasks.size());

        // Verify priority filtered task details
        Main.TaskView priorityFilteredTask = priorityFilteredTasks.get(0);
        assertEquals("Task F", priorityFilteredTask.title);
        assertEquals(3, priorityFilteredTask.priority);

        // Filter by tag
        List<Main.TaskView> tagFilteredTasks = Main.API.list(null, null, null, "TagA", null, null, null);

        // Verify tag filtered task count
        assertEquals(2, tagFilteredTasks.size());

        // Verify tag filtered task details
        Main.TaskView tagFilteredTask1 = tagFilteredTasks.stream().filter(task -> task.title.equals("Task E")).findFirst().orElse(null);
        assertNotNull(tagFilteredTask1);
        assertEquals("Task E", tagFilteredTask1.title);
        assertEquals("taga", tagFilteredTask1.tagsCsv);

        Main.TaskView tagFilteredTask2 = tagFilteredTasks.stream().filter(task -> task.title.equals("Task G")).findFirst().orElse(null);
        assertNotNull(tagFilteredTask2);
        assertEquals("Task G", tagFilteredTask2.title);
        assertEquals("taga,tagb", tagFilteredTask2.tagsCsv);
    }

    @Test
    public void testSortTasks() {
        // Create tasks
        Main.API.create("Task H", 3, "2024-06-01", "TagX");
        Main.API.create("Task I", 5, null, "TagY");
        Main.API.create("Task J", 2, "2024-06-02", "TagZ");
        Main.API.create("Task K", 4, "2024-06-01", "TagW");

        // List and sort tasks by default comparator
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Verify task order (dueDate ascending, priority descending, id ascending)
        assertEquals(4, tasks.size());
        assertEquals("Task I", tasks.get(0).title); // Null dueDate comes first
        assertEquals("Task H", tasks.get(1).title); // Same dueDate, higher priority first
        assertEquals("Task K", tasks.get(2).title); // Same dueDate, higher priority first
        assertEquals("Task J", tasks.get(3).title); // Later dueDate

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "2|Task I|5|null|false|tagy\n" +
                                 "1|Task H|3|2024-06-01|false|tagx\n" +
                                 "4|Task K|4|2024-06-01|false|tagw\n" +
                                 "3|Task J|2|2024-06-02|false|tagz";

        // Verify summary
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-07-01", "TagA");
        });
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        // Invalid priority
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task L", 6, "2024-07-02", "TagB");
        });
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        // Invalid due date format
        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task M", 4, "invalid-date", "TagC");
        });
        assertTrue(exception3.getMessage().startsWith("Invalid date format"));

        // Tag normalization
        int id = Main.API.create("Task N", 2, "2024-07-03", " TAG1 ", " Tag2 ");
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        Main.TaskView task = tasks.stream().filter(t -> t.id == id).findFirst().orElse(null);
        assertNotNull(task);
        assertEquals("tag1,tag2", task.tagsCsv);
    }
}