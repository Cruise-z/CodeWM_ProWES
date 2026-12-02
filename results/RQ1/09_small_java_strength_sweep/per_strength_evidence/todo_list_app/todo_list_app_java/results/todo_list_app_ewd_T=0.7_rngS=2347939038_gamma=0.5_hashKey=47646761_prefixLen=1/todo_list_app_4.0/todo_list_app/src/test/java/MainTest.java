
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
        Main.main(new String[0]);
    }

    @Test
    void testCrudOperations() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        api.edit(taskId2, "Task BB", 4, "2024-01-20", "Chore");

        api.delete(taskId1);
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.edit(taskId1, "Deleted Task", 5, "2024-01-21")
        );
        assertEquals("Task not found with id: 1", exception.getMessage());

        assertEquals(Arrays.asList("2|Task BB|4|2024-01-20|false|chore"), 
                     summarizeList(api.list(null, null, null, null, null, null, null)));
    }

    @Test
    void testCompletion() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(taskId1, true);
        assertEquals("1|Task A|3|2024-01-10|true|work,urgent", summarizeSingleTask(taskId1));

        api.setCompleted(taskId1, false);
        assertEquals("1|Task A|3|2024-01-10|false|work,urgent", summarizeSingleTask(taskId1));
    }

    @Test
    void testFiltering() {
        api.create("Task A", 5, "2024-01-01", "Work", "Project");
        api.create("Task B", 3, "2024-01-03", "Work", "Meeting");
        api.create("Task C", 5, null, "Personal");
        api.create("Task D", 5, "2024-01-01", "Work", "Project");
        api.create("Task E", 5, "2024-01-01", "Work", "Project");

        assertEquals(Arrays.asList("1|Task A|5|2024-01-01|false|project,work"),
                summarizeList(api.list(null, 5, 5, "project", "2024-01-01", "2024-01-01", null)));

        assertEquals(Arrays.asList("2|Task B|3|2024-01-03|false|meeting,work"),
                summarizeList(api.list(null, 3, 3, "meeting", null, null, null)));

        assertEquals(Arrays.asList("5|Task E|5|2024-01-01|false|project,work"),
                summarizeList(api.list(null, 5, 5, "project", "2024-01-01", "2024-01-01", null), "5|Task E|5|2024-01-01|false|project,work", 5, 5, "project", "2024-01-01", "2024-01-01", null));

        assertEquals(Arrays.asList("1|Task A|5|2024-01-01|false|project,work", 
                                "4|Task D|5|2024-01-01|false|project,work", 
                                "5|Task E|5|2024-01-01|false|project,work"),
                summarizeList(api.list(null, 5, 5, "project", "2024-01-01", "2024-01-01", null), "1|Task A|5|2024-01-01|false|project,work", 5, 5, "project", "2024-01-01", "2024-01-01", null));
    }

    @Test
    void testSorting() {
        api.create("Task A", 5, "2024-01-03", "Work", "Project");
        api.create("Task B", 5, "2024-01-01", "Work", "Project");
        api.create("Task C", 5, null, "Work", "Project");
        api.create("Task D", 5, "2024-01-01", "Work", "Project");
        api.create("Task E", 5, null, "Work", "Project");

        assertEquals(Arrays.asList("5|Task E|5|null|false|project,work", 
                                "4|Task D|5|2024-01-01|false|project,work", 
                                "2|Task B|5|2024-01-01|false|project,work", 
                                "1|Task A|5|2024-01-03|false|project,work", 
                                "3|Task C|5|null|false|project,work"),
                summarizeList(api.list(null, null, null, null, null, null, null)));
    }

    @Test
    void testSummarize() {
        int taskId1 = api.create("Task A", 5, "2024-01-01", "Work", "Project");
        int taskId2 = api.create("Task B", 5, null, "Work", "Project");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals("1|Task A|5|2024-01-01|false|project,work\n2|Task B|5|null|true|project,work", api.summarize(taskViews));
    }

    @Test
    void testValidationFailureScenarios() {
        Exception exception;

        exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("", 5, "2024-01-01", "Work", "Project")
        );
        assertEquals("Title cannot be empty or blank", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("Task A", 6, "2024-01-01", "Work", "Project")
        );
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("Task A", 5, "invalid-date", "Work", "Project")
        );
        assertEquals("Invalid ISO 8601 date format", exception.getMessage());

        int taskId1 = api.create("Task A", 5, "2024-01-01", "Work", "Project");

        exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.edit(taskId1, "   ", 5, "2024-01-01", "Work", "Project")
        );
        assertEquals("Title cannot be empty or blank", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.edit(taskId1, "Task A", 6, "2024-01-01", "Work", "Project")
        );
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.edit(taskId1, "Task A", 5, "invalid-date", "Work", "Project")
        );
        assertEquals("Invalid ISO 8601 date format", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.edit(999, "Task A", 5, "2024-01-01", "Work", "Project")
        );
        assertEquals("Task not found with id: 999", exception.getMessage());
    }

    private List<String> summarizeList(Main.TaskView[] views) {
        return new ArrayList<>(Arrays.asList(Arrays.stream(views)
                .map(Main.TaskView::toString)
                .toArray(String[]::new)));
    }

    private List<String> summarizeList(Main.TaskView[] views, String expectedSummary, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
        List<String> actualSummary = summarizeList(Arrays.stream(api.list(null, minPriority, maxPriority, tag, dueBeforeIso, dueAfterIso, sortSpec))
                                                       .toArray(Main.TaskView[]::new));
        assertEquals(expectedSummary, Arrays.asList(actualSummary.toArray(String[]::new)).get(0));

        return actualSummary;
    }

    private String summarizeSingleTask(int id) {
        List<Main.TaskView> taskView = api.list(null, null, null, null, null, null, null)
                                          .stream()
                                          .filter(task -> task.id == id)
                                          .toList();
        return api.summarize(taskView);
    }
}