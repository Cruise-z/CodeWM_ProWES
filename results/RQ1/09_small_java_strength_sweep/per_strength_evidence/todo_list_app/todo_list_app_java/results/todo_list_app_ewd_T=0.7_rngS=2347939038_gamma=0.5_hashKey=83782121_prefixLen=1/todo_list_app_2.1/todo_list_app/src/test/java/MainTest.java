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
    public void testCreateAndList() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        assertEquals(id1, task1.id);
        assertEquals("Task A", task1.title);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertFalse(task1.completed);
        assertEquals("urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.get(1);
        assertEquals(id2, task2.id);
        assertEquals("Task B", task2.title);
        assertEquals(5, task2.priority);
        assertEquals("", task2.dueIso);
        assertFalse(task2.completed);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditAndDelete() {
        int id = api.create("Task C", 2, "2023-12-25", "Personal");

        api.edit(id, "Updated Task C", 1, "2023-12-31", "Important", "Fun");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, updatedTask.priority);
        assertEquals("2023-12-31", updatedTask.dueIso);
        assertEquals("fun,important,personal", updatedTask.tagsCsv);

        api.delete(id);

        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompletedAndFilterByCompleted() {
        int id1 = api.create("Task D", 4, "2023-11-11");
        int id2 = api.create("Task E", 4, "2023-11-12");

        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(id2, pendingTasks.get(0).id);
    }

    @Test
    public void testFilterByTagAndPriorityRange() {
        api.create("Task F", 5, "2023-12-25", "Work");
        api.create("Task G", 3, "2023-12-26", "Work");
        api.create("Task H", 1, "2023-12-27", "Home");

        List<Main.TaskView> filteredTasks = api.list(null, 2, 5, "Work", null, null, null);

        assertEquals(2, filteredTasks.size());

        Main.TaskView task1 = filteredTasks.get(0);
        assertEquals(5, task1.priority);
        assertEquals("2023-12-25", task1.dueIso);
        assertEquals("work", task1.tagsCsv);

        Main.TaskView task2 = filteredTasks.get(1);
        assertEquals(3, task2.priority);
        assertEquals("2023-12-26", task2.dueIso);
        assertEquals("work", task2.tagsCsv);
    }

    @Test
    public void testSortTasks() {
        api.create("Task I", 5, "2023-12-25");
        api.create("Task J", 1, null);
        api.create("Task K", 3, "2023-12-26");
        api.create("Task L", 3, "2023-12-26");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, tasks.size());

        Main.TaskView task1 = tasks.get(0); // Lower priority, earlier dueDate
        assertEquals(5, task1.priority);
        assertEquals("2023-12-25", task1.dueIso);

        Main.TaskView task2 = tasks.get(1); // Same priority, earlier dueDate
        assertEquals(3, task2.priority);
        assertEquals("2023-12-26", task2.dueIso);

        Main.TaskView task3 = tasks.get(2); // Same priority, same dueDate, lower id
        assertEquals(3, task3.priority);
        assertEquals("2023-12-26", task3.dueIso);

        Main.TaskView task4 = tasks.get(3); // Higher priority, null dueDate
        assertEquals(1, task4.priority);
        assertEquals("", task4.dueIso);
    }

    @Test
    public void testSummarize() {
        api.create("Task M", 5, "2023-12-25");
        api.create("Task N", 1, null);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task M|5|2023-12-25|false|\n2|Task N|1||false|";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2023-12-25"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2023-12-25"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task O", 0, "2023-12-25"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task P", 6, "2023-12-25"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task Q", 3, "invalid-date"));

        int id = api.create("Task R", 3, "2023-12-25");
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, null, 0, "2023-12-25"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, null, 6, "2023-12-25"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, null, 3, "invalid-date"));
    }
}