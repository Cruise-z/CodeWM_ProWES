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
        assertEquals(false, task1.completed);
        assertEquals("home,urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.stream().filter(task -> task.id == id2).findFirst().orElse(null);
        assertNotNull(task2);
        assertEquals("Task B", task2.title);
        assertEquals(5, task2.priority);
        assertNull(task2.dueIso);
        assertEquals(false, task2.completed);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditTask() {
        // Create a task
        int id = Main.API.create("Initial Title", 2, "2024-02-01", "Tag1");

        // Edit the task
        Main.API.edit(id, "Updated Title", 4, "2024-02-15", "Tag2", "Tag3");

        // List tasks to verify edit
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        Main.TaskView task = tasks.stream().filter(t -> t.id == id).findFirst().orElse(null);
        assertNotNull(task);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-15", task.dueIso);
        assertEquals(false, task.completed);
        assertEquals("tag1,tag2,tag3", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int id = Main.API.create("Task to Delete", 1, "2024-03-01", "TagA");

        // Delete the task
        Main.API.delete(id);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().noneMatch(task -> task.id == id));
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int id = Main.API.create("Complete Me", 5, "2024-04-01", "TagB");

        // Set task as completed
        Main.API.setCompleted(id, true);

        // List tasks to verify completion
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        Main.TaskView task = tasks.stream().filter(t -> t.id == id).findFirst().orElse(null);
        assertNotNull(task);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterTasksByCompleted() {
        // Create tasks
        Main.API.create("Completed Task", 3, "2024-05-01", "TagC");
        Main.API.create("Incomplete Task", 4, "2024-05-02", "TagD");

        // Mark one task as completed
        Main.API.setCompleted(1, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Completed Task", completedTasks.get(0).title);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Incomplete Task", incompleteTasks.get(0).title);
    }

    @Test
    public void testFilterTasksByTag() {
        // Create tasks
        Main.API.create("Task with TagX", 3, "2024-06-01", "TagX");
        Main.API.create("Task with TagY", 4, "2024-06-02", "TagY");

        // List tasks by tag
        List<Main.TaskView> taggedTasksX = Main.API.list(null, null, null, "tagx", null, null, null);
        assertEquals(1, taggedTasksX.size());
        assertEquals("Task with TagX", taggedTasksX.get(0).title);

        List<Main.TaskView> taggedTasksY = Main.API.list(null, null, null, "tagy", null, null, null);
        assertEquals(1, taggedTasksY.size());
        assertEquals("Task with TagY", taggedTasksY.get(0).title);
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        // Create tasks
        Main.API.create("High Priority", 5, "2024-07-01", "TagZ");
        Main.API.create("Medium Priority", 3, "2024-07-02", "TagW");
        Main.API.create("Low Priority", 1, "2024-07-03", "TagV");

        // List tasks by priority range
        List<Main.TaskView> midPriorityTasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(1, midPriorityTasks.size());
        assertEquals("Medium Priority", midPriorityTasks.get(0).title);

        List<Main.TaskView> highPriorityTasks = Main.API.list(null, 4, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());

        List<Main.TaskView> lowPriorityTasks = Main.API.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals("Low Priority", lowPriorityTasks.get(0).title);
    }

    @Test
    public void testFilterTasksByDueBounds() {
        // Create tasks
        Main.API.create("Task Due Early", 3, "2024-08-01", "Tag1");
        Main.API.create("Task Due Mid", 4, "2024-08-15", "Tag2");
        Main.API.create("Task Due Late", 5, "2024-08-31", "Tag3");

        // List tasks by due bounds
        List<Main.TaskView> tasksInRange = Main.API.list(null, null, null, null, "2024-08-15", "2024-08-31", null);
        assertEquals(2, tasksInRange.size());

        List<Main.TaskView> tasksBeforeMid = Main.API.list(null, null, null, null, "2024-08-15", null, null);
        assertEquals(2, tasksBeforeMid.size());

        List<Main.TaskView> tasksAfterMid = Main.API.list(null, null, null, null, null, "2024-08-15", null);
        assertEquals(2, tasksAfterMid.size());

        List<Main.TaskView> tasksOnMid = Main.API.list(null, null, null, null, "2024-08-15", "2024-08-15", null);
        assertEquals(1, tasksOnMid.size());
        assertEquals("Task Due Mid", tasksOnMid.get(0).title);
    }

    @Test
    public void testSortTasks() {
        // Create tasks
        Main.API.create("Task C", 3, "2024-09-03", "TagA");
        Main.API.create("Task B", 4, "2024-09-02", "TagB");
        Main.API.create("Task A", 5, "2024-09-01", "TagC");

        // List tasks with default sorting (dueDate asc, priority desc, id asc)
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);

        // Create tasks with null due dates for additional sorting test
        Main.API.create("Task E", 2, null, "TagD");
        Main.API.create("Task D", 2, null, "TagE");

        // List tasks again to check null due dates come last
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(5, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);
        assertEquals("Task D", tasks.get(3).title);
        assertEquals("Task E", tasks.get(4).title);
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        Main.API.create("Task X", 5, "2024-10-01", "Tag1", "Tag2");
        Main.API.create("Task Y", 4, "2024-10-02", "Tag3");
        Main.API.create("Task Z", 3, "2024-10-03", "Tag4");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);

        // Verify summary content
        String expectedSummary = "1|Task X|5|2024-10-01|false|tag1,tag2\n" +
                               "2|Task Y|4|2024-10-02|false|tag3\n" +
                               "3|Task Z|3|2024-10-03|false|tag4";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Test invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority Task", 6, "2024-11-01", "TagA");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-11-02", "TagB");
        });
        assertEquals("Title cannot be null or empty", exception.getMessage());

        // Test invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date Task", 2, "invalid-date", "TagC");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format, expected yyyy-MM-dd"));

        // Test tag normalization
        int id = Main.API.create("Normalize Tags Task", 1, "2024-11-03", " Tag D ", "TagE ", " TAGf ");
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertNotNull(task);
        assertEquals("tag d,tage,tagf", task.tagsCsv);
    }
}