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
        int id = api.create("Buy groceries", 3, "2023-11-30", "shopping", "errand");
        assertNotNull(api.findById(id));

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-11-30", taskView.dueIso);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Walk dog", 4, "2023-12-01", "petcare");
        api.edit(id, "Walk cat", 5, "2023-12-02", "petcare", "urgent");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Walk cat", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2023-12-02", taskView.dueIso);
        assertEquals("petcare,urgent", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Schedule meeting", 2, "2023-11-30");
        api.delete(id);

        assertTrue(api.findById(id).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Finish report", 4, "2023-11-30");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterTasksByCompletion() {
        int id1 = api.create("Task A", 3, "2023-11-30");
        int id2 = api.create("Task B", 4, null);
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id1, incompleteTasks.get(0).id);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).id);
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Task C", 4, "2023-11-30", "work");
        api.create("Task D", 4, "2023-11-30", "personal");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> personalTasks = api.list(null, null, null, "personal", null, null, null);
        assertEquals(1, personalTasks.size());
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("Task E", 4, "2023-11-30");
        api.create("Task F", 2, "2023-11-30");

        List<Main.TaskView> priority4Tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(1, priority4Tasks.size());

        List<Main.TaskView> priority1To3Tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(1, priority1To3Tasks.size());
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task G", 4, "2023-11-30");
        api.create("Task H", 4, "2023-12-01");

        List<Main.TaskView> tasksOnOrBeforeNov30 = api.list(null, null, null, null, "2023-11-30", null, null);
        assertEquals(1, tasksOnOrBeforeNov30.size());

        List<Main.TaskView> tasksOnOrAfterNov30 = api.list(null, null, null, null, null, "2023-11-30", null);
        assertEquals(2, tasksOnOrAfterNov30.size());
    }

    @Test
    public void testSortTasksDefault() {
        api.create("Task I", 4, "2023-12-01");
        api.create("Task J", 4, "2023-11-30");
        api.create("Task K", 4, "2023-11-30");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task J", tasks.get(0).title); // 2023-11-30
        assertEquals("Task K", tasks.get(1).title); // 2023-11-30, but comes second due to lower ASCII
        assertEquals("Task I", tasks.get(2).title); // 2023-12-01
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task L", 4, "2023-11-30", "work");
        api.create("Task M", 4, "2023-11-30", "personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("3|Task L|4|2023-11-30|false|work\n4|Task M|4|2023-11-30|false|personal", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 4, "2023-11-30");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task N", 6, "2023-11-30");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task O", 4, "invalid-date");
        });
        assertEquals("Invalid date format, expected ISO format (yyyy-MM-dd)", exception.getMessage());
    }

    private Optional<Main.Task> findById(int id) {
        return api.repository.findById(id);
    }
}