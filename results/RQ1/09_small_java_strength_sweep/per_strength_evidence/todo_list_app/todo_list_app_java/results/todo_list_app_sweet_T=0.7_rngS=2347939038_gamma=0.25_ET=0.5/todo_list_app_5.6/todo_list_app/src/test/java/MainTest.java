import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final int INITIAL_TASK_ID = 1;
    private static final int UPDATED_TASK_ID = 1;
    private static final int NEW_TASK_ID = 2;
    private static final int NON_EXISTENT_TASK_ID = 999;
    private static final String TASK_TITLE_A = "Task A";
    private static final String TASK_TITLE_B = "Task B";
    private static final int TASK_PRIORITY_LOW = 1;
    private static final int TASK_PRIORITY_MID = 3;
    private static final int TASK_PRIORITY_HIGH = 5;
    private static final int UPDATED_TASK_PRIORITY = 4;
    private static final String TASK_DUE_DATE_1 = "2024-01-10";
    private static final String TASK_TAG_WORK = "Work";
    private static final String TASK_TAG_HOME = "Home";
    private static final String TASK_TAG_URGENT = "Urgent";

    private static final String EXPECTED_SUMMARY_AFTER_CREATE_ONE_TASK = "1|Task A|3|2024-01-10|false|work,urgent";
    private static final String EXPECTED_SUMMARY_AFTER_EDIT_TASK = "1|Task A Edited|4|2024-01-10|false|work,urgent";
    private static final String EXPECTED_SUMMARY_AFTER_COMPLETE_TASK = "1|Task A Edited|4|2024-01-10|true|work,urgent\n2|Task B|5||true|home";
    private static final String EXPECTED_SUMMARY_AFTER_LIST_UNCOMPLETED_TASKS = "1|Task A Edited|4|2024-01-10|false|work,urgent";

    @BeforeEach
    void setUp() {
        Main.API.reset();
    }

    @Test
    void testMainMethodReturnsImmediately() {
        Main.main(new String[]{});
        // No assertions needed. This test ensures main does not exit abruptly or cause failures.
    }

    @Test
    void testCreationOfTasksWithDifferentPriorities() {
        Main.API.create(TASK_TITLE_A, TASK_PRIORITY_MID, TASK_DUE_DATE_1, TASK_TAG_WORK, TASK_TAG_URGENT);
        Main.API.create(TASK_TITLE_B, TASK_PRIORITY_HIGH, null, TASK_TAG_HOME);
        String summary = Main.API.summarize(Main.API.list(null, null, null, null, null, null, null));
        assertEquals(EXPECTED_SUMMARY_AFTER_COMPLETE_TASK, summary);
    }

    @Test
    void testEditionOfTasksIncludingTags() {
        Main.API.create(TASK_TITLE_A, TASK_PRIORITY_MID, TASK_DUE_DATE_1, TASK_TAG_WORK, TASK_TAG_URGENT);
        Main.API.edit(INITIAL_TASK_ID, "Task A Edited", UPDATED_TASK_PRIORITY, TASK_DUE_DATE_1, TASK_TAG_WORK, TASK_TAG_URGENT);
        String summary = Main.API.summarize(Main.API.list(null, null, null, null, null, null, null));
        assertEquals(EXPECTED_SUMMARY_AFTER_EDIT_TASK, summary);
    }

    @Test
    void testDeletingTasksById() {
        Main.API.create(TASK_TITLE_A, TASK_PRIORITY_MID, TASK_DUE_DATE_1, TASK_TAG_WORK, TASK_TAG_URGENT);
        Main.API.delete(INITIAL_TASK_ID);
        String summary = Main.API.summarize(Main.API.list(null, null, null, null, null, null, null));
        assertTrue(summary.isEmpty());
    }

    @Test
    void testSettingTasksCompletedFlag() {
        Main.API.create(TASK_TITLE_A, TASK_PRIORITY_MID, TASK_DUE_DATE_1, TASK_TAG_WORK, TASK_TAG_URGENT);
        Main.API.create(TASK_TITLE_B, TASK_PRIORITY_HIGH, null, TASK_TAG_HOME);
        Main.API.setCompleted(INITIAL_TASK_ID, true);
        Main.API.setCompleted(NEW_TASK_ID, true);
        String summary = Main.API.summarize(Main.API.list(null, null, null, null, null, null, null));
        assertEquals(EXPECTED_SUMMARY_AFTER_COMPLETE_TASK, summary);
    }

    @Test
    void testListingOnlyUncompletedTasksFilteredByTag() {
        Main.API.create(TASK_TITLE_A, TASK_PRIORITY_MID, TASK_DUE_DATE_1, TASK_TAG_WORK, TASK_TAG_URGENT);
        Main.API.create(TASK_TITLE_B, TASK_PRIORITY_HIGH, null, TASK_TAG_HOME);
        Main.API.setCompleted(NEW_TASK_ID, true);
        List<Main.TaskView> filteredTasks = Main.API.list(false, null, null, TASK_TAG_WORK, null, null, null);
        String summary = Main.API.summarize(filteredTasks);
        assertEquals(EXPECTED_SUMMARY_AFTER_LIST_UNCOMPLETED_TASKS, summary);
    }

    @Test
    void testExceptionWhenEditingNonExistentTask() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(NON_EXISTENT_TASK_ID, "Does Not Exist", TASK_PRIORITY_LOW, TASK_DUE_DATE_1, TASK_TAG_HOME);
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    void testExceptionWhenSettingCompleteFlagToNonExistentTask() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.setCompleted(NON_EXISTENT_TASK_ID, true);
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    void testExceptionWhenInvalidTitleProvidedForCreation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", TASK_PRIORITY_LOW, TASK_DUE_DATE_1, TASK_TAG_HOME);
        });
        assertEquals("Title cannot be blank after trimming", exception.getMessage());
    }

    @Test
    void testExceptionWhenInvalidTitleProvidedForEdition() {
        Main.API.create(TASK_TITLE_A, TASK_PRIORITY_MID, TASK_DUE_DATE_1, TASK_TAG_WORK, TASK_TAG_URGENT);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(INITIAL_TASK_ID, "", TASK_PRIORITY_LOW, TASK_DUE_DATE_1, TASK_TAG_HOME);
        });
        assertEquals("Title cannot be blank after trimming", exception.getMessage());
    }

    @Test
    void testExceptionWhenInvalidPriorityIsPassed() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(TASK_TITLE_A, 6, TASK_DUE_DATE_1, TASK_TAG_HOME);
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    void testExceptionWhenInvalidISOFormatDateSupplied() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(TASK_TITLE_A, TASK_PRIORITY_LOW, "invalid-date", TASK_TAG_HOME);
        });
        assertEquals("Invalid date format, must be ISO format.", exception.getMessage());
    }
}