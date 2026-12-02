import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(task -> task.id == id1).findFirst().orElseThrow();
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("home,urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.stream().filter(task -> task.id == id2).findFirst().orElseThrow();
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertEquals("", taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        api.edit(id1, "Task Alpha", 4, "2024-02-01", "Home", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView editedTask = tasks.stream().filter(task -> task.id == id1).findFirst().orElseThrow();
        assertEquals("Task Alpha", editedTask.title);
        assertEquals(4, editedTask.priority);
        assertEquals("2024-02-01", editedTask.dueIso);
        assertEquals("home,personal,work", editedTask.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        api.delete(id1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView remainingTask = tasks.stream().filter(task -> task.id == id2).findFirst().orElseThrow();
        assertEquals("Task B", remainingTask.title);
    }

    @Test
    void testSetTaskCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());

        Main.TaskView completedTask = completedTasks.get(0);
        assertEquals("Task A", completedTask.title);

        Main.TaskView pendingTask = pendingTasks.get(0);
        assertEquals("Task B", pendingTask.title);
    }

    @Test
    void testFilterByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());

        Main.TaskView completedTask = completedTasks.get(0);
        assertEquals("Task A", completedTask.title);

        Main.TaskView pendingTask = pendingTasks.get(0);
        assertEquals("Task B", pendingTask.title);
    }

    @Test
    void testFilterByTag() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 4, "2024-01-15", "Home", "Personal");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);

        assertEquals(1, workTasks.size());
        assertEquals(2, homeTasks.size());

        Main.TaskView workTask = workTasks.get(0);
        assertEquals("Task A", workTask.title);

        List<String> homeTaskTitles = homeTasks.stream().map(task -> task.title).collect(Collectors.toList());
        assertTrue(homeTaskTitles.contains("Task B"));
        assertTrue(homeTaskTitles.contains("Task C"));
    }

    @Test
    void testFilterByPriority() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 4, "2024-01-15", "Home", "Personal");

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        List<Main.TaskView> mediumPriorityTasks = api.list(null, 3, 3, null, null, null, null);

        assertEquals(2, highPriorityTasks.size());
        assertEquals(1, mediumPriorityTasks.size());

        List<String> highPriorityTaskTitles = highPriorityTasks.stream().map(task -> task.title).collect(Collectors.toList());
        assertTrue(highPriorityTaskTitles.contains("Task B"));
        assertTrue(highPriorityTaskTitles.contains("Task C"));

        Main.TaskView mediumPriorityTask = mediumPriorityTasks.get(0);
        assertEquals("Task A", mediumPriorityTask.title);
    }

    @Test
    void testFilterByDueDate() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, "2024-01-01", "Home");
        int id3 = api.create("Task C", 4, "2024-01-20", "Home", "Personal");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2024-01-20", "2024-01-01", null);
        List<Main.TaskView> tasksBeforeDate = api.list(null, null, null, null, "2024-01-09", null, null);
        List<Main.TaskView> tasksAfterDate = api.list(null, null, null, null, null, "2024-01-21", null);

        assertEquals(3, tasksBetweenDates.size());
        assertEquals(0, tasksBeforeDate.size());
        assertEquals(0, tasksAfterDate.size());

        List<String> tasksBetweenDatesTitles = tasksBetweenDates.stream().map(task -> task.title).collect(Collectors.toList());
        assertTrue(tasksBetweenDatesTitles.contains("Task A"));
        assertTrue(tasksBetweenDatesTitles.contains("Task B"));
        assertTrue(tasksBetweenDatesTitles.contains("Task C"));
    }

    @Test
    void testSorting() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, "2024-01-01", "Home");
        int id3 = api.create("Task C", 4, "2024-01-01", "Home", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());

        assertEquals("Task B", tasks.get(0).title);
        assertEquals("Task C", tasks.get(1).title);
        assertEquals("Task A", tasks.get(2).title);
    }

    @Test
    void testSummarize() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 4, "2024-01-01", "Home", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("1|Task A|3|2024-01-10|false|work%n" +
                                               "2|Task B|5||false|home%n" +
                                               "3|Task C|4|2024-01-01|false|home,personal");

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "2024-02-30", "Work");
        });

        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "", 3, "2024-01-10", "Work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "Task A", 0, "2024-01-10", "Work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "Task A", 6, "2024-01-10", "Work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "Task A", 3, "2024-02-30", "Work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(-1, "Task A", 3, "2024-01-10", "Work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.delete(-1);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(-1, true);
        });
    }

    private <E> void assertTrue(E element, java.util.function.Predicate<? super E> predicate) {
        if (!predicate.test(element)) {
            throw new AssertionError("Assertion failed: Element does not satisfy the condition.");
        }
    }
}