import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]); // Initialize the application
        api = new Main.API();
        api.reset(); // Ensure a clean state
    }

    @Test
    void testCreateTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(false, taskA.completed);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(false, taskB.completed);
        assertEquals(5, taskB.priority);
        assertEquals(null, taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);

        assertEquals(1, id1);
        assertEquals(2, id2);
    }

    @Test
    void testEditTask() {
        int id = api.create("Initial Title", 3, "2024-01-10", "Tag1");

        api.edit(id, "Updated Title", 4, "2024-02-01", "Tag2", "Tag3");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Updated Title", task.title);
        assertEquals(false, task.completed);
        assertEquals(4, task.priority);
        assertEquals("2024-02-01", task.dueIso);
        assertEquals("tag2,tag3", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id1 = api.create("Task 1", 3, "2024-01-10");
        int id2 = api.create("Task 2", 5, null);

        api.delete(id1);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(2, task.id);
        assertEquals("Task 2", task.title);
        assertEquals(false, task.completed);
        assertEquals(5, task.priority);
        assertEquals(null, task.dueIso);
        assertEquals("", task.tagsCsv);

        assertThrows(IllegalArgumentException.class, () -> api.edit(id1, "Should Fail", 3, null));
        assertThrows(IllegalArgumentException.class, () -> api.setCompleted(id1, true));
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Task", 3, "2024-01-10");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(true, task.completed);
    }

    @Test
    void testFilterAndSort() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-01-09", "Home", "Personal");
        api.create("Task C", 4, "2024-01-09", "Work", "Urgent");
        api.create("Task D", 1, null, "Home");

        List<Main.TaskView> tasks = api.list(null, 3, 5, "Work", null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals("Task C", taskA.title);
        assertEquals(4, taskA.priority);
        assertEquals("2024-01-09", taskA.dueIso);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals("Task A", taskB.title);
        assertEquals(3, taskB.priority);
        assertEquals("2024-01-10", taskB.dueIso);
        assertEquals("work", taskB.tagsCsv);

        tasks = api.list(false, null, null, "Home", null, null, null);
        assertEquals(2, tasks.size());

        tasks = api.list(null, null, null, null, "2024-01-09", null, null);
        assertEquals(3, tasks.size());

        tasks = api.list(null, null, null, null, null, "2024-01-09", null);
        assertEquals(3, tasks.size());

        tasks = api.list(null, null, null, null, "2024-01-09", "2024-01-09", null);
        assertEquals(2, tasks.size());

        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        tasks = api.list(null, null, null, null, null, null, "dueDate ASC,priority DESC,id ASC");
        assertEquals(4, tasks.size());

        Main.TaskView earliestTask = tasks.get(0);
        assertEquals("Task B", earliestTask.title);
        assertEquals("2024-01-09", earliestTask.dueIso);
    }

    @Test
    void testSummarize() {
        api.create("Task 1", 3, "2024-01-10", "Work");
        api.create("Task 2", 5, null, "Home", "Personal");
        api.create("Task 3", 4, "2024-01-09", "Work", "Urgent");
        api.create("Task 4", 1, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.join("\n",
            "3|Task 3|4|2024-01-09|false|urgent,work",
            "1|Task 1|3|2024-01-10|false|work",
            "2|Task 2|5|null|false|home,personal",
            "4|Task 4|1|null|false|home"
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 3, "invalid-date"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, null, 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task", 3, "invalid-date"));
    }
}