import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset(); // Ensure a clean state before each test
    }

    @Test
    public void testCreateTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, id1);
        assertEquals(2, id2);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work");
        api.edit(id, "Updated Task A", 4, "2024-01-11", "Personal", "Important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> 
            task.id == id &&
            task.title.equals("Updated Task A") &&
            task.priority == 4 &&
            task.dueIso.equals("2024-01-11") &&
            task.tagsCsv.equals("important,personal")
        ));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> 
            task.id == id &&
            task.completed
        ));
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(id1, pendingTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).id);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(id2, homeTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(id2, highPriorityTasks.get(0).id);

        List<Main.TaskView> midPriorityTasks = api.list(null, 3, 3, null, null, null, null);
        assertEquals(1, midPriorityTasks.size());
        assertEquals(id1, midPriorityTasks.get(0).id);
    }

    @Test
    public void testFilterByDueDateBounds() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, "2024-01-20", "Home");

        List<Main.TaskView> tasksBefore20th = api.list(null, null, null, null, "2024-01-20", null, null);
        assertEquals(2, tasksBefore20th.size());

        List<Main.TaskView> tasksOnOrAfter20th = api.list(null, null, null, null, null, "2024-01-20", null);
        assertEquals(2, tasksOnOrAfter20th.size());

        List<Main.TaskView> tasksBetween15thAnd25th = api.list(null, null, null, null, "2024-01-25", "2024-01-15", null);
        assertEquals(2, tasksBetween15thAnd25th.size());

        List<Main.TaskView> tasksBetween10thAnd20th = api.list(null, null, null, null, "2024-01-20", "2024-01-10", null);
        assertEquals(2, tasksBetween10thAnd20th.size());

        List<Main.TaskView> tasksOn20th = api.list(null, null, null, null, "2024-01-20", "2024-01-20", null);
        assertEquals(1, tasksOn20th.size());
        assertEquals(id2, tasksOn20th.get(0).id);
    }

    @Test
    public void testDefaultSorting() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 5, "2024-01-09", "Home");
        int id4 = api.create("Task D", 5, "2024-01-09", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, tasks.size());
        assertEquals(id3, tasks.get(0).id); // Due date 2024-01-09, priority 5
        assertEquals(id4, tasks.get(1).id); // Due date 2024-01-09, priority 5, higher ID
        assertEquals(id1, tasks.get(2).id); // Due date 2024-01-10, priority 3
        assertEquals(id2, tasks.get(3).id); // Due date null, priority 5 (null dates last)
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format(
                "%d|Task A|3|2024-01-10|false|work%n" +
                "%d|Task B|5|null|true|home",
                id1, id2
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> 
            api.create("", 3, "2024-01-10", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.create("Task A", 0, "2024-01-10", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.create("Task A", 6, "2024-01-10", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.create("Task A", 3, "invalid-date", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.edit(999, "Task A", 3, "2024-01-10", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.edit(999, "", 3, "2024-01-10", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.edit(999, "Task A", 0, "2024-01-10", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.edit(999, "Task A", 6, "2024-01-10", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.edit(999, "Task A", 3, "invalid-date", "Work")
        );
    }
}