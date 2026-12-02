import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final String TASK_TITLE_A = "Task A";
    private static final String TASK_TITLE_B = "Task B";
    private static final String TAG_WORK = "work";
    private static final String TAG_HOME = "home";
    private static final String TAG_URGENT = "urgent";
    private static final int PRIORITY_HIGH = 5;
    private static final int PRIORITY_MEDIUM = 3;
    private static final LocalDate DUE_DATE_A = LocalDate.parse("2024-01-10", DATE_FORMATTER);
    private static final LocalDate DUE_DATE_NULL = null;

    private Main.API api;

    @BeforeEach
    public void setup() {
        api = new Main.API();
        api.reset();
        api.create(TASK_TITLE_A, PRIORITY_MEDIUM, DATE_FORMATTER.format(DUE_DATE_A), TAG_WORK, TAG_URGENT);
        api.create(TASK_TITLE_B, PRIORITY_HIGH, null, TAG_HOME);
        api.setCompleted(api.create(TASK_TITLE_A, PRIORITY_HIGH, DATE_FORMATTER.format(DUE_DATE_A)), true);
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[0]);
        // Ensure no side-effects and immediate return
    }

    @Test
    public void testCrudOperations() {
        int taskId = api.create(TASK_TITLE_A, PRIORITY_HIGH, DATE_FORMATTER.format(DUE_DATE_A), TAG_WORK, TAG_URGENT);
        assertNotNull(taskId);

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(4, taskViews.size());

        api.edit(taskId, "Updated Title", 5, DATE_FORMATTER.format(LocalDate.now()));
        List<Main.TaskView> updatedTaskViews = api.list(null, null, null, null, null, null, null);
        assertEquals("Updated Title", updatedTaskViews.get(0).title);

        api.delete(taskId);
        List<Main.TaskView> deletedTaskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(3, deletedTaskViews.size());
    }

    @Test
    public void testCompletionAndFilters() {
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, allTasks.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        List<Main.TaskView> workTasks = api.list(null, null, null, TAG_WORK, null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(TAG_WORK, workTasks.get(0).tagsCsv);

        List<Main.TaskView> highPriorityTasks = api.list(null, 5, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());
    }

    @Test
    public void testDueBoundFilters() {
        List<Main.TaskView> dueBefore = api.list(null, null, null, null, DATE_FORMATTER.format(DUE_DATE_A), null, null);
        assertEquals(4, dueBefore.size());

        List<Main.TaskView> dueAfter = api.list(null, null, null, null, null, DATE_FORMATTER.format(DUE_DATE_A), null);
        assertEquals(4, dueAfter.size());
    }

    @Test
    public void testSortOrder() {
        List<Main.TaskView> defaultSortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, defaultSortedTasks.size());
        assertEquals(DATE_FORMATTER.format(DUE_DATE_A), defaultSortedTasks.get(0).dueIso);
        assertEquals(PRIORITY_HIGH, defaultSortedTasks.get(0).priority);
        assertEquals(4, defaultSortedTasks.get(0).id);  // Assuming IDs are generated in order

        List<Main.TaskView> customSortedTasks = api.list(null, null, null, null, null, null, "priorityDesc");
        assertEquals(4, customSortedTasks.size());
        assertEquals(PRIORITY_HIGH, customSortedTasks.get(0).priority);
        assertEquals(PRIORITY_HIGH, customSortedTasks.get(1).priority);
        assertEquals(PRIORITY_MEDIUM, customSortedTasks.get(2).priority);
        assertEquals(PRIORITY_MEDIUM, customSortedTasks.get(3).priority);
    }

    @Test
    public void testSummaries() {
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        String expectedSummary = String.join(
            "\n",
            "1|Task A|3|2024-01-10|false|work,urgent",
            "2|Task B|5|null|false|home",
            "4|Task A|3|2024-01-10|true|work,urgent"
        );
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(
            IllegalArgumentException.class, 
            () -> api.create("", 5, DATE_FORMATTER.format(DUE_DATE_A))
        );
        assertEquals("Title cannot be null or empty.", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class, 
            () -> api.create(TASK_TITLE_A, 6, DATE_FORMATTER.format(DUE_DATE_A))
        );
        assertEquals("Invalid priority. Must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class, 
            () -> api.create(TASK_TITLE_A, 5, "invalid-date")
        );
        assertEquals("Invalid date format. Use YYYY-MM-DD.", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class, 
            () -> api.edit(999, "Nonexistent Task", 5, DATE_FORMATTER.format(DUE_DATE_A))
        );
        assertEquals("Task not found with ID: 999", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class, 
            () -> api.edit(999, null, 6, DATE_FORMATTER.format(DUE_DATE_A))
        );
        assertEquals("Task not found with ID: 999", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class, 
            () -> api.edit(999, null, 5, "invalid-date")
        );
        assertEquals("Task not found with ID: 999", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class, 
            () -> api.edit(999, null, null, "invalid-tag", "")
        );
        assertEquals("Task not found with ID: 999", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class, 
            () -> api.edit(999, null, null, "invalid-tag", "")
        );
        assertEquals("Task not found with ID: 999", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class, 
            () -> api.delete(999)
        );
        assertEquals("Task not found with ID: 999", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class, 
            () -> api.setCompleted(999, true)
        );
        assertEquals("Task not found with ID: 999", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class, 
            () -> api.create(TASK_TITLE_A, 5, DATE_FORMATTER.format(DUE_DATE_A))
        );
        assertEquals("Task ID already exists: 1", exception.getMessage());  // Assuming IDs are generated in order
    }

    @ParameterizedTest
    @MethodSource("provideTestDataForNormalizeTitle")
    public void testTitleNormalization(String title, String expected) {
        assertEquals(expected, new Main.Validator().normalizeTitle(title));
    }

    private static Stream<Arguments> provideTestDataForNormalizeTitle() {
        return Stream.of(
            Arguments.of(null, "Invalid title normalization input"),
            Arguments.of("", "Invalid title normalization input"),
            Arguments.of("   ", "Invalid title normalization input"),
            Arguments.of(" Task A ", "Task A"),
            Arguments.of("TaskA", "TaskA")
        );
    }

    @Test
    public void testNormalizedTag() {
        Main.Validator validator = new Main.Validator();
        SortedSet<String> tags = validator.normalizeTags(" Work ", " Urgent ", "HOME", "", "   Home ", null);
        assertEquals(Arrays.asList("home", "urgent", "work"), new ArrayList<>(tags));
    }
}