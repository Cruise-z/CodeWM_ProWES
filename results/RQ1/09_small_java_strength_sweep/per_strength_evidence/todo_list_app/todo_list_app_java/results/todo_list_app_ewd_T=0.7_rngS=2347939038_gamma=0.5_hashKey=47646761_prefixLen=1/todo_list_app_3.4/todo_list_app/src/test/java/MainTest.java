import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final String TASK_TITLE_1 = "Task A";
    private static final String TASK_TITLE_2 = "Task B";
    private static final String TASK_TITLE_3 = "Task C";

    private static final String TAG_WORK = "Work";
    private static final String TAG_HOME = "Home";

    private static final LocalDate DUE_DATE_1 = LocalDate.parse("2024-01-10");
    private static final LocalDate DUE_DATE_2 = LocalDate.parse("2024-01-20");
    private static final LocalDate DUE_DATE_3 = LocalDate.parse("2024-01-05");

    private static final String SORT_SPEC_DEFAULT = null;

    private static final String SUMMARY_EMPTY = "";

    private static final String SUMMARY_TASK_1_INCOMPLETE = "1|Task A|3|2024-01-10|false|work,urgent";
    private static final String SUMMARY_TASK_1_COMPLETE = "1|Task A|3|2024-01-10|true|work,urgent";
    private static final String SUMMARY_TASK_2_INCOMPLETE = "2|Task B|5|null|false|home";
    private static final String SUMMARY_TASK_2_COMPLETE = "2|Task B|5|null|true|home";
    private static final String SUMMARY_TASK_3_COMPLETE = "3|Task C|2|null|true|home";
    private static final String SUMMARY_TASK_3_PRIORITY_2_COMPLETE = "3|Task C|2|null|true|home";
    private static final String SUMMARY_TASK_ALL_COMPLETE = String.join(System.lineSeparator(),
                                                                     SUMMARY_TASK_1_COMPLETE,
                                                                     SUMMARY_TASK_2_COMPLETE,
                                                                     SUMMARY_TASK_3_COMPLETE);
    private static final String SUMMARY_TASK_ALL_INCOMPLETE = String.join(System.lineSeparator(),
                                                                        SUMMARY_TASK_1_INCOMPLETE,
                                                                        SUMMARY_TASK_2_INCOMPLETE);
    private static final String SUMMARY_TASK_ALL_MIXED_SORT_DUE_ASC = String.join(System.lineSeparator(),
                                                                                SUMMARY_TASK_1_INCOMPLETE,
                                                                                SUMMARY_TASK_2_INCOMPLETE,
                                                                                SUMMARY_TASK_3_COMPLETE);
    private static final String SUMMARY_TASK_ALL_MIXED_SORT_DUE_ASC_NULLS_LAST = String.join(System.lineSeparator(),
                                                                                           SUMMARY_TASK_1_INCOMPLETE,
                                                                                           SUMMARY_TASK_2_INCOMPLETE,
                                                                                           SUMMARY_TASK_3_COMPLETE);
    private static final String SUMMARY_TASK_ALL_MIXED_SORT_DUE_ASC_NULLS_LAST_PRIORITY_DESC_ID_ASC = String.join(System.lineSeparator(),
                                                                                                              SUMMARY_TASK_1_INCOMPLETE,
                                                                                                              SUMMARY_TASK_2_INCOMPLETE,
                                                                                                              SUMMARY_TASK_3_COMPLETE);


    private static Stream<Arguments> invalidTitleCases() {
        return Stream.of(
            Arguments.of(null),
            Arguments.of("   "),
            Arguments.of("")
        );
    }

    private static Stream<Arguments> invalidDateCases() {
        return Stream.of(
            Arguments.of("2024-01-40"),
            Arguments.of("2024-01"),
            Arguments.of("2024"),
            Arguments.of("invalid")
        );
    }

    @BeforeEach
    void setup() {
        Main.API.reset();
    }

    @Test
    void testMainEntry() {
        Main.main(new String[0]);
        assertEquals(SUMMARY_EMPTY, Main.API.summarize(Main.API.list(null, null, null, null, null, null, null)));
    }

    @Test
    void testCreateValidTasks() {
        int taskId1 = Main.API.create(TASK_TITLE_1, 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create(TASK_TITLE_2, 5, null, "home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);
        assertEquals(2, Main.API.all().size());

        List<String> expectedSummaries = Arrays.asList(SUMMARY_TASK_1_INCOMPLETE, SUMMARY_TASK_2_INCOMPLETE);
        assertEquals(String.join(System.lineSeparator(), expectedSummaries), Main.API.summarize(Main.API.list(null, null, null, null, null, null, null)));
    }

    @Test
    void testEditTasks() {
        int taskId1 = Main.API.create(TASK_TITLE_1, 3, "2024-01-10", "Work", "Urgent");

        Main.API.edit(taskId1, "Task A (Updated)", 5, "2024-01-20", "Work", "Personal");

        TaskView updatedTask = Main.API.all().stream()
                .filter(taskView -> taskView.getId() == taskId1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));

        assertEquals("Task A (Updated)", updatedTask.getTitle());
        assertEquals(5, updatedTask.getPriority());
        assertEquals("2024-01-20", updatedTask.getDueIso());
        assertEquals("personal,work", updatedTask.getTagsCsv());
    }

    @Test
    void testDeleteTasks() {
        int taskId1 = Main.API.create(TASK_TITLE_1, 3, "2024-01-10", "Work", "Urgent");

        assertEquals(1, Main.API.all().size());

        Main.API.delete(taskId1);

        assertEquals(0, Main.API.all().size());
    }

    @Test
    void testSetCompletedTasks() {
        int taskId1 = Main.API.create(TASK_TITLE_1, 3, "2024-01-10", "Work", "Urgent");

        assertEquals(false, Main.API.all().get(0).isCompleted());

        Main.API.setCompleted(taskId1, true);

        assertEquals(true, Main.API.all().get(0).isCompleted());
    }

    @Test
    void testFilterByCompleted() {
        int taskId1 = Main.API.create(TASK_TITLE_1, 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create(TASK_TITLE_2, 5, null, "home");

        Main.API.setCompleted(taskId2, true);

        List<String> expectedInCompleteSummaries = Collections.singletonList(SUMMARY_TASK_1_INCOMPLETE);
        assertEquals(String.join(System.lineSeparator(), expectedInCompleteSummaries), Main.API.summarize(Main.API.list(false, null, null, null, null, null, null)));

        List<String> expectedCompleteSummaries = Collections.singletonList(SUMMARY_TASK_2_COMPLETE);
        assertEquals(String.join(System.lineSeparator(), expectedCompleteSummaries), Main.API.summarize(Main.API.list(true, null, null, null, null, null, null)));
    }

    @Test
    void testFilterByTag() {
        int taskId1 = Main.API.create(TASK_TITLE_1, 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create(TASK_TITLE_2, 5, null, "home");

        List<String> expectedWorkSummaries = Collections.singletonList(SUMMARY_TASK_1_INCOMPLETE);
        assertEquals(String.join(System.lineSeparator(), expectedWorkSummaries), Main.API.summarize(Main.API.list(null, null, null, TAG_WORK, null, null, null)));

        List<String> expectedHomeSummaries = Collections.singletonList(SUMMARY_TASK_2_INCOMPLETE);
        assertEquals(String.join(System.lineSeparator(), expectedHomeSummaries), Main.API.summarize(Main.API.list(null, null, null, TAG_HOME, null, null, null)));
    }

    @Test
    void testFilterByPriorityRange() {
        int taskId1 = Main.API.create(TASK_TITLE_1, 3, "2024-01-10", "Work", "Urgent");
        int taskId3 = Main.API.create(TASK_TITLE_3, 2, null, "home");

        List<String> expectedLowPrioritySummaries = Collections.singletonList(SUMMARY_TASK_3_COMPLETE);
        assertEquals(String.join(System.lineSeparator(), expectedLowPrioritySummaries), Main.API.summarize(Main.API.list(null, 1, 2, null, null, null, null)));

        List<String> expectedHighPrioritySummaries = Collections.singletonList(SUMMARY_TASK_1_INCOMPLETE);
        assertEquals(String.join(System.lineSeparator(), expectedHighPrioritySummaries), Main.API.summarize(Main.API.list(null, 3, 5, null, null, null, null)));
    }

    @Test
    void testFilterByDueBounds() {
        int taskId1 = Main.API.create(TASK_TITLE_1, 3, "2024-01-10", "Work", "Urgent");
        int taskId3 = Main.API.create(TASK_TITLE_3, 2, null, "home");

        List<String> expectedDueBefore20 = Arrays.asList(SUMMARY_TASK_1_INCOMPLETE, SUMMARY_TASK_3_COMPLETE);
        assertEquals(String.join(System.lineSeparator(), expectedDueBefore20), Main.API.summarize(Main.API.list(null, null, null, null, "2024-01-20", null, null)));

        List<String> expectedDueAfter05 = Arrays.asList(SUMMARY_TASK_1_INCOMPLETE, SUMMARY_TASK_3_COMPLETE);
        assertEquals(String.join(System.lineSeparator(), expectedDueAfter05), Main.API.summarize(Main.API.list(null, null, null, null, null, "2024-01-05", null)));
    }

    @Test
    void testSortTasks() {
        int taskId1 = Main.API.create(TASK_TITLE_1, 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create(TASK_TITLE_2, 5, null, "home");
        int taskId3 = Main.API.create(TASK_TITLE_3, 2, null, "home");

        Main.API.setCompleted(taskId2, true);
        Main.API.setCompleted(taskId3, true);

        List<String> expectedDefaultSortedSummaries = Arrays.asList(SUMMARY_TASK_1_INCOMPLETE, SUMMARY_TASK_2_COMPLETE, SUMMARY_TASK_3_COMPLETE);
        assertEquals(String.join(System.lineSeparator(), expectedDefaultSortedSummaries), Main.API.summarize(Main.API.list(null, null, null, null, null, null, null)));

        List<String> expectedExplicitDefaultSortedSummaries = Arrays.asList(SUMMARY_TASK_1_INCOMPLETE, SUMMARY_TASK_2_COMPLETE, SUMMARY_TASK_3_COMPLETE);
        assertEquals(String.join(System.lineSeparator(), expectedExplicitDefaultSortedSummaries), Main.API.summarize(Main.API.list(null, null, null, null, null, null, SORT_SPEC_DEFAULT)));
    }

    @Test
    void testSummarizeTasks() {
        int taskId1 = Main.API.create(TASK_TITLE_1, 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create(TASK_TITLE_2, 5, null, "home");

        List<String> expectedSummaries = Arrays.asList(SUMMARY_TASK_1_INCOMPLETE, SUMMARY_TASK_2_INCOMPLETE);
        assertEquals(String.join(System.lineSeparator(), expectedSummaries), Main.API.summarize(Main.API.list(null, null, null, null, null, null, null)));
    }

    @ParameterizedTest(name = "Invalid title \"{0}\" should throw exception")
    @MethodSource("invalidTitleCases")
    void testCreateTaskWithInvalidTitle(String invalidTitle) {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(invalidTitle, 3, "2024-01-10", "Work", "Urgent");
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    void testCreateTaskWithInvalidPriority() {
        Exception exceptionTooLow = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(TASK_TITLE_1, 0, "2024-01-10", "Work", "Urgent");
        });
        assertNotNull(exceptionTooLow.getMessage());

        Exception exceptionTooHigh = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(TASK_TITLE_1, 6, "2024-01-10", "Work", "Urgent");
        });
        assertNotNull(exceptionTooHigh.getMessage());
    }

    @Test
    void testCreateTaskWithDuplicateId() {
        int taskId1 = Main.API.create(TASK_TITLE_1, 3, "2024-01-10", "Work", "Urgent");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(TASK_TITLE_2, 5, null, "home", taskId1);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    void testEditNonExistentTask() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(999, "Nonexistent Task", 5, "2024-01-20", "Work", "Personal");
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    void testDeleteNonExistentTask() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.delete(999);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    void testSetCompletedNonExistentTask() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.setCompleted(999, true);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    void testParseValidDate() {
        assertEquals(DUE_DATE_1, Main.API.parseDateOrNull("2024-01-10"));
    }

    @Test
    void testParseInvalidDate() {
        assertThrows(DateTimeParseException.class, () -> {
            Main.API.parseDateOrNull("2024-01-40");
        });
        assertThrows(DateTimeParseException.class, () -> {
            Main.API.parseDateOrNull("invalid");
        });
    }

    @Test
    void testNormalizeTitle() {
        assertEquals("Task A", Main.API.normalizeTitle("  Task A "));
    }

    @Test
    void testNormalizeTags() {
        SortedSet<String> expectedTags = new TreeSet<>(Arrays.asList("urgent", "work"));
        assertEquals(expectedTags, Main.API.normalizeTags("Work", " Urgent "));
    }

    @Test
    void testFindById() {
        int taskId1 = Main.API.create(TASK_TITLE_1, 3, "2024-01-10", "Work", "Urgent");

        TaskView taskView = Main.API.all().stream()
                .filter(task -> task.getId() == taskId1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));

        assertEquals(taskId1, taskView.getId());
        assertEquals("Task A", taskView.getTitle());
    }

    @Test
    void testFindByIdNonExistent() {
        assertFalse(Main.API.findById(999).isPresent());
    }
}