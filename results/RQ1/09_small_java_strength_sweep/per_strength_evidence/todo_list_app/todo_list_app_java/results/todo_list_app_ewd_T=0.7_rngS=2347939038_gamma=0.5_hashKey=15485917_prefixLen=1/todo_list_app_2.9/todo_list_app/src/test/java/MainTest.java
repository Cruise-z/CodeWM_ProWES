import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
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
    public void testMainInitialization() {
        Main main = new Main();
        assertNotNull(main);
    }

    @Test
    public void testTaskCreationAndRetrieval() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        Main.TaskView taskB = tasks.get(1);

        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertFalse(taskA.completed);
        assertEquals("home", taskB.tagsCsv);

        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertFalse(taskB.completed);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testTaskEditing() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.edit(id, "Updated Task A", 4, "2024-02-15", "Updated Work", "Updated Urgent");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, task.id);
        assertEquals("Updated Task A", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-15", task.dueIso);
        assertFalse(task.completed);
        assertEquals("updated urgent,updated work", task.tagsCsv);
    }

    @Test
    public void testTaskDeletion() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testTaskCompletion() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.setCompleted(id, true);

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(task.completed);
    }

    @Test
    public void testTaskListingWithFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2023-12-05", "Work", "Personal");

        List<Main.TaskView> tasksByTag = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, tasksByTag.size());
        assertEquals(1, tasksByTag.get(0).id);

        List<Main.TaskView> tasksByPriority = api.list(null, 4, 4, null, null, null, null);
        assertEquals(1, tasksByPriority.size());
        assertEquals(3, tasksByPriority.get(0).id);

        List<Main.TaskView> tasksByDueDates = api.list(null, null, null, null, "2023-12-05", null, null);
        assertEquals(1, tasksByDueDates.size());
        assertEquals(3, tasksByDueDates.get(0).id);

        List<Main.TaskView> tasksByCompleted = api.list(true, null, null, null, null, null, null);
        assertTrue(tasksByCompleted.isEmpty());

        api.setCompleted(1, true);
        tasksByCompleted = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasksByCompleted.size());
        assertEquals(1, tasksByCompleted.get(0).id);

        tasksByCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasksByCompleted.size());
    }

    @Test
    public void testTaskListingWithSorters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2023-12-05", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.get(0).id);  // Task C, due date 2023-12-05
        assertEquals(3, tasks.get(1).id);  // Task A, due date 2024-01-10
        assertEquals(2, tasks.get(2).id);  // Task B, no due date
    }

    @Test
    public void testTaskSummary() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);
        String expectedSummary = String.format("1|Task A|3|2024-01-10|false|work,urgent%n2|Task B|5||true|home");
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationRules() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work", "Urgent"));
    }
}