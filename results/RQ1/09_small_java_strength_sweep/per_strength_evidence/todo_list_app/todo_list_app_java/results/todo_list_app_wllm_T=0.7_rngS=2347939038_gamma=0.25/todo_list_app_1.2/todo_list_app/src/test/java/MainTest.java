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

        // Set completion status
        Main.API.setCompleted(2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);

        // Verify completed task count
        assertEquals(1, completedTasks.size());

        // Verify completed task details
        Main.TaskView completedTask = completedTasks.get(0);
        assertEquals("Task D", completedTask.title);
        assertTrue(completedTask.completed);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);

        // Verify incomplete task count
        assertEquals(1, incompleteTasks.size());

        // Verify incomplete task details
        Main.TaskView incompleteTask = incompleteTasks.get(0);
        assertEquals("Task C", incompleteTask.title);
        assertFalse(incompleteTask.completed);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        Main.API.create("Task E", 3, "2024-05-01", "Project", "Meeting");
        Main.API.create("Task F", 2, "2024-05-02", "Project");

        // List tasks by tag
        List<Main.TaskView> filteredTasks = Main.API.list(null, null, null, "project", null, null, null);

        // Verify task count
        assertEquals(2, filteredTasks.size());

        // Verify task details
        Main.TaskView taskE = filteredTasks.stream().filter(task -> task.title.equals("Task E")).findFirst().orElse(null);
        assertNotNull(taskE);
        assertEquals("project,meeting", taskE.tagsCsv);

        Main.TaskView taskF = filteredTasks.stream().filter(task -> task.title.equals("Task F")).findFirst().orElse(null);
        assertNotNull(taskF);
        assertEquals("project", taskF.tagsCsv);
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        Main.API.create("Task G", 1, "2024-06-01", "Low");
        Main.API.create("Task H", 4, "2024-06-02", "High");
        Main.API.create("Task I", 3, "2024-06-03", "Medium");

        // List tasks by priority range
        List<Main.TaskView> filteredTasks = Main.API.list(null, 2, 4, null, null, null, null);

        // Verify task count
        assertEquals(2, filteredTasks.size());

        // Verify task details
        Main.TaskView taskH = filteredTasks.stream().filter(task -> task.title.equals("Task H")).findFirst().orElse(null);
        assertNotNull(taskH);
        assertEquals(4, taskH.priority);

        Main.TaskView taskI = filteredTasks.stream().filter(task -> task.title.equals("Task I")).findFirst().orElse(null);
        assertNotNull(taskI);
        assertEquals(3, taskI.priority);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        Main.API.create("Task J", 2, "2024-07-01", "Event");
        Main.API.create("Task K", 3, "2024-07-15", "Deadline");
        Main.API.create("Task L", 4, "2024-07-30", "Review");

        // List tasks by due bounds
        List<Main.TaskView> filteredTasks = Main.API.list(null, null, null, null, "2024-07-15", "2024-07-30", null);

        // Verify task count
        assertEquals(2, filteredTasks.size());

        // Verify task details
        Main.TaskView taskK = filteredTasks.stream().filter(task -> task.title.equals("Task K")).findFirst().orElse(null);
        assertNotNull(taskK);
        assertEquals("2024-07-15", taskK.dueIso);

        Main.TaskView taskL = filteredTasks.stream().filter(task -> task.title.equals("Task L")).findFirst().orElse(null);
        assertNotNull(taskL);
        assertEquals("2024-07-30", taskL.dueIso);
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        Main.API.create("Task M", 3, "2024-08-01", "Work");
        Main.API.create("Task N", 4, "2024-08-02", "Home");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);

        // Verify summary content
        assertEquals("1|Task M|3|2024-08-01|false|work\n2|Task N|4|2024-08-02|false|home", summary);
    }

    @Test
    public void testValidationFailures() {
        // Test invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-09-01", "Invalid");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Test invalid priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Valid Title", 6, "2024-09-02", "Valid");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Test invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Valid Title", 3, "invalid-date", "Valid");
        });
        assertTrue(dateException.getMessage().startsWith("Invalid date format"));

        // Test normalizing tags
        int id = Main.API.create("Normalize Tags Task", 2, "2024-09-03", "Tag1  ", "   TAG2", "tag3", "tag3", " tag2 ");
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).stream()
                .filter(t -> t.id == id)
                .findFirst()
                .orElse(null);
        assertNotNull(task);
        assertEquals("tag1,tag2,tag3", task.tagsCsv);
    }
}