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
        api.reset();
    }

    @Test
    public void testCreateAndListTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        assertTrue(tasks.stream().anyMatch(task -> task.id == id1 && task.title.equals("Task A") && task.priority == 3));
        assertTrue(tasks.stream().anyMatch(task -> task.id == id2 && task.title.equals("Task B") && task.priority == 5));
    }

    @Test
    public void testEditTask() {
        int id = api.create("Initial Title", 2, "2024-01-15", "Tag1");

        api.edit(id, "Updated Title", 4, "2024-01-20", "Tag2");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(id, task.id);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-01-20", task.dueIso);
        assertEquals("tag2", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id1 = api.create("Task 1", 1, "2024-02-01");
        int id2 = api.create("Task 2", 2, "2024-02-02");

        api.delete(id1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id2, tasks.get(0).id);
    }

    @Test
    public void testSetCompleted() {
        int id1 = api.create("Task 1", 1, "2024-02-01");
        int id2 = api.create("Task 2", 2, "2024-02-02");

        api.setCompleted(id1, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id1, tasks.get(0).id);
        assertTrue(tasks.get(0).completed);

        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id2, tasks.get(0).id);
        assertFalse(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Task 1", 1, "2024-02-01");
        int id2 = api.create("Task 2", 2, "2024-02-02");
        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(id2, pendingTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 1, "2024-02-01", "Work", "Tag1");
        api.create("Task B", 2, "2024-02-02", "Home", "Tag2");
        api.create("Task C", 3, "2024-02-03", "Work", "Tag1");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());
        assertTrue(workTasks.stream().anyMatch(task -> task.title.equals("Task A")));
        assertTrue(workTasks.stream().anyMatch(task -> task.title.equals("Task C")));

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("Task B", homeTasks.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 1, "2024-02-01");
        api.create("Task B", 3, "2024-02-02");
        api.create("Task C", 5, "2024-02-03");

        List<Main.TaskView> priority2To4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, priority2To4Tasks.size());
        assertEquals("Task B", priority2To4Tasks.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 1, "2024-02-01");
        api.create("Task B", 2, "2024-02-02");
        api.create("Task C", 3, "2024-02-03");
        api.create("Task D", 4, null);

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2024-02-02", "2024-02-03", null);
        assertEquals(2, tasksBetweenDates.size());
        assertTrue(tasksBetweenDates.stream().anyMatch(task -> task.title.equals("Task B")));
        assertTrue(tasksBetweenDates.stream().anyMatch(task -> task.title.equals("Task C")));

        List<Main.TaskView> tasksOnOrBeforeDate = api.list(null, null, null, null, "2024-02-02", null, null);
        assertEquals(2, tasksOnOrBeforeDate.size());
        assertTrue(tasksOnOrBeforeDate.stream().anyMatch(task -> task.title.equals("Task A")));
        assertTrue(tasksOnOrBeforeDate.stream().anyMatch(task -> task.title.equals("Task B")));

        List<Main.TaskView> tasksOnOrAfterDate = api.list(null, null, null, null, null, "2024-02-02", null);
        assertEquals(3, tasksOnOrAfterDate.size());
        assertTrue(tasksOnOrAfterDate.stream().anyMatch(task -> task.title.equals("Task B")));
        assertTrue(tasksOnOrAfterDate.stream().anyMatch(task -> task.title.equals("Task C")));
        assertTrue(tasksOnOrAfterDate.stream().anyMatch(task -> task.title.equals("Task D")));

        List<Main.TaskView> tasksWithNullDueDate = api.list(null, null, null, null, "2024-01-31", "2024-01-31", null);
        assertEquals(1, tasksWithNullDueDate.size());
        assertEquals("Task D", tasksWithNullDueDate.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 1, "2024-02-02");
        api.create("Task B", 2, "2024-02-01");
        api.create("Task C", 2, "2024-02-01");
        api.create("Task D", 3, null);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals("Task D", tasks.get(0).title); // Null dueDate comes first
        assertEquals("Task B", tasks.get(1).title); // Lower priority
        assertEquals("Task C", tasks.get(2).title); // Same priority, lower id
        assertEquals("Task A", tasks.get(3).title); // Higher dueDate
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 1, "2024-02-01", "Work", "Tag1");
        api.create("Task B", 2, "2024-02-02", "Home", "Tag2");
        api.create("Task C", 3, null, "Work", "Tag1");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.join("\n",
            "1|Task A|1|2024-02-01|false|tag1,work",
            "2|Task B|2|2024-02-02|false|home,tag2",
            "3|Task C|3||false|tag1,work"
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 1, "2024-02-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 1, "2024-02-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-02-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-02-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 1, "invalid-date"));

        int id = api.create("Task A", 1, "2024-02-01");
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "", 1, "2024-02-01"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, null, 1, "2024-02-01"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 0, "2024-02-01"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 6, "2024-02-01"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 1, "invalid-date"));
    }
}