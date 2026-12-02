import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset(); // Ensure clean state before each test
    }

    @Test
    void testTaskCreationEditDeleteAndCompletion() {
        int taskId1 = api.create("Task 1", 3, "2023-12-01", "Home", "Urgent");
        int taskId2 = api.create("Task 2", 5, null, "Work");

        assertEquals(2, api.list(null, null, null, null, null, null, null).size());

        api.edit(taskId1, "Updated Task 1", 4, "2023-12-02", "Home", "Personal");
        TaskView updatedTask = api.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == taskId1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));

        assertEquals("Updated Task 1", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2023-12-02", updatedTask.dueIso);
        Set<String> expectedTags = Set.of("home", "personal");
        assertEquals(expectedTags, Set.of(updatedTask.tagsCsv.split(",")));

        api.delete(taskId2);
        assertEquals(1, api.list(null, null, null, null, null, null, null).size());

        api.setCompleted(taskId1, true);
        updatedTask = api.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == taskId1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));

        assertTrue(updatedTask.completed);
    }

    @Test
    void testValidationRules() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-12-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 3", 0, "2023-12-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 3", 6, "2023-12-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 3", 3, "2023-02-30"));

        int taskId1 = api.create("Task 3", 3, "2023-12-01");

        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId1, "", 3, "2023-12-01"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId1, "Task 3", 0, "2023-12-01"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId1, "Task 3", 6, "2023-12-01"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId1, "Task 3", 3, "2023-02-30"));

        assertThrows(IllegalArgumentException.class, () -> api.edit(-1, "Task 3", 3, "2023-12-01")); // Non-existent ID
    }

    @Test
    void testFilteringAndSorting() {
        int taskId1 = api.create("Task 4", 3, "2023-12-01", "Home", "Urgent");
        int taskId2 = api.create("Task 5", 5, "2023-12-02", "Work");
        int taskId3 = api.create("Task 6", 4, "2023-12-02", "Home");

        List<TaskView> tasksByTag = api.list(null, null, null, "Home", null, null, null);
        assertEquals(2, tasksByTag.size());

        List<TaskView> tasksByPriority = api.list(null, 3, 5, null, null, null, null);
        assertEquals(3, tasksByPriority.size());

        List<TaskView> tasksByDateBounds = api.list(null, null, null, null, "2023-12-02", "2023-12-02", null);
        assertEquals(2, tasksByDateBounds.size());

        List<TaskView> tasksByCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasksByCompleted.size());

        api.setCompleted(taskId2, true);

        List<TaskView> tasksByCompletedFalse = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasksByCompletedFalse.size());

        List<TaskView> tasksByCompletedTrue = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasksByCompletedTrue.size());

        List<TaskView> tasksByCompletedNull = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasksByCompletedNull.size());

        List<TaskView> tasksSorted = api.list(null, null, null, null, null, null, null);
        assertEquals("2023-12-01", tasksSorted.get(0).dueIso);
        assertEquals("2023-12-02", tasksSorted.get(1).dueIso);
        assertEquals("2023-12-02", tasksSorted.get(2).dueIso);
    }

    @Test
    void testSummarize() {
        int taskId1 = api.create("Task 7", 3, "2023-12-01", "Home", "Urgent");
        int taskId2 = api.create("Task 8", 5, "2023-12-02", "Work");
        int taskId3 = api.create("Task 9", 4, "2023-12-02", "Home");

        List<TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
            "1|Task 7|3|2023-12-01|false|home,urgent",
            "2|Task 8|5|2023-12-02|false|work",
            "3|Task 9|4|2023-12-02|false|home");

        assertEquals(expectedSummary, summary);
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed");
        }
    }
}