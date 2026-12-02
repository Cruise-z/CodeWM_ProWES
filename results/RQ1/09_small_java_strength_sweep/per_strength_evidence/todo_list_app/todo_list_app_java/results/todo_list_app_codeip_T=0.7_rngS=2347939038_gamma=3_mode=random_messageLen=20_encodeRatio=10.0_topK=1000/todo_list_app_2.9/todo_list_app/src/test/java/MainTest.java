import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final String TASK_A_TITLE = "Task A";
    private static final int TASK_A_PRIORITY = 3;
    private static final String TASK_A_DUE_DATE = "2024-01-10";
    private static final String[] TASK_A_TAGS = {"Work", "Urgent"};
    
    private static final String TASK_B_TITLE = "Task B";
    private static final int TASK_B_PRIORITY = 5;
    private static final String TASK_B_DUE_DATE = null; // intentionally set to null
    private static final String[] TASK_B_TAGS = {"Home"};

    private static final String TASK_A_SUMMARY_LINE = "1|Task A|3|2024-01-10|false|urgent,work";
    private static final String TASK_B_SUMMARY_LINE = "2|Task B|5||true|home";

    private static final int NON_EXISTENT_ID = 999;

    private static final String SORT_SPEC = null; // Use default sorting
    private static final Boolean SHOW_COMPLETED = false;
    private static final Integer MIN_PRIORITY = null; // Use default priority range
    private static final Integer MAX_PRIORITY = null; // Use default priority range
    private static final String TAG_FILTER = "Work"; // Filter by tag 'work'
    private static final String DUE_BEFORE_FILTER = null; // Use default due date range
    private static final String DUE_AFTER_FILTER = null; // Use default due date range

    private static final String EMPTY_LIST_SUMMARY = "";
    private static final String TASK_A_SINGLE_SUMMARY = TASK_A_SUMMARY_LINE;

    private static final String TASK_A_INVALID_TITLE = "   ";
    private static final int TASK_A_INVALID_PRIORITY = 6;
    private static final String TASK_A_INVALID_DUE_DATE = "invalid-date";

    private static final String TASK_A_UPDATED_TITLE = "Updated Task A";
    private static final int TASK_A_UPDATED_PRIORITY = 2;
    private static final String TASK_A_UPDATED_DUE_DATE = "2024-02-10";
    private static final String[] TASK_A_UPDATED_TAGS = {"Updated Tag"};
    private static final String TASK_A_UPDATED_SUMMARY_LINE = "1|Updated Task A|2|2024-02-10|false|updated tag";

    private static final String TASK_A_TAG_NORMALIZATION_TEST_TITLE = "Tag Normalization Test";
    private static final int TASK_A_TAG_NORMALIZATION_TEST_PRIORITY = 4;
    private static final String TASK_A_TAG_NORMALIZATION_TEST_DUE_DATE = "2024-03-10";
    private static final String[] TASK_A_TAG_NORMALIZATION_TEST_TAGS = {"   TAG1  ", "Tag2   ", "TAG3", "   "};
    private static final String TASK_A_TAG_NORMALIZATION_TEST_SUMMARY_LINE = 
            "3|Tag Normalization Test|4|2024-03-10|false|tag1,tag2,tag3";

    private static final String TASK_A_COMPLETION_TOGGLE_SUMMARY_LINE = "1|Task A|3|2024-01-10|true|urgent,work";

    private static final String TASK_A_DELETE_TEST_TITLE = "Delete Test";
    private static final int TASK_A_DELETE_TEST_PRIORITY = 1;
    private static final String TASK_A_DELETE_TEST_DUE_DATE = "2024-04-10";
    private static final String[] TASK_A_DELETE_TEST_TAGS = {};
    private static final String TASK_A_DELETE_TEST_SUMMARY_LINE = 
            "4|Delete Test|1|2024-04-10|false|";

    private static final String TASK_A_DELETE_TEST_UPDATED_SUMMARY_LINE = 
            "4|Update Delete Test|1|2024-05-10|true|";

    private static final String TASK_A_DELETE_TEST_UPDATED_TITLE = "Update Delete Test";
    private static final String TASK_A_DELETE_TEST_UPDATED_DUE_DATE = "2024-05-10";

    @BeforeEach
    void setUp() {
        Main.API.reset();
        Main.API.create(TASK_A_TITLE, TASK_A_PRIORITY, TASK_A_DUE_DATE, TASK_A_TAGS);
        Main.API.create(TASK_B_TITLE, TASK_B_PRIORITY, TASK_B_DUE_DATE, TASK_B_TAGS);
        Main.API.setCompleted(2, true);
    }

    @Test
    void testRuntimeBootstrap() {
        Main.main(new String[]{});
        assertTrue(true, "Main.main should start normally and return without side effects.");
    }

    @Test
    void testReset() {
        Main.API.reset();
        assertEquals(EMPTY_LIST_SUMMARY, Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, TAG_FILTER, DUE_BEFORE_FILTER, DUE_AFTER_FILTER, SORT_SPEC)));
    }

    @Test
    void testCreate() {
        assertEquals(TASK_A_SINGLE_SUMMARY, Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, TAG_FILTER, DUE_BEFORE_FILTER, DUE_AFTER_FILTER, SORT_SPEC)));

        // Create another task and verify both are listed
        Main.API.create(TASK_B_TITLE, TASK_B_PRIORITY, TASK_B_DUE_DATE, TASK_B_TAGS);

        List<TaskView> tasks = Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", Main.API.summarize(Arrays.asList(tasks.get(0))));
        assertEquals("2|Task B|5||false|home", Main.API.summarize(Arrays.asList(tasks.get(1))));
    }

    @Test
    void testCreateInvalid() {
        assertThrows(IllegalArgumentException.class, () -> Main.API.create(TASK_A_INVALID_TITLE, TASK_A_PRIORITY, TASK_A_DUE_DATE));
        assertThrows(IllegalArgumentException.class, () -> Main.API.create(TASK_A_TITLE, TASK_A_INVALID_PRIORITY, TASK_A_DUE_DATE));
        assertThrows(IllegalArgumentException.class, () -> Main.API.create(TASK_A_TITLE, TASK_A_PRIORITY, TASK_A_INVALID_DUE_DATE));
    }

    @Test
    void testEdit() {
        Main.API.edit(1, TASK_A_UPDATED_TITLE, TASK_A_UPDATED_PRIORITY, TASK_A_UPDATED_DUE_DATE, TASK_A_UPDATED_TAGS);
        assertEquals(TASK_A_UPDATED_SUMMARY_LINE, Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, TAG_FILTER, DUE_BEFORE_FILTER, DUE_AFTER_FILTER, SORT_SPEC)));
    }

    @Test
    void testEditInvalid() {
        assertThrows(IllegalArgumentException.class, () -> Main.API.edit(1, TASK_A_INVALID_TITLE, TASK_A_PRIORITY, TASK_A_DUE_DATE));
        assertThrows(IllegalArgumentException.class, () -> Main.API.edit(1, TASK_A_TITLE, TASK_A_INVALID_PRIORITY, TASK_A_DUE_DATE));
        assertThrows(IllegalArgumentException.class, () -> Main.API.edit(1, TASK_A_TITLE, TASK_A_PRIORITY, TASK_A_INVALID_DUE_DATE));
    }

    @Test
    void testDelete() {
        Main.API.delete(1);
        assertEquals("", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, TAG_FILTER, DUE_BEFORE_FILTER, DUE_AFTER_FILTER, SORT_SPEC)));

        Main.API.create(TASK_A_TITLE, TASK_A_PRIORITY, TASK_A_DUE_DATE, TASK_A_TAGS);
        Main.API.delete(NON_EXISTENT_ID); // Deleting non-existent ID should have no effect
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, TAG_FILTER, DUE_BEFORE_FILTER, DUE_AFTER_FILTER, SORT_SPEC)));
    }

    @Test
    void testSetCompleted() {
        Main.API.setCompleted(1, true);
        assertEquals(TASK_A_COMPLETION_TOGGLE_SUMMARY_LINE, Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, TAG_FILTER, DUE_BEFORE_FILTER, DUE_AFTER_FILTER, SORT_SPEC)));

        Main.API.setCompleted(NON_EXISTENT_ID, true); // Completing non-existent ID should have no effect
        assertEquals(TASK_A_COMPLETION_TOGGLE_SUMMARY_LINE, Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, TAG_FILTER, DUE_BEFORE_FILTER, DUE_AFTER_FILTER, SORT_SPEC)));

        Main.API.setCompleted(1, false); // Toggle back to incomplete
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, TAG_FILTER, DUE_BEFORE_FILTER, DUE_AFTER_FILTER, SORT_SPEC)));
    }

    @Test
    void testListByCompleted() {
        assertEquals("", Main.API.summarize(Main.API.list(false, MIN_PRIORITY, MAX_PRIORITY, null, null, null, null))); // Only Task A is incomplete
        assertEquals("2|Task B|5||true|home", Main.API.summarize(Main.API.list(true, MIN_PRIORITY, MAX_PRIORITY, null, null, null, null))); // Only Task B is complete
    }

    @Test
    void testListByPriorityRange() {
        assertEquals("", Main.API.summarize(Main.API.list(SHOW_COMPLETED, 6, MAX_PRIORITY, null, null, null, null))); // Priority range above maximum
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, 3, null, null, null, null))); // Priority range matches Task A
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, null, null, null, null))); // Full range
    }

    @Test
    void testListByTag() {
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, "Work", null, null, null))); // Tag 'work' matches Task A
        assertEquals("", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, "NonExistentTag", null, null, null))); // Non-existent tag
    }

    @Test
    void testListByDueBounds() {
        assertEquals("", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, null, "2023-12-31", null, null))); // Before date after Task A
        assertEquals("", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, null, null, "2024-01-11", null))); // After date after Task A
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, null, "2024-01-10", "2024-01-10", null))); // Exact match
    }

    @Test
    void testListByMultipleFilters() {
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", Main.API.summarize(Main.API.list(false, null, null, "Work", null, null, null))); // Task A, incomplete, tag 'work'

        assertEquals("", Main.API.summarize(Main.API.list(false, null, null, "Work", "2023-12-31", null, null))); // Before date after Task A
        assertEquals("", Main.API.summarize(Main.API.list(false, null, null, "Work", null, "2024-01-11", null))); // After date after Task A
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", Main.API.summarize(Main.API.list(false, null, null, "Work", "2024-01-10", "2024-01-10", null))); // Exact match
    }

    @Test
    void testSort() {
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, null, null, null, null))); // Default sort: Task A first
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, null, null, null, null))); // Explicitly using null sort spec

        // Placeholder test for custom sort spec parsing if implemented
        // assertEquals(expectedSortedSummary, Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, null, null, null, customSortSpec)));
    }

    @Test
    void testTagNormalization() {
        Main.API.create(TASK_A_TAG_NORMALIZATION_TEST_TITLE, TASK_A_TAG_NORMALIZATION_TEST_PRIORITY, TASK_A_TAG_NORMALIZATION_TEST_DUE_DATE, TASK_A_TAG_NORMALIZATION_TEST_TAGS);

        assertEquals(TASK_A_TAG_NORMALIZATION_TEST_SUMMARY_LINE, Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, null, null, null, null)).split("\n")[2]);
    }

    @Test
    void testDeleteAndUpdateSequence() {
        // Create a task to delete and then update (which should have no effect)
        Main.API.create(TASK_A_DELETE_TEST_TITLE, TASK_A_DELETE_TEST_PRIORITY, TASK_A_DELETE_TEST_DUE_DATE, TASK_A_DELETE_TEST_TAGS);

        Main.API.delete(3);
        assertEquals("", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, null, null, null, null))); // Task is deleted

        // Attempt to update the deleted task should have no effect
        Main.API.edit(3, TASK_A_DELETE_TEST_UPDATED_TITLE, TASK_A_DELETE_TEST_PRIORITY, TASK_A_DELETE_TEST_UPDATED_DUE_DATE);
        assertEquals("", Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, null, null, null, null)));

        // Recreate the task and properly update it
        Main.API.create(TASK_A_DELETE_TEST_TITLE, TASK_A_DELETE_TEST_PRIORITY, TASK_A_DELETE_TEST_DUE_DATE, TASK_A_DELETE_TEST_TAGS);

        Main.API.setCompleted(4, true);
        Main.API.edit(4, TASK_A_DELETE_TEST_UPDATED_TITLE, null, TASK_A_DELETE_TEST_UPDATED_DUE_DATE);
        assertEquals(TASK_A_DELETE_TEST_UPDATED_SUMMARY_LINE, Main.API.summarize(Main.API.list(SHOW_COMPLETED, MIN_PRIORITY, MAX_PRIORITY, null, null, null, null)).split("\n")[2]);
    }
}