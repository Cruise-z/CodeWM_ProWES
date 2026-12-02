import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateValidTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals("Task A", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    void testCreateInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task B", 6, "2024-01-15", "Personal");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    void testCreateInvalidTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 3, "2024-01-15", "Personal");
        });
        assertEquals("Title cannot be blank", exception.getMessage());
    }

    @Test
    void testEditTask() {
        int id = api.create("Initial Title", 2, "2024-02-01", "Work");
        api.edit(id, "Updated Title", 4, "2024-02-02", "UpdatedTag");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-02", task.dueIso);
        assertEquals("updatedtag", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = api.create("Task C", 5, null, "Home");
        api.delete(id);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Task D", 1, "2024-03-01", "School");
        api.setCompleted(id, true);
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    void testFilterByCompleted() {
        api.create("Task E", 2, "2024-04-01", "Shopping");
        int id = api.create("Task F", 3, "2024-04-02", "Travel");
        api.setCompleted(id, true);
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
    }

    @Test
    void testFilterByTag() {
        api.create("Task G", 4, "2024-05-01", "Sports", "Fitness");
        api.create("Task H", 4, "2024-05-02", "Sports");
        List<Main.TaskView> sportsTasks = api.list(null, null, null, "sports", null, null, null);
        assertEquals(2, sportsTasks.size());
        List<Main.TaskView> fitnessTasks = api.list(null, null, null, "fitness", null, null, null);
        assertEquals(1, fitnessTasks.size());
    }

    @Test
    void testFilterByPriorityRange() {
        api.create("Task I", 1, "2024-06-01", "Reading");
        api.create("Task J", 4, "2024-06-02", "Study");
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        List<Main.TaskView> highPriorityTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        api.create("Task K", 2, "2024-07-01", "Doctor");
        api.create("Task L", 2, "2024-07-03", "Dentist");
        List<Main.TaskView> tasksInJuly = api.list(null, null, null, null, "2024-07-02", "2024-07-02", null);
        assertEquals(0, tasksInJuly.size());
        List<Main.TaskView> tasksOnOrBeforeJuly2 = api.list(null, null, null, null, "2024-07-02", null, null);
        assertEquals(1, tasksOnOrBeforeJuly2.size());
        List<Main.TaskView> tasksOnOrAfterJuly2 = api.list(null, null, null, null, null, "2024-07-02", null);
        assertEquals(2, tasksOnOrAfterJuly2.size());
    }

    @Test
    void testSortDefault() {
        api.create("Task M", 2, "2024-08-01", "Gym");
        api.create("Task N", 2, "2024-08-02", "Gym");
        api.create("Task O", 2, null, "Gym");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("3|Task O|2|null|false|gym", tasks.get(0).toString());
        assertEquals("1|Task M|2|2024-08-01|false|gym", tasks.get(1).toString());
        assertEquals("2|Task N|2|2024-08-02|false|gym", tasks.get(2).toString());
    }

    @Test
    void testSummarize() {
        api.create("Task P", 2, "2024-09-01", "Garden");
        api.create("Task Q", 2, "2024-09-02", "Garden");
        api.setCompleted(2, true);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task P|2|2024-09-01|false|garden\n2|Task Q|2|2024-09-02|true|garden", summary);
    }
}