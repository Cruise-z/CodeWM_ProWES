import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

## src/test/java/MainTest.java
class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateAndListTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(id1, taskA.getId());
        assertEquals("Task A", taskA.getTitle());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());
        assertEquals(false, taskA.isCompleted());
        assertEquals("urgent,work", taskA.getTagsCsv());

        Main.TaskView taskB = tasks.get(1);
        assertEquals(id2, taskB.getId());
        assertEquals("Task B", taskB.getTitle());
        assertEquals(5, taskB.getPriority());
        assertEquals(null, taskB.getDueIso());
        assertEquals(false, taskB.isCompleted());
        assertEquals("home", taskB.getTagsCsv());
    }

    @Test
    void testEditTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id1, "Updated Task A", 4, "2024-01-15", "Personal", "Important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals("Updated Task A", taskA.getTitle());
        assertEquals(4, taskA.getPriority());
        assertEquals("2024-01-15", taskA.getDueIso());
        assertEquals("important,personal", taskA.getTagsCsv());
    }

    @Test
    void testDeleteTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        api.delete(id1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskB = tasks.get(0);
        assertEquals(id2, taskB.getId());
        assertEquals("Task B", taskB.getTitle());
        assertEquals(5, taskB.getPriority());
        assertEquals(null, taskB.getDueIso());
        assertEquals(false, taskB.isCompleted());
        assertEquals("home", taskB.getTagsCsv());
    }

    @Test
    void testSetCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        Main.TaskView taskA = completedTasks.get(0);
        assertEquals(true, taskA.isCompleted());
    }

    @Test
    void testFilterByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    void testFilterByTag() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());

        List<Main.TaskView> personalTasks = api.list(null, null, null, "personal", null, null, null);
        assertEquals(0, personalTasks.size());
    }

    @Test
    void testFilterByPriorityRange() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 1, "2024-01-12", "Study");

        List<Main.TaskView> midPriorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, midPriorityTasks.size());

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());

        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, "2024-01-15", "Home");
        int id3 = api.create("Task C", 1, "2024-01-20", "Study");

        List<Main.TaskView> tasksBefore15 = api.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(2, tasksBefore15.size());

        List<Main.TaskView> tasksAfter15 = api.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(2, tasksAfter15.size());

        List<Main.TaskView> tasksBetween10And20 = api.list(null, null, null, null, "2024-01-20", "2024-01-10", null);
        assertEquals(3, tasksBetween10And20.size());

        List<Main.TaskView> tasksBetween12And14 = api.list(null, null, null, null, "2024-01-14", "2024-01-12", null);
        assertEquals(1, tasksBetween12And14.size());
    }

    @Test
    void testSorting() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 3, "2024-01-12", "Study");
        int id4 = api.create("Task D", 3, "2024-01-10", "Travel");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals("Task A", tasks.get(0).getTitle());
        assertEquals("Task D", tasks.get(1).getTitle());
        assertEquals("Task C", tasks.get(2).getTitle());
        assertEquals("Task B", tasks.get(3).getTitle());
    }

    @Test
    void testSummarize() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
            "1|Task A|3|2024-01-10|false|urgent,work",
            "2|Task B|5|null|false|home"
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });

        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "", 3, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "Task A", 0, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "Task A", 6, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "Task A", 3, "invalid-date", "Work", "Urgent");
        });
    }

    @Test
    void testTaskNotFound() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Nonexistent Task", 3, "2024-01-10", "Work", "Urgent");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.delete(999);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(999, true);
        });
    }
}