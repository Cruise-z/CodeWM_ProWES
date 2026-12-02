import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Arrays;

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

        assertEquals(1, id1);
        assertEquals(2, id2);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(task -> task.getId() == 1).findFirst().orElse(null);
        Main.TaskView taskB = tasks.stream().filter(task -> task.getId() == 2).findFirst().orElse(null);

        assertEquals("Task A", taskA.getTitle());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());
        assertEquals("work,urgent", taskA.getTagsCsv());

        assertEquals("Task B", taskB.getTitle());
        assertEquals(5, taskB.getPriority());
        assertEquals("", taskB.getDueIso());
        assertEquals("home", taskB.getTagsCsv());
    }

    @Test
    void testEditTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        api.edit(id1, "Task AA", 4, "2024-01-11", "Home", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskAA = tasks.stream().filter(task -> task.getId() == 1).findFirst().orElse(null);
        assertEquals("Task AA", taskAA.getTitle());
        assertEquals(4, taskAA.getPriority());
        assertEquals("2024-01-11", taskAA.getDueIso());
        assertEquals("home,personal,work", taskAA.getTagsCsv());
    }

    @Test
    void testDeleteTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasksBeforeDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasksBeforeDelete.size());

        api.delete(id1);

        List<Main.TaskView> tasksAfterDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());

        Main.TaskView remainingTask = tasksAfterDelete.stream().filter(task -> task.getId() == 2).findFirst().orElse(null);
        assertEquals("Task B", remainingTask.getTitle());
        assertEquals(5, remainingTask.getPriority());
        assertEquals("", remainingTask.getDueIso());
        assertEquals("home", remainingTask.getTagsCsv());
    }

    @Test
    void testSetTaskCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasksBeforeCompletion = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasksBeforeCompletion.size());

        api.setCompleted(id1, true);

        List<Main.TaskView> tasksAfterCompletion = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasksAfterCompletion.size());

        Main.TaskView completedTask = tasksAfterCompletion.stream().filter(task -> task.getId() == 1).findFirst().orElse(null);
        Main.TaskView pendingTask = tasksAfterCompletion.stream().filter(task -> task.getId() == 2).findFirst().orElse(null);

        assertEquals(true, completedTask.isCompleted());
        assertEquals(false, pendingTask.isCompleted());
    }

    @Test
    void testFilterTasksByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());

        assertEquals(1, completedTasks.get(0).getId());
        assertEquals(2, pendingTasks.get(0).getId());
    }

    @Test
    void testFilterTasksByTag() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 4, "2024-01-12", "Home", "Personal");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        List<Main.TaskView> personalTasks = api.list(null, null, null, "personal", null, null, null);

        assertEquals(1, workTasks.size());
        assertEquals(2, homeTasks.size());
        assertEquals(1, personalTasks.size());

        assertEquals(1, workTasks.get(0).getId());

        List<Integer> expectedHomeIds = Arrays.asList(2, 3);
        List<Integer> actualHomeIds = homeTasks.stream().map(Main.TaskView::getId).collect(Collectors.toList());
        assertEquals(expectedHomeIds, actualHomeIds);

        assertEquals(3, personalTasks.get(0).getId());
    }

    @Test
    void testFilterTasksByPriorityRange() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 4, "2024-01-12", "Home", "Personal");

        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 3, null, null, null, null);
        List<Main.TaskView> mediumHighPriorityTasks = api.list(null, 3, 5, null, null, null, null);

        assertEquals(1, lowPriorityTasks.size());
        assertEquals(3, mediumHighPriorityTasks.size());

        assertEquals(1, lowPriorityTasks.get(0).getId());

        List<Integer> expectedMediumHighIds = Arrays.asList(1, 3, 2);
        List<Integer> actualMediumHighIds = mediumHighPriorityTasks.stream().map(Main.TaskView::getId).collect(Collectors.toList());
        assertEquals(expectedMediumHighIds, actualMediumHighIds);
    }

    @Test
    void testFilterTasksByDueDateBounds() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, "2024-01-12", "Home");
        int id3 = api.create("Task C", 4, "2024-01-09", "Home", "Personal");

        List<Main.TaskView> tasksBefore20240112 = api.list(null, null, null, null, "2024-01-12", null, null);
        List<Main.TaskView> tasksOnOrAfter20240112 = api.list(null, null, null, null, null, "2024-01-12", null);
        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2024-01-12", "2024-01-09", null);

        assertEquals(2, tasksBefore20240112.size());
        assertEquals(2, tasksOnOrAfter20240112.size());
        assertEquals(3, tasksBetweenDates.size());

        List<Integer> expectedBefore20240112Ids = Arrays.asList(3, 1);
        List<Integer> actualBefore20240112Ids = tasksBefore20240112.stream().map(Main.TaskView::getId).collect(Collectors.toList());
        assertEquals(expectedBefore20240112Ids, actualBefore20240112Ids);

        List<Integer> expectedOnOrAfter20240112Ids = Arrays.asList(2, 1);
        List<Integer> actualOnOrAfter20240112Ids = tasksOnOrAfter20240112.stream().map(Main.TaskView::getId).collect(Collectors.toList());
        assertEquals(expectedOnOrAfter20240112Ids, actualOnOrAfter20240112Ids);
    }

    @Test
    void testSummarizeTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("1|Task A|3|2024-01-10|true|work%n" +
                                               "2|Task B|5||false|home");

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        Exception exceptionTitleNull = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 3, "2024-01-10", "Work");
        });

        Exception exceptionTitleEmpty = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });

        Exception exceptionPriorityLow = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work");
        });

        Exception exceptionPriorityHigh = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });

        Exception exceptionDateInvalid = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "2024-01-32", "Work");
        });

        assertEquals("Title cannot be null or blank", exceptionTitleNull.getMessage());
        assertEquals("Title cannot be null or blank", exceptionTitleEmpty.getMessage());
        assertEquals("Priority must be between 1 and 5", exceptionPriorityLow.getMessage());
        assertEquals("Priority must be between 1 and 5", exceptionPriorityHigh.getMessage());
        assertEquals("Invalid date format", exceptionDateInvalid.getMessage());
    }
}