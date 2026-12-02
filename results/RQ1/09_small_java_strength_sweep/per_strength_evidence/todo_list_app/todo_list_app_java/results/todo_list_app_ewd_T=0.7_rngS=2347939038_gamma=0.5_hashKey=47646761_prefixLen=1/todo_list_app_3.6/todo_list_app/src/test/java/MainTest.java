import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testMainEntry() {
        Main.main(new String[]{});
    }

    @Test
    void testCreateValidTasks() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home", "Chore");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);
    }

    @Test
    void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.edit(taskId, "Task A Edited", 5, "2024-01-20", "Work", "High Priority");
        Main.Task task = api.list(null, null, null, null, null, null, null)
                .get(0).toTask();

        assertEquals("Task A Edited", task.getTitle());
        assertEquals(5, task.getPriority());
        assertEquals("2024-01-20", DATE_FORMATTER.format(task.getDueDate()));
        assertEquals(Set.of("work", "high priority"), task.getTags());
    }

    @Test
    void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.delete(taskId);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    void testSetCompletedTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.setCompleted(taskId, true);
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null)
                .get(0);
        assertTrue(taskView.completed);
    }

    @Test
    void testFilterByCompletedTask() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Chore");

        api.setCompleted(taskId2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);
        assertEquals(1, pendingTasks.size());
        assertEquals(taskId1, pendingTasks.get(0).id);
    }

    @Test
    void testFilterByTagTask() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Chore");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);

        assertEquals(1, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);
    }

    @Test
    void testFilterByPriorityRangeTask() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Chore");

        List<Main.TaskView> priorityTasks = api.list(null, 3, 5, null, null, null, null);

        assertEquals(2, priorityTasks.size());
    }

    @Test
    void testFilterByDueBoundsTask() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-20", "Chore");

        List<Main.TaskView> dueBoundTasks = api.list(null, null, null, null, "2024-01-20", "2024-01-10", null);

        assertEquals(2, dueBoundTasks.size());
    }

    @Test
    void testSortTasks() {
        int taskId1 = api.create("Task A", 5, "2024-01-20", "Work", "High");
        int taskId2 = api.create("Task B", 5, "2024-01-20", "Chore", "High");
        int taskId3 = api.create("Task C", 5, "2024-01-20", "Meeting", "High");
        int taskId4 = api.create("Task D", 5, null, "Errands", "High");
        int taskId5 = api.create("Task E", 5, null, "Shopping", "High");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        assertEquals(5, sortedTasks.size());
        assertEquals(taskId4, sortedTasks.get(0).id);  // Null due dates come first
        assertEquals(taskId5, sortedTasks.get(1).id);  // Null due dates come first
        assertEquals(taskId1, sortedTasks.get(2).id);  // Sorted by priority desc
        assertEquals(taskId2, sortedTasks.get(3).id);  // Sorted by priority desc
        assertEquals(taskId3, sortedTasks.get(4).id);  // Sorted by priority desc
    }

    @Test
    void testSummarizeTasks() {
        int taskId1 = api.create("Task A", 5, "2024-01-20", "Work", "High");
        int taskId2 = api.create("Task B", 5, null, "Chore", "High");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);
        assertEquals("1|Task A|5|2024-01-20|false|work,high\n2|Task B|5||false|chore,high", summary);
    }

    @Test
    void testValidationFailureTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 5, "2024-01-20", "Work", "High");
        });
        assertEquals("Title cannot be blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 5, "2024-01-20", "Work", "High");
        });
        assertEquals("Title cannot be null.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "   ", 5, "2024-01-20", "Work", "High");
        });
        assertEquals("Title cannot be blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, null, 5, "2024-01-20", "Work", "High");
        });
        assertEquals("Title cannot be null.", exception.getMessage());
    }

    @Test
    void testValidationFailurePriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-20", "Work", "High");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-20", "Work", "High");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Task A", 6, "2024-01-20", "Work", "High");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Task A", 0, "2024-01-20", "Work", "High");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());
    }

    @Test
    void testValidationFailureDueDate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 5, "invalid-date", "Work", "High");
        });
        assertEquals("Invalid ISO date format for dueIso: invalid-date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Task A", 5, "invalid-date", "Work", "High");
        });
        assertEquals("Invalid ISO date format for dueIso: invalid-date", exception.getMessage());
    }

    @Test
    void testTagNormalization() {
        int taskId = api.create("Task A", 5, "2024-01-20", "   Work ", " HIGH ");

        List<Main.TaskView> taskViews = api.list(null, null, null, "work", null, null, null);

        assertEquals(1, taskViews.size());
    }
}