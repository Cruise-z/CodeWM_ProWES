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
        int id3 = api.create("Task C", 4, "2024-01-20", "Home", "Personal");

        List<Main.TaskView> workTagTasks = api.list(null, null, null, "Work", null, null, null);
        List<Main.TaskView> homeTagTasks = api.list(null, null, null, "Home", null, null, null);

        assertEquals(1, workTagTasks.size());
        assertEquals(2, homeTagTasks.size());

        Main.TaskView workTask = workTagTasks.get(0);
        assertEquals("Task A", workTask.title);

        List<Main.TaskView> personalAndHomeTagTasks = api.list(null, null, null, "personal,home", null, null, null);
        assertEquals(1, personalAndHomeTagTasks.size());

        Main.TaskView personalAndHomeTask = personalAndHomeTagTasks.get(0);
        assertEquals("Task C", personalAndHomeTask.title);
    }

    @Test
    void testFilterByPriority() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 4, "2024-01-20", "Home", "Personal");

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        List<Main.TaskView> mediumPriorityTasks = api.list(null, 3, 3, null, null, null, null);

        assertEquals(2, highPriorityTasks.size());
        assertEquals(1, mediumPriorityTasks.size());

        List<String> highPriorityTitles = highPriorityTasks.stream().map(task -> task.title).collect(Collectors.toList());
        List<String> mediumPriorityTitles = mediumPriorityTasks.stream().map(task -> task.title).collect(Collectors.toList());

        assertEquals("Task B", highPriorityTitles.get(0));
        assertEquals("Task C", highPriorityTitles.get(1));
        assertEquals("Task A", mediumPriorityTitles.get(0));
    }

    @Test
    void testFilterByDueDate() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, "2024-01-20", "Home");
        int id3 = api.create("Task C", 4, "2024-01-30", "Home", "Personal");

        List<Main.TaskView> tasksBefore20th = api.list(null, null, null, null, "2024-01-20", null, null);
        List<Main.TaskView> tasksOnOrAfter20th = api.list(null, null, null, null, null, "2024-01-20", null);

        assertEquals(2, tasksBefore20th.size());
        assertEquals(2, tasksOnOrAfter20th.size());

        List<String> tasksBefore20thTitles = tasksBefore20th.stream().map(task -> task.title).collect(Collectors.toList());
        List<String> tasksOnOrAfter20thTitles = tasksOnOrAfter20th.stream().map(task -> task.title).collect(Collectors.toList());

        assertEquals("Task A", tasksBefore20thTitles.get(0));
        assertEquals("Task B", tasksBefore20thTitles.get(1));

        assertEquals("Task B", tasksOnOrAfter20thTitles.get(0));
        assertEquals("Task C", tasksOnOrAfter20thTitles.get(1));
    }

    @Test
    void testSorting() {
        int id1 = api.create("Task Alpha", 3, "2024-01-20", "Home");
        int id2 = api.create("Task Beta", 5, "2024-01-20", "Home");
        int id3 = api.create("Task Gamma", 4, "2024-01-20", "Home");
        int id4 = api.create("Task Delta", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        List<String> expectedOrderTitles = List.of("Task Alpha", "Task Gamma", "Task Beta", "Task Delta");

        List<String> actualOrderTitles = tasks.stream().map(task -> task.title).collect(Collectors.toList());

        assertEquals(expectedOrderTitles, actualOrderTitles);

        List<Integer> expectedOrderIds = List.of(id1, id3, id2, id4);

        List<Integer> actualOrderIds = tasks.stream().map(task -> task.id).collect(Collectors.toList());

        assertEquals(expectedOrderIds, actualOrderIds);
    }

    @Test
    void testSummarize() {
        int id1 = api.create("Task Alpha", 3, "2024-01-20", "Home");
        int id2 = api.create("Task Beta", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.join("\n",
            id1 + "|Task Alpha|3|2024-01-20|false|home",
            id2 + "|Task Beta|5||false|home");

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        Exception exceptionTitleEmpty = assertThrows(IllegalArgumentException.class,
            () -> api.create("", 3, "2024-01-20", "Home"));
        Exception exceptionPriorityLow = assertThrows(IllegalArgumentException.class,
            () -> api.create("Task Alpha", 0, "2024-01-20", "Home"));
        Exception exceptionPriorityHigh = assertThrows(IllegalArgumentException.class,
            () -> api.create("Task Alpha", 6, "2024-01-20", "Home"));
        Exception exceptionDateInvalid = assertThrows(IllegalArgumentException.class,
            () -> api.create("Task Alpha", 3, "2024-02-30", "Home"));
        Exception exceptionTagEmpty = assertThrows(IllegalArgumentException.class,
            () -> api.create("Task Alpha", 3, "2024-01-20", ""));

        assertEquals("Title cannot be empty or blank", exceptionTitleEmpty.getMessage());
        assertEquals("Priority must be between 1 and 5", exceptionPriorityLow.getMessage());
        assertEquals("Priority must be between 1 and 5", exceptionPriorityHigh.getMessage());
        assertEquals("Invalid date format", exceptionDateInvalid.getMessage());
        assertEquals("Tag cannot be empty or blank", exceptionTagEmpty.getMessage());
    }
}