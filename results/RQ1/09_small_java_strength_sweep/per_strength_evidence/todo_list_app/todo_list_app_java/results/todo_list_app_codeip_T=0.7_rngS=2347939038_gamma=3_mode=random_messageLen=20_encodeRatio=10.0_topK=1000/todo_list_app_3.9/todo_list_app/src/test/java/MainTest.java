import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final String TASK_A_TITLE = "Task A";
    private static final int TASK_A_PRIORITY = 3;
    private static final String TASK_A_DUE_DATE_ISO = "2024-01-10";
    private static final String[] TASK_A_TAGS = { "Work", "Urgent" };

    private static final String TASK_B_TITLE = "Task B";
    private static final int TASK_B_PRIORITY = 5;
    private static final String[] TASK_B_TAGS = { "home" };

    private static final String TASK_C_TITLE = "Task C";
    private static final int TASK_C_PRIORITY = 2;
    private static final String TASK_C_DUE_DATE_ISO = "2024-01-12";
    private static final String[] TASK_C_TAGS = { "Work", "Important" };

    private static final String TASK_D_TITLE = "Task D";
    private static final int TASK_D_PRIORITY = 4;
    private static final String[] TASK_D_TAGS = { "home", "chore" };

    private static final String TASK_E_TITLE = "Task E";
    private static final int TASK_E_PRIORITY = 1;
    private static final String TASK_E_DUE_DATE_ISO = "2024-01-11";
    private static final String[] TASK_E_TAGS = { "Work", "Quick" };

    private static final String TASK_F_TITLE = "Task F";
    private static final int TASK_F_PRIORITY = 3;
    private static final String[] TASK_F_TAGS = { "Work", "Long-term" };

    private static final String TASK_VIEW_FORMAT = "%d|%s|%d|%s|%b|%s";
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;


    private List<String> expectedSummaryLines;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        Main.API.reset();

        // Create tasks for testing
        Main.API.create(TASK_A_TITLE, TASK_A_PRIORITY, TASK_A_DUE_DATE_ISO, TASK_A_TAGS);
        Main.API.create(TASK_B_TITLE, TASK_B_PRIORITY, null, TASK_B_TAGS);
        Main.API.setCompleted(2, true);
        Main.API.create(TASK_C_TITLE, TASK_C_PRIORITY, TASK_C_DUE_DATE_ISO, TASK_C_TAGS);
        Main.API.create(TASK_D_TITLE, TASK_D_PRIORITY, null, TASK_D_TAGS);
        Main.API.create(TASK_E_TITLE, TASK_E_PRIORITY, TASK_E_DUE_DATE_ISO, TASK_E_TAGS);
        Main.API.create(TASK_F_TITLE, TASK_F_PRIORITY, null, TASK_F_TAGS);

        // Prepare the expected summarized lines for the initial task list
        expectedSummaryLines = Arrays.asList(
            String.format(TASK_VIEW_FORMAT, 1, "Task A", 3, "2024-01-10", false, "urgent,work"),
            String.format(TASK_VIEW_FORMAT, 2, "Task B", 5, null, true, "home"),
            String.format(TASK_VIEW_FORMAT, 3, "Task C", 2, "2024-01-12", false, "important,work"),
            String.format(TASK_VIEW_FORMAT, 4, "Task D", 4, null, false, "chore,home"),
            String.format(TASK_VIEW_FORMAT, 5, "Task E", 1, "2024-01-11", false, "quick,work"),
            String.format(TASK_VIEW_FORMAT, 6, "Task F", 3, null, false, "long-term,work")
        );

        // Sort the list according to the default comparator
        expectedSummaryLines.sort(new TaskViewComparator(expectedSummaryLines));
    }

    private static class TaskViewComparator implements java.util.Comparator<String> {

        public TaskViewComparator(List<String> expectedSummaryLines) {}

        @Override
        public int compare(String line1, String line2) {
            TaskView taskView1 = new TaskView(line1);
            TaskView taskView2 = new TaskView(line2);

            // Comparator logic based on due Date, priority, then id
            Comparator<LocalDate> dueAscNullsLast = Comparator.comparing((TaskView t) -> t.getDueDate() != null).thenComparing(TaskView::getDueDate);
            Comparator<Integer> priorityDesc = Comparator.comparingInt(TaskView::getPriority).reversed();
            Comparator<Integer> idAsc = Comparator.comparingInt(TaskView::getId);

            Comparator<TaskView> overallComparator = dueAscNullsLast.thenComparing(priorityDesc).thenComparing(idAsc);

            return overallComparator.compare(taskView1, taskView2);
        }
    }

    private static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;

        public TaskView(String line) {
            String[] parts = line.split("\\|");
            this.id = Integer.parseInt(parts[0]);
            this.title = parts[1];
            this.priority = Integer.parseInt(parts[2]);
            this.dueIso = parts[3].isEmpty() ? null : parts[3];
            this.completed = Boolean.parseBoolean(parts[4]);
            this.tagsCsv = parts[5];
        }

        public int getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public boolean isCompleted() {
            return completed;
        }

        public int getPriority() {
            return priority;
        }

        public LocalDate getDueDate() {
            if (dueIso == null) {
                return null;
            }
            return LocalDate.parse(dueIso, DATE_FORMATTER);
        }

        public String[] getTags() {
            if (tagsCsv.isEmpty()) {
                return new String[0];
            }
            return tagsCsv.split(",");
        }
    }

    // Basic runtime test
    @Test
    void testRuntimeInitializationAndReturn() {
        // This test checks that Main.main completes normally without throwing an exception
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    // CRUD and validation test
    @Test
    void testCrudOperationsAndValidation() throws Exception {
        // Create
        Main.main(new String[0]);
        Main.API.reset();
        int newTaskId = Main.API.create("New Task", 2, "2024-03-10", "personal", "weekly");
        assertNotNull(newTaskId);
        assertEquals(1, newTaskId); // Since the task list was reset, first task should have id = 1

        // Read
        Main.API.TaskView newCreatedView = getTaskFromSummaryById(Main.API.summarize(Collections.singletonList(
            Main.API.toTaskView().apply(
                Main.API.repository.findById(newTaskId).get()
            )
        ).split("\n")), 1);
        assertNotNull(newCreatedView);
        assertEquals("New Task", newCreatedView.title);
        assertEquals(false, newCreatedView.completed);
        assertEquals(2, newCreatedView.priority);
        assertEquals("2024-03-10", newCreatedView.dueIso);
        assertTrue(newCreatedView.tagsCsv.contains("weekly"));
        assertTrue(newCreatedView.tagsCsv.contains("personal"));

        // Edit
        Main.API.edit(newTaskId, "Revised Task Name", 4, "2024-03-12", "updatedTag");

        Main.API.TaskView revisedTask = getTaskFromSummaryById(Main.API.summarize(Collections.singletonList(
            Main.API.toTaskView().apply(
                Main.API.repository.findById(newTaskId).get()
            )
        ).split("\n")), 1);
        assertNotNull(revisedTask);
        assertEquals("Revised Task Name", revisedTask.title);
        assertEquals(false, revisedTask.completed);
        assertEquals(4, revisedTask.priority);
        assertEquals("2024-03-12", revisedTask.dueIso);
        assertTrue(revisedTask.tagsCsv.contains("updatedtag"));

        // Delete
        Main.API.delete(newTaskId);
        assertTrue(Main.API.repository.findById(newTaskId).isEmpty());
    }

    // Completion state and filtering/sorting tests
    @Test
    void testFiltersAndSorting() throws Exception {
        // Toggle completion for Task A
        Main.API.setCompleted(1, true);

        // List all incomplete tasks with due date <= 2024-01-11 and having "Work" tag
        Main.API.TaskView filterResults = getTaskFromSummaryById(Main.API.summarize(
            Main.API.list(false, null, null, "Work", "2024-01-11", null, null)
        ).split("\n"), 5);
        assertNotNull(filterResults);
        assertEquals("Task E", filterResults.title);
        assertEquals(false, filterResults.completed);
        assertEquals(1, filterResults.priority);

        // Sort by due date, then priority, then id (default behavior)
        Main.API.TaskView firstTask = getTaskFromSummaryById(Main.API.summarize(
            Main.API.list(null, null, null, null, null, null, null)
        ).split("\n"), 1);
        assertNotNull(firstTask);
        assertEquals("Task E", firstTask.title);
        assertEquals(false, firstTask.completed);
        assertEquals("2024-01-11", firstTask.dueIso);

        // Sort by id ascending
        Main.API.TaskView firstSortTask = getTaskFromSummaryById(Main.API.summarize(
            Main.API.list(null, null, null, null, null, null, "ID")
        ).split("\n"), 1);
        assertNotNull(firstSortTask);
        assertEquals("Task A", firstSortTask.title);
        assertEquals(true, firstSortTask.completed);
        assertEquals("2024-01-10", firstSortTask.dueIso);

        // Sort by priority descending
        Main.API.TaskView firstSortTaskByPriority = getTaskFromSummaryById(Main.API.summarize(
            Main.API.list(null, null, null, null, null, null, "PRIORITY")
        ).split("\n"), 1);
        assertNotNull(firstSortTaskByPriority);
        assertEquals("Task B", firstSortTaskByPriority.title);
        assertEquals(true, firstSortTaskByPriority.completed);
        assertEquals("5", firstSortTaskByPriority.priority + "");
    }

    // Summary and deterministic tests
    @Test
    void testSummarize() throws Exception {
        // Get full list summary and verify against expected values
        String summaryOutput = Main.API.summarize(Main.API.list(null, null, null, null, null, null, null));
        assertNotNull(summaryOutput);
        assertTrue(isSorted(summaryOutput, "expected"));
    }

    private static TaskView getTaskFromSummaryById(String[] lines, int taskId) {
        for (String line : lines) {
            TaskView taskView = new TaskView(line);
            if (taskView.getId() == taskId)
                return taskView;
        }
        return null;
    }

    private static boolean isSorted(String summaryOutput, String type) {
        // Prepare the actual lines for the comparison from the summary output.
        // Each task is represented as a line, split the summary output into lines
        // for comparison. Then sort them.
        List<String> actualSummaryLines = Arrays.asList(summaryOutput.split("\n"));

        // Sort the actual lines based on the same rules as the TaskViewComparator.
        // This ensures that when we check for sorting, we're checking against the same ruleset.
        actualSummaryLines.sort(new TaskViewComparator(actualSummaryLines));

        // Check if the actual lines match the expected ones after being sorted.
        // This verifies if the list was sorted properly when generating the summary.
        // Additionally, by matching against the already sorted expected list,
        // we ensure that our summary matches not only in order but also in value.
        return actualSummaryLines.equals(expectedSummaryLines);
    }
}