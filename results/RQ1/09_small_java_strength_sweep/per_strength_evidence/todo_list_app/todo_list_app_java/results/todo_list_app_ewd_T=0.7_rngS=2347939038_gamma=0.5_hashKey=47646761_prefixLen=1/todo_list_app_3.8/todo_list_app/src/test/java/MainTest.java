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

public class MainTest {

    @BeforeEach
    void setup() {
        Main.API.reset();
    }

    @Test
    void testMainReturnsImmediately() {
        Main.main(new String[]{});
    }

    @Test
    void testCreateValidTask() {
        int taskId = Main.API.create("Sample Task", 3, "2024-01-01", "work", "urgent");
        assertEquals(1, taskId);
        TaskView taskView = Main.API.list(null, null, null, null, null, null, null)
                .get(0);
        assertEquals("Sample Task", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-01", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);
        assertFalse(taskView.completed);
        assertEquals(1, taskView.id);
    }

    @Test
    void testEditTask() {
        int taskId = Main.API.create("Sample Task", 3, "2024-01-01", "work", "urgent");
        TaskView taskViewBefore = Main.API.list(null, null, null, null, null, null, null)
                .get(0);
        assertEquals("Sample Task", taskViewBefore.title);
        assertEquals(3, taskViewBefore.priority);
        assertEquals("2024-01-01", taskViewBefore.dueIso);
        assertEquals("urgent,work", taskViewBefore.tagsCsv);

        Main.API.edit(taskId, "Updated Sample Task", 5, "2024-01-02", "home", "fun");

        TaskView taskViewAfter = Main.API.list(null, null, null, null, null, null, null)
                .get(0);
        assertEquals("Updated Sample Task", taskViewAfter.title);
        assertEquals(5, taskViewAfter.priority);
        assertEquals("2024-01-02", taskViewAfter.dueIso);
        assertEquals("fun,home", taskViewAfter.tagsCsv);
        assertEquals(1, taskViewAfter.id);
        assertFalse(taskViewAfter.completed);
    }

    @Test
    void testDeleteTask() {
        int taskId = Main.API.create("Sample Task", 3, "2024-01-01", "work", "urgent");

        TaskView taskViewBefore = Main.API.list(null, null, null, null, null, null, null)
                .get(0);
        assertNotNull(taskViewBefore);

        Main.API.delete(taskId);

        List<TaskView> taskViews = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(taskViews.isEmpty());
    }

    @Test
    void testSetCompletedTask() {
        int taskId = Main.API.create("Sample Task", 3, "2024-01-01", "work", "urgent");

        TaskView taskViewBefore = Main.API.list(null, null, null, null, null, null, null)
                .get(0);
        assertNotNull(taskViewBefore);
        assertFalse(taskViewBefore.completed);

        Main.API.setCompleted(taskId, true);

        TaskView taskViewAfter = Main.API.list(null, null, null, null, null, null, null)
                .get(0);
        assertNotNull(taskViewAfter);
        assertTrue(taskViewAfter.completed);

        List<TaskView> taskViewsFiltered = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, taskViewsFiltered.size());
    }

    @Test
    void testFilterByCompletedTasks() {
        int task1Id = Main.API.create("Task A", 5, "2024-01-01", "work");
        int task2Id = Main.API.create("Task B", 3, "2024-01-02", "home", "urgent");

        Main.API.setCompleted(task1Id, true);

        List<TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(task1Id, completedTasks.get(0).id);

        List<TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(task2Id, incompleteTasks.get(0).id);
    }

    @Test
    void testFilterByTagsTasks() {
        int task1Id = Main.API.create("Task A", 5, "2024-01-01", "work", "urgent");
        int task2Id = Main.API.create("Task B", 3, "2024-01-02", "home", "urgent");

        List<TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(task1Id, workTasks.get(0).id);

        List<TaskView> homeTasks = Main.API.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(task2Id, homeTasks.get(0).id);

        List<TaskView> urgentTasks = Main.API.list(null, null, null, "urgent", null, null, null);
        assertEquals(2, urgentTasks.size());
    }

    @Test
    void testFilterByPriorityTasks() {
        int task1Id = Main.API.create("Task A", 5, "2024-01-01", "work");
        int task2Id = Main.API.create("Task B", 3, "2024-01-01", "home", "urgent");

        List<TaskView> highPriorityTasks = Main.API.list(null, 5, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(task1Id, highPriorityTasks.get(0).id);

        List<TaskView> lowToMediumPriorityTasks = Main.API.list(null, 1, 3, null, null, null, null);
        assertEquals(1, lowToMediumPriorityTasks.size());
        assertEquals(task2Id, lowToMediumPriorityTasks.get(0).id);

        List<TaskView> allPriorityTasks = Main.API.list(null, 1, 5, null, null, null, null);
        assertEquals(2, allPriorityTasks.size());
    }

    @Test
    void testFilterByDueDateTasks() {
        int task1Id = Main.API.create("Task A", 5, "2024-01-01", "work");
        int task2Id = Main.API.create("Task B", 3, "2024-01-03", "home", "urgent");

        List<TaskView> dueBeforeJan3Tasks = Main.API.list(null, null, null, null, "2024-01-03", null, null);
        assertEquals(2, dueBeforeJan3Tasks.size());
        assertEquals(task1Id, dueBeforeJan3Tasks.get(0).id);
        assertEquals(task2Id, dueBeforeJan3Tasks.get(1).id);

        List<TaskView> dueAfterJan1Tasks = Main.API.list(null, null, null, null, null, "2024-01-01", null);
        assertEquals(2, dueAfterJan1Tasks.size());
        assertEquals(task1Id, dueAfterJan1Tasks.get(0).id);
        assertEquals(task2Id, dueAfterJan1Tasks.get(1).id);

        List<TaskView> dueBetweenTasks = Main.API.list(null, null, null, null, "2024-01-03", "2024-01-01", null);
        assertEquals(2, dueBetweenTasks.size());
        assertEquals(task1Id, dueBetweenTasks.get(0).id);
        assertEquals(task2Id, dueBetweenTasks.get(1).id);
    }

    @Test
    void testSortTasksDefaultComparator() {
        int task1Id = Main.API.create("Task A", 5, "2024-01-01", "work");
        int task2Id = Main.API.create("Task B", 5, "2024-01-01", "home", "urgent");
        int task3Id = Main.API.create("Task C", 5, "2024-01-01", "shopping");
        int task4Id = Main.API.create("Task D", 5, null, "leisure");

        List<TaskView> taskViews = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(4, taskViews.size());
        assertEquals(task4Id, taskViews.get(0).id);  // Null due dates come first
        assertEquals(task1Id, taskViews.get(1).id);  // Same due dates and priorities sorted by title
        assertEquals(task2Id, taskViews.get(2).id);  // Same due dates and priorities sorted by title
        assertEquals(task3Id, taskViews.get(3).id);  // Same due dates and priorities sorted by title
    }

    @Test
    void testSortTasksCustomComparator() {
        int task1Id = Main.API.create("Task A", 5, "2024-01-01", "work");
        int task2Id = Main.API.create("Task B", 5, "2024-01-01", "home", "urgent");
        int task3Id = Main.API.create("Task C", 5, "2024-01-01", "shopping");
        int task4Id = Main.API.create("Task D", 5, null, "leisure");

        List<TaskView> taskViews = Main.API.list(null, null, null, null, null, null, "title:asc,id:asc");

        assertEquals(4, taskViews.size());
        assertEquals(task1Id, taskViews.get(0).id);  // Sorted by title then id
        assertEquals(task2Id, taskViews.get(1).id);  // Sorted by title then id
        assertEquals(task3Id, taskViews.get(2).id);  // Sorted by title then id
        assertEquals(task4Id, taskViews.get(3).id);  // Sorted by title then id
    }

    @Test
    void testSummarizeTasks() {
        int task1Id = Main.API.create("Task A", 5, "2024-01-01", "work");
        int task2Id = Main.API.create("Task B", 5, "2024-01-01", "home", "urgent");

        List<TaskView> taskViews = Main.API.list(null, null, null, null, null, null, null);

        String summary = Main.API.summarize(taskViews);
        assertEquals(String.format("1|Task A|5|2024-01-01|false|work%s2|Task B|5|2024-01-01|false|home,urgent", 
                                 System.lineSeparator()), summary);
    }

    @Test
    void testSummaryWithNoTasks() {
        List<TaskView> taskViews = Main.API.list(null, null, null, null, null, null, null);

        String summary = Main.API.summarize(taskViews);
        assertEquals("", summary);
    }

    @Test
    void testTitleValidationFailure() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 5, "2024-01-01", "work");
        });
        assertEquals("Title cannot be blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(null, 5, "2024-01-01", "work");
        });
        assertEquals("Title cannot be null.", exception.getMessage());

        int taskId = Main.API.create("Sample Task", 5, "2024-01-01", "work");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(taskId, "   ", 5, "2024-01-01", "work");
        });
        assertEquals("Title cannot be blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(taskId, null, 5, "2024-01-01", "work");
        });
        assertEquals("Title cannot be null.", exception.getMessage());
    }

    @Test
    void testDueDateValidationFailure() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Sample Task", 5, "invalid-date", "work");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());

        int taskId = Main.API.create("Sample Task", 5, "2024-01-01", "work");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(taskId, "Sample Task", 5, "invalid-date", "work");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());
    }

    @Test
    void testPriorityValidationFailure() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Sample Task", 6, "2024-01-01", "work");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Sample Task", 0, "2024-01-01", "work");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        int taskId = Main.API.create("Sample Task", 5, "2024-01-01", "work");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(taskId, "Sample Task", 6, "2024-01-01", "work");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(taskId, "Sample Task", 0, "2024-01-01", "work");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());
    }
}