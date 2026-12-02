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
        int taskId = api.create("Sample Task", 3, "2024-01-01", "Work", "urgent");
        assertNotNull(api.findById(taskId));
        assertEquals("Sample Task", api.findById(taskId).get().getTitle());
    }

    @Test
    void testEditTask() {
        int taskId = api.create("Initial Title", 5, "2024-01-01", "Work", "urgent");

        api.edit(taskId, "Updated Title", 4, "2024-01-02", "Work", "normal");
        assertEquals("Updated Title", api.findById(taskId).get().getTitle());
        assertEquals(4, api.findById(taskId).get().getPriority());
        assertEquals("2024-01-02", DateTimeFormatter.ISO_LOCAL_DATE.format(api.findById(taskId).get().getDueDate()));
        assertEquals(Set.of("work", "normal"), api.findById(taskId).get().getTags());

        api.edit(taskId, null, null, null, "Work", "urgent");
        assertEquals("Updated Title", api.findById(taskId).get().getTitle());
        assertEquals(4, api.findById(taskId).get().getPriority());
        assertEquals("2024-01-02", DateTimeFormatter.ISO_LOCAL_DATE.format(api.findById(taskId).get().getDueDate()));
        assertEquals(Set.of("work", "urgent"), api.findById(taskId).get().getTags());
    }

    @Test
    void testDeleteTask() {
        int taskId = api.create("Task to Delete", 5, "2024-01-01", "Work", "urgent");

        api.delete(taskId);
        assertFalse(api.findById(taskId).isPresent());
    }

    @Test
    void testSetCompletedTask() {
        int taskId = api.create("Complete Me", 5, "2024-01-01", "Work", "urgent");

        api.setCompleted(taskId, true);
        assertTrue(api.findById(taskId).get().isCompleted());

        api.setCompleted(taskId, false);
        assertFalse(api.findById(taskId).get().isCompleted());
    }

    @Test
    void testFilterByCompleted() {
        int taskId1 = api.create("Incomplete Task", 5, "2024-01-01", "Work", "urgent");
        int taskId2 = api.create("Complete Task", 5, "2024-01-01", "Work", "urgent");

        api.setCompleted(taskId2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Incomplete Task", incompleteTasks.get(0).title);

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
        assertEquals("Complete Task", completeTasks.get(0).title);
    }

    @Test
    void testFilterByTag() {
        int taskId1 = api.create("Tagged Work", 5, "2024-01-01", "Work", "urgent");
        int taskId2 = api.create("Tagged Personal", 5, "2024-01-01", "Personal", "urgent");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Tagged Work", workTasks.get(0).title);

        List<Main.TaskView> personalTasks = api.list(null, null, null, "personal", null, null, null);
        assertEquals(1, personalTasks.size());
        assertEquals("Tagged Personal", personalTasks.get(0).title);
    }

    @Test
    void testFilterByPriorityRange() {
        int taskId1 = api.create("Low Priority Task", 1, "2024-01-01", "Work", "urgent");
        int taskId2 = api.create("Medium Priority Task", 3, "2024-01-01", "Work", "urgent");
        int taskId3 = api.create("High Priority Task", 5, "2024-01-01", "Work", "urgent");

        List<Main.TaskView> lowToMediumTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, lowToMediumTasks.size());
        assertEquals("Low Priority Task", lowToMediumTasks.get(0).title);
        assertEquals("Medium Priority Task", lowToMediumTasks.get(1).title);

        List<Main.TaskView> highPriorityTasks = api.list(null, 5, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals("High Priority Task", highPriorityTasks.get(0).title);
    }

    @Test
    void testFilterByDueBounds() {
        int taskId1 = api.create("Task on 2024-01-01", 5, "2024-01-01", "Work", "urgent");
        int taskId2 = api.create("Task on 2024-01-02", 5, "2024-01-02", "Work", "urgent");

        List<Main.TaskView> tasksOn20240101 = api.list(null, null, null, null, "2024-01-01", "2024-01-01", null);
        assertEquals(1, tasksOn20240101.size());
        assertEquals("Task on 2024-01-01", tasksOn20240101.get(0).title);

        List<Main.TaskView> tasksBetween20240101And20240102 = api.list(null, null, null, null, "2024-01-02", "2024-01-01", null);
        assertEquals(2, tasksBetween20240101And20240102.size());
    }

    @Test
    void testSortTasks() {
        int taskId1 = api.create("Task A", 5, "2024-01-03", "Work", "urgent");
        int taskId2 = api.create("Task C", 5, "2024-01-01", "Work", "urgent");
        int taskId3 = api.create("Task B", 5, "2024-01-01", "Work", "urgent");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("Task C", tasks.get(0).title);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals("Task A", tasks.get(2).title);
    }

    @Test
    void testSummarizeTasks() {
        int taskId1 = api.create("Task A", 5, "2024-01-03", "Work", "urgent");
        int taskId2 = api.create("Task C", 5, "2024-01-01", "Work", "urgent");
        int taskId3 = api.create("Task B", 5, "2024-01-01", "Work", "urgent");

        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.join(System.lineSeparator(),
                "1|Task C|5|2024-01-01|done|work,urgent",
                "2|Task B|5|2024-01-01|pending|work,urgent",
                "3|Task A|5|2024-01-03|pending|work,urgent"
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidationFailureScenarios() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 5, "2024-01-01", "Work", "urgent");
        });
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-01", "Work", "urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 5, "invalid-date", "Work", "urgent");
        });
        assertEquals("Invalid ISO date format", exception3.getMessage());

        Exception exception4 = assertThrows(NullPointerException.class, () -> {
            api.edit(999, "Task A", 5, "2024-01-01", "Work", "urgent");
        });
        assertNull(exception4.getMessage()); // Since the task ID does not exist, it will throw NPE

        Exception exception5 = assertThrows(NullPointerException.class, () -> {
            api.edit(999, null, null, null, "Work", "urgent");
        });
        assertNull(exception5.getMessage()); // Since the task ID does not exist, it will throw NPE
    }

    private Optional<Main.Task> findById(int id) {
        return ((Main.InMemoryRepository) api.getClass().getField("repository").get(api)).store.get(id);
    }
}