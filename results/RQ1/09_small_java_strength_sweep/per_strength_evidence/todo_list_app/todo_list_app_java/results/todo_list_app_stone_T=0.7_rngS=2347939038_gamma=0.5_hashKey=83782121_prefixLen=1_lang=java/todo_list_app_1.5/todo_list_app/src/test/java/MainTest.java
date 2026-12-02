import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateAndListTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", tasks.get(0).toSummary());
        assertEquals("2|Task B|5||false|home", tasks.get(1).toSummary());
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task C", 2, "2023-12-25", "Personal");
        api.edit(taskId, "Task C Updated", 4, "2024-01-01", "Work");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("1|Task C Updated|4|2024-01-01|false|personal,work", task.toSummary());
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task D", 1, "2023-11-11", "Misc");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task E", 5, "2023-10-10", "Important");
        api.setCompleted(taskId, true);

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(task.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task F", 3, "2023-12-12", "Shopping");
        api.create("Task G", 2, null, "Errands");
        api.setCompleted(2, true);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, pendingTasks.size());
        assertEquals(1, completedTasks.size());
        assertFalse(pendingTasks.get(0).completed);
        assertTrue(completedTasks.get(0).completed);
    }

    @Test
    public void testFilterByTag() {
        api.create("Task H", 4, "2023-09-09", "Travel");
        api.create("Task I", 1, "2023-08-08", "Travel");
        api.create("Task J", 5, null, "Work");

        List<Main.TaskView> travelTasks = api.list(null, null, null, "travel", null, null, null);

        assertEquals(2, travelTasks.size());
        assertTrue(travelTasks.stream().allMatch(task -> task.tagsCsv.contains("travel")));
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task K", 1, "2023-07-07", "Low");
        api.create("Task L", 5, "2023-06-06", "High");
        api.create("Task M", 3, "2023-05-05", "Medium");

        List<Main.TaskView> mediumToHighTasks = api.list(null, 3, 5, null, null, null, null);

        assertEquals(2, mediumToHighTasks.size());
        assertTrue(mediumToHighTasks.stream().allMatch(task -> task.priority >= 3 && task.priority <= 5));
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task N", 2, "2023-04-04", "Spring Cleaning");
        api.create("Task O", 5, "2023-03-03", "Winter Tasks");
        api.create("Task P", 4, null, "No Due Date");

        List<Main.TaskView> tasksInMarch = api.list(null, null, null, null, "2023-03-31", "2023-03-01", null);

        assertEquals(1, tasksInMarch.size());
        assertEquals("2|Task O|5|2023-03-03|false|winter tasks", tasksInMarch.get(0).toSummary());
    }

    @Test
    public void testSortTasks() {
        api.create("Task Q", 5, "2023-02-02", "Zoo");
        api.create("Task R", 1, "2023-02-02", "Amusement Park");
        api.create("Task S", 3, "2023-03-03", "Library");
        api.create("Task T", 5, null, "No Due Date");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, tasks.size());
        assertEquals("4|Task T|5||false|no due date", tasks.get(0).toSummary());
        assertEquals("3|Task S|3|2023-03-03|false|library", tasks.get(1).toSummary());
        assertEquals("1|Task R|1|2023-02-02|false|amusement park", tasks.get(2).toSummary());
        assertEquals("2|Task Q|5|2023-02-02|false|zoo", tasks.get(3).toSummary());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task U", 2, "2023-01-01", "New Year");
        api.create("Task V", 5, "2023-12-31", "Year End");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task U|2|2023-01-01|false|new year\n2|Task V|5|2023-12-31|false|year end", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2023-01-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create(" ", 3, "2023-01-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task W", 0, "2023-01-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task X", 6, "2023-01-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task Y", 3, "invalid-date"));

        api.create("Task Z", 5, null, "Tag1", " Tag2 ", "Tag3 ");
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("1|Task Z|5||false|tag1,tag2,tag3", task.toSummary());
    }
}