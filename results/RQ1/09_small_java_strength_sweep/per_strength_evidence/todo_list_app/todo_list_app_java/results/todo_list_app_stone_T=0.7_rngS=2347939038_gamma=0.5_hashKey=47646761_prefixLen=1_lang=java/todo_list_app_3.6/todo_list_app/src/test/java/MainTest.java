import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testMainDoesNothing() {
        Main.main(new String[]{});
    }

    @Test
    void testCreateValidTask() {
        int taskId = api.create("Sample Task", 3, "2024-01-01", "Work", "Home");
        assertNotNull(api.findById(taskId));
        assertEquals("Sample Task", api.findById(taskId).get().getTitle());
    }

    @Test
    void testCreateTaskWithEmptyTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-01", "Work", "Home");
        });
        assertEquals("Title cannot be null or empty.", exception.getMessage());
    }

    @Test
    void testCreateTaskWithNullTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 3, "2024-01-01", "Work", "Home");
        });
        assertEquals("Title cannot be null or empty.", exception.getMessage());
    }

    @Test
    void testCreateTaskWithInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Sample Task", 6, "2024-01-01", "Work", "Home");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Sample Task", 0, "2024-01-01", "Work", "Home");
        });
        assertEquals("Priority must be between 1 and 5.", exception2.getMessage());
    }

    @Test
    void testCreateTaskWithInvalidDueDate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Sample Task", 3, "invalid-date", "Work", "Home");
        });
        assertEquals("Invalid ISO date format.", exception.getMessage());
    }

    @Test
    void testEditTask() {
        int taskId = api.create("Sample Task", 3, "2024-01-01", "Work", "Home");
        api.edit(taskId, "Updated Title", 5, "2024-01-02");
        assertEquals("Updated Title", api.findById(taskId).get().getTitle());
        assertEquals(5, api.findById(taskId).get().getPriority());
        assertEquals("2024-01-02", DateTimeFormatter.ISO_LOCAL_DATE.format(api.findById(taskId).get().getDueDate()));
    }

    @Test
    void testDeleteTask() {
        int taskId = api.create("Sample Task", 3, "2024-01-01", "Work", "Home");
        assertNotNull(api.findById(taskId));
        api.delete(taskId);
        assertEquals(Optional.empty(), api.findById(taskId));
    }

    @Test
    void testSetCompletedTask() {
        int taskId = api.create("Sample Task", 3, "2024-01-01", "Work", "Home");
        api.setCompleted(taskId, true);
        assertTrue(api.findById(taskId).get().isCompleted());
    }

    @Test
    void testFilterByCompleted() {
        int task1Id = api.create("Task 1", 3, "2024-01-01", "Work", "Home");
        int task2Id = api.create("Task 2", 5, "2024-01-02");
        api.setCompleted(task2Id, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(task2Id, completedTasks.get(0).id);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(task1Id, incompleteTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        int task1Id = api.create("Task 1", 3, "2024-01-01", "Work", "Home");
        int task2Id = api.create("Task 2", 5, "2024-01-02", "Work", "Health");

        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());
        assertArrayEquals(new int[]{task1Id, task2Id}, workTasks.stream().mapToInt(tv -> tv.id).toArray());

        List<Main.TaskView> healthTasks = api.list(null, null, null, "Health", null, null, null);
        assertEquals(1, healthTasks.size());
        assertEquals(task2Id, healthTasks.get(0).id);
    }

    @Test
    void testFilterByPriorityRange() {
        int task1Id = api.create("Task 1", 3, "2024-01-01", "Work", "Home");
        int task2Id = api.create("Task 2", 5, "2024-01-02");

        List<Main.TaskView> highPriorityTasks = api.list(null, 5, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(task2Id, highPriorityTasks.get(0).id);

        List<Main.TaskView> lowToMediumPriorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(1, lowToMediumPriorityTasks.size());
        assertEquals(task1Id, lowToMediumPriorityTasks.get(0).id);
    }

    @Test
    void testFilterByDueBounds() {
        int task1Id = api.create("Task 1", 3, "2024-01-01", "Work", "Home");
        int task2Id = api.create("Task 2", 5, "2024-01-03");

        List<Main.TaskView> tasksBetweenBounds = api.list(null, null, null, null, "2024-01-03", "2024-01-01", null);
        assertEquals(2, tasksBetweenBounds.size());
    }

    @Test
    void testSortTasksDefaultComparator() {
        int task1Id = api.create("Task 1", 3, "2024-01-01", "Work", "Home");
        int task2Id = api.create("Task 2", 5, "2024-01-01"); // Same dueDate, higher priority
        int task3Id = api.create("Task 3", 5, "2024-01-03"); // Different dueDate
        int task4Id = api.create("Task 4", 5, null);       // Null dueDate

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, sortedTasks.size());
        assertEquals(task1Id, sortedTasks.get(0).id); // earliest dueDate
        assertEquals(task2Id, sortedTasks.get(1).id); // same dueDate, highest priority
        assertEquals(task4Id, sortedTasks.get(2).id); // null dueDate comes after
        assertEquals(task3Id, sortedTasks.get(3).id); // latest dueDate
    }

    @Test
    void testSummarizeTasks() {
        int task1Id = api.create("Task 1", 3, "2024-01-01", "Work", "Home");
        int task2Id = api.create("Task 2", 5, "2024-01-03", "Health");
        api.setCompleted(task1Id, true);

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);

        String expectedSummary = String.format("%d|Task 1|3|2024-01-01|true|home,work\n%d|Task 2|5|2024-01-03|false|health", task1Id, task2Id);
        assertEquals(expectedSummary, api.summarize(taskViews));
    }

    private static Optional<Main.Task> findById(int id) {
        return ((Main.InMemoryRepository) api.getRepository()).findById(id);
    }
}