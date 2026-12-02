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
        int taskId = api.create("Sample Task", 3, "2024-01-01", "Work", "Urgent");
        assertEquals(1, taskId);
        Optional<Main.Task> task = ((Main.InMemoryRepository) api.getClass().getField("repository").get(api)).store.get(taskId);
        assertNotNull(task);
        assertEquals("Sample Task", task.get().getTitle());
        assertEquals(3, task.get().getPriority());
        assertEquals(LocalDate.of(2024, 1, 1), task.get().getDueDate());
        assertEquals(Set.of("work", "urgent"), task.get().getTags());
    }

    @Test
    void testCreateTaskWithEmptyFields() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-01", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or empty.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Sample Task", 6, "2024-01-01", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Sample Task", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid ISO date format: invalid-date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Sample Task", 3, "2024-01-01", "", "   ");
        });
        assertEquals("Tag normalization failed: []", exception.getMessage());
    }

    @Test
    void testEditTask() {
        int taskId = api.create("Sample Task", 3, "2024-01-01", "Work", "Urgent");

        api.edit(taskId, "Updated Title", 5, "2024-01-02", "Home", "Personal");
        Optional<Main.Task> updatedTask = ((Main.InMemoryRepository) api.getClass().getField("repository").get(api)).store.get(taskId);
        assertNotNull(updatedTask);
        assertEquals("Updated Title", updatedTask.get().getTitle());
        assertEquals(5, updatedTask.get().getPriority());
        assertEquals(LocalDate.of(2024, 1, 2), updatedTask.get().getDueDate());
        assertEquals(Set.of("home", "personal"), updatedTask.get().getTags());

        api.edit(taskId, null, null, null, "Work");
        updatedTask = ((Main.InMemoryRepository) api.getClass().getField("repository").get(api)).store.get(taskId);
        assertNotNull(updatedTask);
        assertEquals("Updated Title", updatedTask.get().getTitle());
        assertEquals(5, updatedTask.get().getPriority());
        assertEquals(LocalDate.of(2024, 1, 2), updatedTask.get().getDueDate());
        assertEquals(Set.of("work"), updatedTask.get().getTags());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Nonexistent Task", 3, "2024-01-01", "Work", "Urgent");
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Valid Title", 6, "2024-01-01", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Valid Title", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid ISO date format: invalid-date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Valid Title", 3, "2024-01-01", "", "   ");
        });
        assertEquals("Tag normalization failed: []", exception.getMessage());
    }

    @Test
    void testDeleteTask() {
        int taskId = api.create("Sample Task", 3, "2024-01-01", "Work", "Urgent");

        api.delete(taskId);
        Optional<Main.Task> deletedTask = ((Main.InMemoryRepository) api.getClass().getField("repository").get(api)).store.get(taskId);
        assertFalse(deletedTask.isPresent());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(999);
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());
    }

    @Test
    void testSetCompletedTask() {
        int taskId = api.create("Sample Task", 3, "2024-01-01", "Work", "Urgent");

        api.setCompleted(taskId, true);
        Optional<Main.Task> updatedTask = ((Main.InMemoryRepository) api.getClass().getField("repository").get(api)).store.get(taskId);
        assertNotNull(updatedTask);
        assertTrue(updatedTask.get().isCompleted());

        api.setCompleted(taskId, false);
        updatedTask = ((Main.InMemoryRepository) api.getClass().getField("repository").get(api)).store.get(taskId);
        assertNotNull(updatedTask);
        assertFalse(updatedTask.get().isCompleted());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(999, true);
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());
    }

    @Test
    void testFilterByCompletedState() {
        int task1Id = api.create("Task 1", 5, "2024-01-01", "Work");
        int task2Id = api.create("Task 2", 3, "2024-01-02");
        api.setCompleted(task2Id, true);

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, allTasks.size());
        assertEquals(1, allTasks.stream().filter(task -> task.completed).count());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(task2Id, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(task1Id, pendingTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        int task1Id = api.create("Task 1", 5, "2024-01-01", "Work", "TagA", "TagB");
        int task2Id = api.create("Task 2", 3, "2024-01-02", "TagA", "TagC");
        int task3Id = api.create("Task 3", 4, "2024-01-03", "TagB");

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());

        List<Main.TaskView> tasksWithTagA = api.list(null, null, null, "taga", null, null, null);
        assertEquals(2, tasksWithTagA.size());
        assertSame(task1Id, tasksWithTagA.stream().filter(task -> task.tagsCsv.contains("taga")).findFirst().get().id);
        assertSame(task2Id, tasksWithTagA.stream().filter(task -> task.tagsCsv.contains("taga")).skip(1).findFirst().get().id);

        List<Main.TaskView> tasksWithTagB = api.list(null, null, null, "tagb", null, null, null);
        assertEquals(2, tasksWithTagB.size());
        assertSame(task1Id, tasksWithTagB.stream().filter(task -> task.tagsCsv.contains("tagb")).findFirst().get().id);
        assertSame(task3Id, tasksWithTagB.stream().filter(task -> task.tagsCsv.contains("tagb")).skip(1).findFirst().get().id);

        List<Main.TaskView> tasksWithTagD = api.list(null, null, null, "tagd", null, null, null);
        assertEquals(0, tasksWithTagD.size());
    }

    @Test
    void testFilterByPriorityRange() {
        int task1Id = api.create("Task 1", 5, "2024-01-01", "Work", "TagA");
        int task2Id = api.create("Task 2", 3, "2024-01-02", "TagA");
        int task3Id = api.create("Task 3", 5, "2024-01-03", "TagB");

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());

        List<Main.TaskView> highPriorityTasks = api.list(null, 5, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());
        assertSame(task1Id, highPriorityTasks.get(0).id);
        assertSame(task3Id, highPriorityTasks.get(1).id);

        List<Main.TaskView> lowToMediumPriorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(1, lowToMediumPriorityTasks.size());
        assertSame(task2Id, lowToMediumPriorityTasks.get(0).id);

        List<Main.TaskView> noMatchingPriorityTasks = api.list(null, 6, 6, null, null, null, null);
        assertEquals(0, noMatchingPriorityTasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        int task1Id = api.create("Task 1", 5, "2024-01-01", "Work", "TagA");
        int task2Id = api.create("Task 2", 3, "2024-01-03", "TagA");
        int task3Id = api.create("Task 3", 5, "2024-01-07", "TagB");

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());

        List<Main.TaskView> dueBetween20240101And20240107 = api.list(null, null, null, null, "2024-01-07", "2024-01-01", null);
        assertEquals(3, dueBetween20240101And20240107.size());
        assertSame(task1Id, dueBetween20240101And20240107.get(0).id);
        assertSame(task2Id, dueBetween20240101And20240107.get(1).id);
        assertSame(task3Id, dueBetween20240101And20240107.get(2).id);

        List<Main.TaskView> dueOn20240103 = api.list(null, null, null, null, "2024-01-03", "2024-01-03", null);
        assertEquals(1, dueOn20240103.size());
        assertSame(task2Id, dueOn20240103.get(0).id);

        List<Main.TaskView> noMatchingDateTasks = api.list(null, null, null, null, "2024-01-01", "2024-01-01", null);
        assertEquals(0, noMatchingDateTasks.size());
    }

    @Test
    void testSortByDefaultComparator() {
        api.create("Task 1", 5, "2024-01-03", "Work", "TagA");
        api.create("Task 2", 5, "2024-01-03", "Work", "TagA");
        api.create("Task 3", 5, "2024-01-01", "Work", "TagA");
        api.create("Task 4", 5, "2024-01-01", "Work", "TagA");
        api.create("Task 5", 5, null, "Work", "TagA");
        api.create("Task 6", 5, null, "Work", "TagA");

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);

        List<LocalDate> expectedDueDates = Stream.of(
                null, null,
                LocalDate.parse("2024-01-01"),
                LocalDate.parse("2024-01-01"),
                LocalDate.parse("2024-01-03"),
                LocalDate.parse("2024-01-03"))
                .toList();

        List<Integer> expectedIds = List.of(5, 6, 3, 4, 1, 2);

        assertEquals(expectedIds.size(), allTasks.size());
        for (int i = 0; i < expectedIds.size(); ++i) {
            assertEquals(expectedIds.get(i), allTasks.get(i).id);
            assertEquals(expectedDueDates.get(i), Optional.ofNullable(allTasks.get(i).dueIso).map(dateStr -> LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE)).orElse(null));
        }
    }

    @Test
    void testSummarize() {
        int task1Id = api.create("Task 1", 5, "2024-01-01", "Work", "TagA");
        api.setCompleted(task1Id, true);
        int task2Id = api.create("Task 2", 3, "2024-01-03", "Work", "TagA", "TagB");

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(allTasks);

        String expectedSummary = String.join(
                "\n",
                task1Id + "|Task 1|5|2024-01-01|true|taga",
                task2Id + "|Task 2|3|2024-01-03|false|taga,tagb"
        );
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testResetApi() {
        api.create("Task 1", 5, "2024-01-01", "Work", "TagA");
        api.create("Task 2", 5, "2024-01-03", "Work", "TagA", "TagB");

        api.reset();

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);

        assertEquals(0, allTasks.size());
    }
}