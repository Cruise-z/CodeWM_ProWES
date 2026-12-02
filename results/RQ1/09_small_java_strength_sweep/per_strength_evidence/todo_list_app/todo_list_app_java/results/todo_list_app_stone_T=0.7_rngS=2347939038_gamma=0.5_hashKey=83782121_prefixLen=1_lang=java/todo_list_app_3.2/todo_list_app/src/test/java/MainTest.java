import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testCreateTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, id1);
        assertEquals(2, id2);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task C", 2, "2023-12-25", "Personal");
        api.edit(id, "Updated Task C", 1, "2023-12-26", "Fun");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(1, updatedTask.priority);
        assertEquals("2023-12-26", updatedTask.dueIso);
        assertEquals("fun,personal", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task D", 4, "2023-11-11");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task E", 5, "2023-10-10", "Work");

        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);
        api.setCompleted(id, true);

        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed);
    }

    @Test
    public void testListWithFilters() {
        api.create("Task F", 1, "2023-12-12", "Home");
        api.create("Task G", 5, "2023-12-13", "Work");
        api.create("Task H", 3, null, "Home", "Personal");
        api.setCompleted(3, true);

        List<Main.TaskView> tasks = api.list(false, 1, 5, "Home", "2023-12-13", "2023-12-12", null);

        assertEquals(1, tasks.size());
        assertEquals("Task F", tasks.get(0).title);
    }

    @Test
    public void testListWithSorting() {
        api.create("Task I", 1, "2023-12-12", "Home");
        api.create("Task J", 5, "2023-12-13", "Work");
        api.create("Task K", 3, null, "Home", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertEquals("Task K", tasks.get(0).title); // null dueDate first
        assertEquals("Task I", tasks.get(1).title); // earlier dueDate
        assertEquals("Task J", tasks.get(2).title); // later dueDate
    }

    @Test
    public void testSummarize() {
        api.create("Task L", 1, "2023-12-12", "Home");
        api.create("Task M", 5, "2023-12-13", "Work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task L|1|2023-12-12|false|home\n2|Task M|5|2023-12-13|false|work", summary);
    }

    @Test
    public void testValidation() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 1, "2023-12-12", "Home");
        });
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task N", 0, "2023-12-12", "Home");
        });
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task O", 1, "2023-13-13", "Home");
        });
        assertEquals("Invalid date format. Expected yyyy-MM-dd", exception3.getMessage());
    }
}