import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Bootstrap the application
        api = new Main.API();
        api.reset(); // Reset state before each test
    }

    @Test
    public void testCreateTask() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        Main.TaskView taskView = getTaskById(api.list(false, null, null, null, null, null, null), id);
        assertNotNull(taskView);
        assertEquals(1, taskView.id);
        assertEquals("Test Task", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertEquals(false, taskView.completed);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testCreateInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be in [1, 5]", exception.getMessage());

        Exception lowPriorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be in [1, 5]", lowPriorityException.getMessage());
    }

    @Test
    public void testCreateInvalidTitle() {
        Exception nullTitleException = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", nullTitleException.getMessage());

        Exception blankTitleException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", blankTitleException.getMessage());
    }

    @Test
    public void testCreateInvalidDate() {
        Exception malformedDateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 3, "Invalid Date", "Work");
        });
        assertEquals("Date must be in ISO format: YYYY-MM-DD", malformedDateException.getMessage());

        Exception nullDateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 3, "", "Work");
        });
        assertNull(api.create("Test Task", 3, null, "Work"), "Due date can be null");

        Exception blankDateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 3, "", "Work");
        });
        assertNull(api.create("Test Task", 3, null, "Work"), "Due date can be null");

        Exception tooNewDateString = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 3, LocalDate.now().plusYears(2).format(DateTimeFormatter.ISO_LOCAL_DATE), "Work");
        });
    }

    @Test
    public void testCreateInvalidTags() {
        int id = api.create("Test Task", 3, "2024-01-10", null, "", null, "   ");
        Main.TaskView taskView = getTaskById(api.list(false, null, null, null, null, null, null), id);
        assertNotNull(taskView);
        assertEquals("", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task", 2, "2024-01-11");
        Main.TaskView taskView = getTaskById(api.list(false, null, null, null, null, null, null), id);
        assertNotNull(taskView);
        assertEquals(2, taskView.priority);
        assertEquals("Updated Task", taskView.title);
        assertEquals("2024-01-11", taskView.dueIso);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.delete(id);
        Main.TaskView taskView = getTaskById(api.list(false, null, null, null, null, null, null), id);
        assertNull(taskView);
    }

    @Test
    public void testSetCompletedTask() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id, true);
        Main.TaskView taskView = getTaskById(api.list(false, null, null, null, null, null, null), id);
        assertNotNull(taskView);
        assertTrue(taskView.completed);
    }

    @Test
    public void testTaskFiltering() {
        api.create("Test Task 1", 3, "2024-01-10", "Work", "Urgent");
        api.create("Test Task 2", 2, null, "Home");
        api.create("Test Task 3", 3, "2024-01-11", "Work");
        
        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 3, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by due dates
        List<Main.TaskView> dueDateFilteredTasks = api.list(false, null, null, null, "2024-01-10", null, null);
        assertEquals(2, dueDateFilteredTasks.size());

        // Combined Filters
        List<Main.TaskView> combinedFilteredTasks = api.list(false, 3, 3, "Work", null, null, null);
        assertEquals(2, combinedFilteredTasks.size());

    }

    @Test
    public void testTaskSorting() {
        api.create("Test Task 3", 3, "2024-01-11", "Work");
        api.create("Test Task 2", 2, null, "Home");
        api.create("Test Task 1", 3, "2024-01-10", "Work");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertNotNull(taskViews);

        // Check default sorting: dueDate asc (nulls last), priority desc, id asc
        Main.TaskView firstTask = taskViews.get(0);
        Main.TaskView secondTask = taskViews.get(1);
        Main.TaskView thirdTask = taskViews.get(2);

        assertNotNull(firstTask);
        assertNotNull(secondTask);
        assertNotNull(thirdTask);
        assertNotNull(thirdTask.dueIso, "Third task should have a dueDate");

        assertEquals(2, secondTask.id, "Uncompleted task with null dueDate has id 2, highest priority.");
        assertEquals(2, secondTask.priority, "Uncompleted task with null dueDate has priority 2.");
        
        assertNotNull(thirdTask);
        assertNotNull(thirdTask.dueIso, "Third task should have a dueDate");

        assertEquals(2, thirdTask.id, thirdTask.dueIso + " Third task should be after second");
    }

    @Test
    public void testTaskSummarization() {
        api.create("Test Task 3", 3, "2024-01-11", "Work");
        api.create("Test Task 2", 2, null, "Home");
        api.create("Test Task 1", 3, "2024-01-10", "Work");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertNotNull(taskViews);

        String expectedSummary = 
                "1|Test Task 1|3|2024-01-10|false|work\n" +
                "2|Test Task 2|2||false|home\n" +
                "3|Test Task 3|3|2024-01-11|false|work";

        String summary = api.summarize(taskViews);

        assertEquals(expectedSummary, summary);
    }

    private Main.TaskView getTaskById(List<Main.TaskView> taskViews, int id) {
        for (Main.TaskView taskView : taskViews) {
            if (taskView.id == id) {
                return taskView;
            }
        }
        return null;
    }
}