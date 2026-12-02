import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset(); // Ensure clean setup
    }

    @Test
    void testTaskCreationEditDeleteAndCompletion() {
        int taskId1 = api.create("Task 1", 3, "2023-09-01", "Tag 1", "Tag 2");
        int taskId2 = api.create("Task 2", 5, null, "Tag 3");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Validate creation and task details
        verifyTask(tasks, taskId1, "Task 1", 3, "2023-09-01", false, Set.of("tag 1", "tag 2"));
        verifyTask(tasks, taskId2, "Task 2", 5, "", false, Set.of("tag 3"));

        // Edit task details
        api.edit(taskId2, "Task 2 Updated", 4, "2023-09-05", "Tag 4");
        tasks = api.list(null, null, null, null, null, null, null);
        verifyTask(tasks, taskId2, "Task 2 Updated", 4, "2023-09-05", false, Set.of("tag 4"));

        // Toggle completed
        api.setCompleted(taskId2, true);
        tasks = api.list(null, null, null, null, null, null, null);
        verifyTask(tasks, taskId2, "Task 2 Updated", 4, "2023-09-05", true, Set.of("tag 4"));

        // Delete task
        api.delete(taskId2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Ensure id immutability
        tasks = api.list(null, null, null, null, null, null, null);
        verifyTask(tasks, taskId1, "Task 1", 3, "2023-09-01", false, Set.of("tag 1", "tag 2"));
    }

    @Test
    void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class,
            () -> api.create("", 3, "2023-09-01")); // Empty title
        assertEquals("Title cannot be empty or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class,
            () -> api.create("Task 3", 6, "2023-09-07", "Tag 5")); // Priority out of range
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(DateTimeParseException.class,
            () -> api.create("Task 3", 5, "2023/09/07", "Tag 5")); // Invalid date format
    }

    @Test
    void testFilteringAndSorting() {
        int taskId1 = api.create("Task 3", 3, "2023-09-04", "Tag 6");
        int taskId2 = api.create("Task 4", 5, "2023-09-04", "Tag 7");
        int taskId3 = api.create("Task 5", 4, "2023-09-04", "Tag 8");

        List<Main.TaskView> tasks;

        tasks = api.list(null, 4, 5, null, null, null, null);
        verifyTaskCount(tasks, Set.of(taskId2, taskId3));

        tasks = api.list(null, null, null, "tag 6", null, null, null);
        verifyTaskCount(tasks, Set.of(taskId1));

        tasks = api.list(null, null, null, null, "2023-09-04", null, null);
        verifyTaskCount(tasks, Set.of(taskId1, taskId2, taskId3));

        tasks = api.list(null, null, null, null, null, "2023-09-04", null);
        verifyTaskCount(tasks, Set.of(taskId1, taskId2, taskId3));

        tasks = api.list(null, null, null, null, null, null, null);
        verifyTaskCount(tasks, Set.of(taskId1, taskId2, taskId3));

        tasks = api.list(null, null, null, null, null, null, "priority,asc");
        verifyTaskCount(tasks, Set.of(taskId3, taskId1, taskId2));

        tasks = api.list(null, null, null, null, null, null, "dueDate,asc");
        verifyTaskCount(tasks, Set.of(taskId3, taskId1, taskId2));

        tasks = api.list(null, null, null, null, null, null, "dueDate,desc,priority,desc,id,asc");
        verifyTaskCount(tasks, Set.of(taskId2, taskId1, taskId3));
    }

    @Test
    void testSummarizing() {
        int taskId1 = api.create("Task 6", 3, "2023-09-04", "Tag 9");
        int taskId2 = api.create("Task 7", 5, "2023-09-04", "Tag 10");
        int taskId3 = api.create("Task 8", 4, "2023-09-04", "Tag 11");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
            String.format("%d|Task 6|3|2023-09-04|false|tag 9", taskId1),
            String.format("%d|Task 7|5|2023-09-04|false|tag 10", taskId2),
            String.format("%d|Task 8|4|2023-09-04|false|tag 11", taskId3)
        );

        assertEquals(expectedSummary, summary.replaceAll(" ", ""));
    }

    private void verifyTask(List<Main.TaskView> tasks, int id, String title, int priority,
                           String dueDate, boolean isDone, Set<String> tags) {
        tasks.stream()
            .filter(task -> task.id == id)
            .findFirst()
            .ifPresentOrElse(
                task -> {
                    assertEquals(title, task.title, "Title did not match for task " + id);
                    assertEquals(priority, task.priority, "Priority did not match for task " + id);
                    assertEquals(dueDate, task.dueIso, "DueDate did not match for task " + id);
                    assertEquals(isDone, task.completed, "Completion status did not match for task " + id);
                    assertEquals(tags.toString(), task.tagsCsv, "Tags did not match for task " + id);
                },
                () -> {
                    throw new AssertionError("Task with id " + id + " not found.");
                }
            );
    }

    private void verifyTaskCount(List<Main.TaskView> tasks, Set<Integer> expectedTaskIds) {
        Set<Integer> actualIds = tasks.stream().map(task -> task.id).collect(Collectors.toSet());
        assertEquals(expectedTaskIds, actualIds, "Task count or IDs do not match.");
    }
}