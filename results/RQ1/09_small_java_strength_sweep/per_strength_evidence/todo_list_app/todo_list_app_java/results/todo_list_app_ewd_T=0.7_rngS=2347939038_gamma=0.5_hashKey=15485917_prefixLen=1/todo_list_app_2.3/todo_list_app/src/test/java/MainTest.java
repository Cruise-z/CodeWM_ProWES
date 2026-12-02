import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testBasicCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, null, "Home");

        // Retrieve tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(id1, "Updated Task 1", 4, "2023-12-02", "Work", "Updated");

        // Verify edit
        Main.TaskView updatedTask = tasks.stream()
                .filter(taskView -> taskView.getId() == id1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task 1 not found after edit"));
        assertEquals("Updated Task 1", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.of(2023, 12, 2), updatedTask.getDueDate());
        assertTrue(updatedTask.getTagsCsv().contains("updated"));

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testValidationRules() {
        // Validate invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-01", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 6, "2023-12-01", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Date must be in ISO format (yyyy-MM-dd)", exception.getMessage());
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        api.create("Task 2", 5, null, "Home");
        api.create("Task 3", 2, "2023-12-02", "Work", "Personal");

        // Complete Task 2
        api.setCompleted(2, true);

        // List incomplete tasks with tag "Work"
        List<Main.TaskView> tasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 1", tasks.get(0).getTitle());

        // List tasks with priority between 2 and 4
        tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, tasks.size());
        List<String> titles = tasks.stream()
                .map(Main.TaskView::getTitle)
                .collect(Collectors.toList());
        assertTrue(titles.contains("Task 1"));
        assertTrue(titles.contains("Task 3"));

        // List tasks with due date before 2023-12-02
        tasks = api.list(null, null, null, null, "2023-12-02", null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 1", tasks.get(0).getTitle());

        // List tasks with due date after 2023-12-01
        tasks = api.list(null, null, null, null, null, "2023-12-01", null);
        assertEquals(1, tasks.size());
        assertEquals("Task 3", tasks.get(0).getTitle());

        // List all tasks with default sorting
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        List<Integer> ids = tasks.stream()
                .map(Main.TaskView::getId)
                .collect(Collectors.toList());
        assertEquals(List.of(1, 3, 2), ids);
    }

    @Test
    public void testDeterministicSummarizer() {
        // Create tasks
        api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        api.create("Task 2", 5, null, "Home");
        api.create("Task 3", 2, "2023-12-02", "Work", "Personal");

        // Complete Task 2
        api.setCompleted(2, true);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Task 1|3|2023-12-01|false|work,urgent",
                "2|Task 2|5||true|home",
                "3|Task 3|2|2023-12-02|false|personal,work");
        assertEquals(expectedSummary, summary);
    }
}