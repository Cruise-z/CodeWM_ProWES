import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateValidTasks() {
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "home");

        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);

        assertEquals(2, tasks.size());
        assertEquals(1, id1);
        assertEquals(2, id2);
        assertTaskView(tasks.get(0), 1, "Task A", false, 3, "2024-01-10", "urgent,work");
        assertTaskView(tasks.get(1), 2, "Task B", false, 5, null, "home");
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        Main.API.edit(id, "Updated Task", 4, "2024-02-01", "Personal", "Updated");

        Main.TaskView task = Main.API.list(false, null, null, null, null, null, null).get(0);

        assertTaskView(task, 1, "Updated Task", false, 4, "2024-02-01", "personal,updated,work");
    }

    @Test
    public void testDeleteTask() {
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "home");

        Main.API.delete(id1);

        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals(2, tasks.get(0).id);
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        Main.API.setCompleted(id, true);

        Main.TaskView task = Main.API.list(true, null, null, null, null, null, null).get(0);

        assertTaskView(task, 1, "Task A", true, 3, "2024-01-10", "urgent,work");
    }

    @Test
    public void testFilterByCompleted() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "home");
        Main.API.setCompleted(1, true);

        List<Main.TaskView> tasks = Main.API.list(true, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals(1, tasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "home");

        List<Main.TaskView> tasks = Main.API.list(false, null, null, "work", null, null, null);

        assertEquals(1, tasks.size());
        assertEquals(1, tasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "home");

        List<Main.TaskView> tasks = Main.API.list(false, 3, 4, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals(1, tasks.get(0).id);
    }

    @Test
    public void testFilterByDueBounds() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, "2024-02-01", "home");

        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, "2024-01-31", "2024-01-01", null);

        assertEquals(1, tasks.size());
        assertEquals(1, tasks.get(0).id);
    }

    @Test
    public void testDefaultSortOrder() {
        Main.API.create("Task C", 3, "2024-02-01", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "home");
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertEquals(3, tasks.get(0).id);  // Task C, due 2024-02-01
        assertEquals(1, tasks.get(1).id);  // Task A, due 2024-01-10
        assertEquals(2, tasks.get(2).id);  // Task B, due null (should be last)
    }

    @Test
    public void testDeterministicSummarize() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "home");

        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);

        String summary = Main.API.summarize(tasks);
        assertEquals("3|Task A|3|2024-01-10|false|urgent,work\n5|Task B|5||false|home", summary);
    }

    @Test
    public void testValidationFailures() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 3, "InvalidDate", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(1, "", 3, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(1, "Task A", 0, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(1, "Task A", 6, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(1, "Task A", 3, "InvalidDate", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(1, "Task A", 3, "2024-01-10", null, "");
        });
    }

    private void assertTaskView(Main.TaskView task, int expectedId, String expectedTitle, boolean expectedCompleted, int expectedPriority, String expectedDueIso, String expectedTagsCsv) {
        assertEquals(expectedId, task.id);
        assertEquals(expectedTitle, task.title);
        assertEquals(expectedCompleted, task.completed);
        assertEquals(expectedPriority, task.priority);
        assertEquals(expectedDueIso, task.dueIso);
        assertEquals(expectedTagsCsv, task.tagsCsv);
    }
}