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
        api.create("Task C", 5, "2024-01-20", "Work", "Project");
        api.create("Task D", 5, "2024-01-20", "Work", "Meeting");

        api.setCompleted(4, true);

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);

        String expectedSummary =
                "1|Task A|3|2024-01-10|false|Urgent,Work\n" +
                        "2|Task B|5|null|false|Home\n" +
                        "5|Task C|5|2024-01-20|false|Project,Work\n" +
                        "4|Task D|5|2024-01-20|true|Meeting,Work";

        assertEquals(expectedSummary, api.summarize(taskViews));
    }

    @Test
    void testValidationError() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 5, null, "TagA"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, null, "TagA"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 5, "invalid-date", "TagA"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 5, "2024-01-01", (String) null));

        int taskId = api.create("Task A", 5, "2024-01-01", "TagA");
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, null, 6, null));
    }

    @Test
    void testEditNotFoundTask() {
        assertThrows(IllegalArgumentException.class, () -> api.edit(999, "Nonexistent Task", 5, null));
    }

    @Test
    void testDeleteNotFoundTask() {
        assertThrows(IllegalArgumentException.class, () -> api.delete(999));
    }

    @Test
    void testSetCompleteTask() {
        assertThrows(IllegalArgumentException.class, () -> api.setCompleted(999, true));
    }

    @Test
    void testSortByDefaultComparator() {
        api.create("Task A", 5, "2024-01-01", "Work", "TagA");
        api.create("Task B", 5, "2024-01-01", "Work", "TagA");
        api.create("Task C", 5, null, "Work", "TagA");
        api.create("Task D", 5, null, "Work", "TagA");
        api.create("Task E", 5, "2024-01-01", "Work", "TagA");
        api.create("Task F", 5, "2024-01-01", "Work", "TagA");

        api.create("Task G", 5, "2024-01-01", "Work", "TagA");
        api.create("Task H", 5, "2024-01-01", "Work", "TagA");
        api.create("Task I", 5, null, "Work", "TagA");
        api.create("Task J", 5, null, "Work", "TagA");
        api.create("Task K", 5, "2024-01-01", "Work", "TagA");
        api.create("Task L", 5, "2024-01-01", "Work", "TagA");

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);

        assertEquals(12, taskViews.size());
        assertEquals(7, taskViews.indexOf(findTaskById(7, taskViews)));
        assertEquals(6, taskViews.indexOf(findTaskById(6, taskViews)));
    }

    private static Main.TaskView findTaskById(int id, List<Main.TaskView> taskViews) {
        return taskViews.stream()
                .filter(taskView -> id == taskView.id)
                .findFirst()
                .orElse(null);
    }
}