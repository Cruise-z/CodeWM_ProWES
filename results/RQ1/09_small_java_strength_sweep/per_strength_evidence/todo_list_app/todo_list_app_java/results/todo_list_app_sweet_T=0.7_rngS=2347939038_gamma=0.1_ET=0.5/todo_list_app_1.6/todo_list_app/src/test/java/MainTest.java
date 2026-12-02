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
    public void testCreateAndRetrieveTask() {
        int id = api.create("Buy groceries", 3, "2023-11-15", "shopping", "errand");
        assertNotNull(api.findById(id));

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-11-15", taskView.dueIso);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Read book", 4, "2023-11-20", "leisure");
        api.edit(id, "Finish reading book", 5, "2023-11-25", "reading");

        Main.TaskView updatedTaskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, updatedTaskView.id);
        assertEquals("Finish reading book", updatedTaskView.title);
        assertEquals(5, updatedTaskView.priority);
        assertEquals("2023-11-25", updatedTaskView.dueIso);
        assertEquals("reading", updatedTaskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Pay bills", 2, "2023-11-10", "finance");
        api.delete(id);
        assertTrue(api.findById(id).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Walk dog", 1, "2023-11-05", "pet");
        api.setCompleted(id, true);

        Main.TaskView completedTaskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(completedTaskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Task 1", 3, "2023-11-15", "work");
        int id2 = api.create("Task 2", 5, "2023-11-20", "home");
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id1, incompleteTasks.get(0).id);

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
        assertEquals(id2, completeTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        int id1 = api.create("Task 1", 3, "2023-11-15", "work");
        int id2 = api.create("Task 2", 5, "2023-11-20", "home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).id);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(id2, homeTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        int id1 = api.create("Task 1", 3, "2023-11-15", "work");
        int id2 = api.create("Task 2", 5, "2023-11-20", "home");

        List<Main.TaskView> priority3To5Tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3To5Tasks.size());

        List<Main.TaskView> priority4Tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(0, priority4Tasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        int id1 = api.create("Task 1", 3, "2023-11-15", "work");
        int id2 = api.create("Task 2", 5, "2023-11-20", "home");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2023-11-20", "2023-11-15", null);
        assertEquals(2, tasksBetweenDates.size());

        List<Main.TaskView> tasksAfterDate = api.list(null, null, null, null, null, "2023-11-18", null);
        assertEquals(1, tasksAfterDate.size());
        assertEquals(id2, tasksAfterDate.get(0).id);
    }

    @Test
    public void testSorting() {
        api.create("Task A", 3, "2023-11-15", "work");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 4, "2023-11-20", "shopping");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("3", tasks.get(0).dueIso);
        assertEquals("4", tasks.get(1).dueIso);
        assertEquals(null, tasks.get(2).dueIso);
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Buy groceries", 3, "2023-11-15", "shopping", "errand");
        int id2 = api.create("Read book", 4, "2023-11-20", "leisure");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Buy groceries|3|2023-11-15|false|errand,shopping\n" +
                     "2|Read book|4|2023-11-20|true|leisure", summary);
    }

    @Test
    public void testValidation() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-11-15", "work");
        });
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 6, "2023-11-15", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format: invalid-date", exception3.getMessage());
    }
}