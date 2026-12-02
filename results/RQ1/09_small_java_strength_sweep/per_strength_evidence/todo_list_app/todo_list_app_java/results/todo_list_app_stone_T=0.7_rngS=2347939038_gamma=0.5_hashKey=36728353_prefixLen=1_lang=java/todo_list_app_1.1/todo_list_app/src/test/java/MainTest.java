import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateAndListTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(t -> t.id == id1).findFirst().orElse(null);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("home,urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.stream().filter(t -> t.id == id2).findFirst().orElse(null);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id = api.create("Initial Title", 1, "2023-12-31", "Initial Tag");

        api.edit(id, "Updated Title", 2, "2024-01-01", "Updated Tag");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Updated Title", task.title);
        assertEquals(2, task.priority);
        assertEquals("2024-01-01", task.dueIso);
        assertEquals("initial tag,updated tag", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id1 = api.create("Task 1", 3, "2024-01-01");
        int id2 = api.create("Task 2", 4, "2024-01-02");

        api.delete(id1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id2, tasks.get(0).id);
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Incomplete Task", 3, "2024-01-01");

        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    void testFilterByCompleted() {
        int id1 = api.create("Task 1", 3, "2024-01-01");
        int id2 = api.create("Task 2", 4, "2024-01-02");
        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id2, incompleteTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        int id1 = api.create("Task 1", 3, "2024-01-01", "Work");
        int id2 = api.create("Task 2", 4, "2024-01-02", "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).id);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(id2, homeTasks.get(0).id);
    }

    @Test
    void testFilterByPriorityRange() {
        int id1 = api.create("Task 1", 3, "2024-01-01");
        int id2 = api.create("Task 2", 4, "2024-01-02");
        int id3 = api.create("Task 3", 5, "2024-01-03");

        List<Main.TaskView> tasksWithPriority3to5 = api.list(null, 3, 5, null, null, null, null);
        assertEquals(3, tasksWithPriority3to5.size());

        List<Main.TaskView> tasksWithPriority4to5 = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, tasksWithPriority4to5.size());

        List<Main.TaskView> tasksWithPriority3to4 = api.list(null, 3, 4, null, null, null, null);
        assertEquals(2, tasksWithPriority3to4.size());
    }

    @Test
    void testFilterByDueBounds() {
        int id1 = api.create("Task 1", 3, "2024-01-01");
        int id2 = api.create("Task 2", 4, "2024-01-02");
        int id3 = api.create("Task 3", 5, "2024-01-03");

        List<Main.TaskView> tasksOnOrBefore20240102 = api.list(null, null, null, null, "2024-01-02", null, null);
        assertEquals(2, tasksOnOrBefore20240102.size());

        List<Main.TaskView> tasksOnOrAfter20240102 = api.list(null, null, null, null, null, "2024-01-02", null);
        assertEquals(2, tasksOnOrAfter20240102.size());

        List<Main.TaskView> tasksBetween20240102And20240103 = api.list(null, null, null, null, "2024-01-03", "2024-01-02", null);
        assertEquals(2, tasksBetween20240102And20240103.size());
    }

    @Test
    void testSortTasks() {
        api.create("Task C", 3, "2024-01-03", "Tag C");
        api.create("Task A", 5, null, "Tag A");
        api.create("Task B", 5, "2024-01-02", "Tag B");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);
    }

    @Test
    void testSummarizeTasks() {
        int id1 = api.create("Task 1", 3, "2024-01-01", "Tag A", "Tag B");
        int id2 = api.create("Task 2", 4, "2024-01-02", "Tag C");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.format("%d|Task 1|3|2024-01-01|false|tag a,tag b%n%d|Task 2|4|2024-01-02|false|tag c", id1, id2);
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-01");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 0, "2024-01-01");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-01");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));
    }
}