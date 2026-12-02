import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{}); // Initialize application
        api = new Main.API();
        api.reset(); // Ensure clean state before each test
    }

    @Test
    public void testCreateValidTask() {
        int id = api.create("Test Task", 3, "2024-01-10", "Tag1", "Tag2");
        assertEquals(1, id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Test Task", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertEquals("tag1,tag2", taskView.tagsCsv);
    }

    @Test
    public void testInvalidTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Tag1");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());
    }

    @Test
    public void testInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 6, "2024-01-10", "Tag1");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());
    }

    @Test
    public void testInvalidDateFormat() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 3, "invalid-date", "Tag1");
        });
        assertEquals("Invalid date format. Expected format: yyyy-MM-dd.", exception.getMessage());
    }

    @Test
    public void testEditTask() {
        int id = api.create("Initial Title", 2, "2024-02-15", "InitialTag");
        api.edit(id, "Updated Title", 4, "2024-02-16", "UpdatedTag1", "UpdatedTag2");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Updated Title", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-16", taskView.dueIso);
        assertEquals("updatedtag1,updatedtag2", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Test Task", 3, "2024-03-20", "TagToDelete");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Test Task", 2, "2024-04-30", "Tag1");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Completed Task", 2, "2024-06-01", "Tag1");
        api.setCompleted(1, true);
        api.create("Not Completed Task", 2, "2024-06-02", "Tag2");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> notCompletedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, notCompletedTasks.size());
    }

    @Test
    public void testFilterByTag() {
        api.create("Test Task 1", 2, "2024-07-01", "TagA", "TagB");
        api.create("Test Task 2", 2, "2024-07-02", "TagB");
        api.create("Test Task 3", 2, "2024-07-03", "TagC");

        List<Main.TaskView> filteredTasks = api.list(null, null, null, "tagb", null, null, null);
        assertEquals(2, filteredTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Low Priority", 1, "2024-08-01", "Tag1");
        api.create("Medium Priority", 3, "2024-08-02", "Tag2");
        api.create("High Priority", 5, "2024-08-03", "Tag3");

        List<Main.TaskView> filteredTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Medium Priority", filteredTasks.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Due Before", 2, "2024-09-01", "Tag1");
        api.create("Due On After", 2, "2024-09-02", "Tag2");
        api.create("Due On Before", 2, "2024-09-02", "Tag3");
        api.create("Due After", 2, "2024-09-03", "Tag4");

        List<Main.TaskView> filteredTasks = api.list(null, null, null, null, "2024-09-02", "2024-09-02", null);
        assertEquals(2, filteredTasks.size());
    }

    @Test
    public void testSortDefault() {
        api.create("First Task", 2, "2024-10-02", "Tag1");
        api.create("Second Task", 4, "2024-10-01", "Tag2");
        api.create("Third Task", 4, "2024-10-01", "Tag3");
        api.create("Fourth Task", 2, null, "Tag4");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Fourth Task", tasks.get(0).title); // No due date, comes first
        assertEquals("Second Task", tasks.get(1).title); // Earliest due date, same priority higher id
        assertEquals("Third Task", tasks.get(2).title); // Earliest due date, same priority lower id
        assertEquals("First Task", tasks.get(3).title); // Later due date
    }

    @Test
    public void testSummarize() {
        api.create("First Task", 2, "2024-11-01", "Tag1");
        api.create("Second Task", 4, "2024-11-02", "Tag2", "Tag3");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|First Task|2|2024-11-01|false|tag1\n2|Second Task|4|2024-11-02|false|tag2,tag3", summary);
    }
}