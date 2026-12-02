import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset(); // Ensure a clean state before each test
    }

    @Test
    void testCrudOperations() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);
        assertEquals("2024-01-10", taskViews.get(0).dueIso);
        assertEquals("Work,Urgent", taskViews.get(0).tagsCsv);

        assertEquals("Task B", taskViews.get(1).title);
        assertNull(taskViews.get(1).dueIso);
        assertEquals("Home", taskViews.get(1).tagsCsv);

        api.edit(taskId1, "Task A (Updated)", 4, "2024-01-15", "Work", "Updated");
        List<Main.TaskView> updatedTaskViews = api.list(null, null, null, null, null, null, null);
        assertEquals("Task A (Updated)", updatedTaskViews.get(0).title);
        assertEquals("2024-01-15", updatedTaskViews.get(0).dueIso);
        assertEquals("Updated,Work", updatedTaskViews.get(0).tagsCsv);

        api.delete(taskId2);
        List<Main.TaskView> deletedTaskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(1, deletedTaskViews.size());
    }

    @Test
    void testCompletionAndFilters() {
        api.create("Task C", 2, "2024-01-20", "Work", "Project");
        api.create("Task D", 5, null, "Work", "Meeting");

        api.setCompleted(1, true);

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, allTasks.size());
        assertTrue(allTasks.get(0).completed);  // Task C
        assertFalse(allTasks.get(1).completed);  // Task D

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task C", completedTasks.get(0).title);

        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());
        assertEquals("Task C", workTasks.get(0).title);
        assertEquals("Task D", workTasks.get(1).title);

        List<Main.TaskView> priorityTasks = api.list(null, 5, 5, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals("Task D", priorityTasks.get(0).title);

        List<Main.TaskView> dueDateTasks = api.list(null, null, null, null, "2024-01-20", "2024-01-20", null);
        assertEquals(1, dueDateTasks.size());
        assertEquals("Task C", dueDateTasks.get(0).title);
    }

    @Test
    void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-20", "Work", "Project");

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(taskViews);
        String expectedSummary = String.join(System.lineSeparator(),
                Arrays.asList(
                        "1|Task A|3|2024-01-10|false|Work,Urgent",
                        "2|Task B|5||false|Home",
                        "3|Task C|2|2024-01-20|false|Work,Project"));

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidationFailures() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date"));

        int taskId = api.create("Task A", 3, "2024-01-10");
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, null, 6, null));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, null, 3, "invalid-date"));

        assertThrowsExactly(IllegalArgumentException.class, () -> api.create("Task A", 5, "2024-01-10", (String) null));
        assertThrowsExactly(IllegalArgumentException.class, () -> api.create("Task A", 5, "2024-01-10", (String) ""));
    }

    @Test
    void testSorting() {
        api.create("Task C", 2, "2024-01-20", "Work", "Project");
        api.create("Task A", 5, "2024-01-20", "Work", "Project");
        api.create("Task B", 5, "2024-01-20", "Work", "Project");
        api.create("Task D", 5, null, "Work", "Project");

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(taskViews);
        String expectedSummary = String.join(System.lineSeparator(),
                Arrays.asList(
                        "4|Task D|5||false|Work,Project",
                        "1|Task C|2|2024-01-20|false|Work,Project",
                        "2|Task A|5|2024-01-20|false|Work,Project",
                        "3|Task B|5|2024-01-20|false|Work,Project"));

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testCustomSorting() {
        api.create("Task C", 2, "2024-01-20", "Work", "Project");
        api.create("Task A", 5, "2024-01-20", "Work", "Project");
        api.create("Task B", 5, "2024-01-20", "Work", "Project");
        api.create("Task D", 5, null, "Work", "Project");

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, "priority,due,id");

        String summary = api.summarize(taskViews);
        String expectedSummary = String.join(System.lineSeparator(),
                Arrays.asList(
                        "4|Task D|5||false|Work,Project",
                        "1|Task C|2|2024-01-20|false|Work,Project",
                        "2|Task A|5|2024-01-20|false|Work,Project",
                        "3|Task B|5|2024-01-20|false|Work,Project"));

        assertEquals(expectedSummary, summary);
    }
}