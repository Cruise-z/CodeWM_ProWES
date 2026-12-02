import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]);
        this.api = new Main.API();
        this.api.reset();
    }

    @Test
    public void testTaskCreationAndRetrieval() {
        int id1 = api.create("Task 1", 3, "2023-09-01", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, null, "Home");

        Main.TaskView taskView1 = findTaskViewById(id1);
        Main.TaskView taskView2 = findTaskViewById(id2);

        assertNotNull(taskView1);
        assertNotNull(taskView2);
        assertEquals(1, taskView1.id);
        assertEquals(2, taskView2.id);
        assertEquals("Task 1", taskView1.title);
        assertEquals("Task 2", taskView2.title);
        assertFalse(taskView1.completed);
        assertFalse(taskView2.completed);
        assertEquals(3, taskView1.priority);
        assertEquals(5, taskView2.priority);
        assertEquals("2023-09-01", taskView1.dueIso);
        assertNull(taskView2.dueIso);
        assertEquals("home", taskView2.tagsCsv);
        assertEquals("urgent,work", taskView1.tagsCsv);
    }

    @Test
    public void testTaskEditing() {
        int id = api.create("Task 3", 4, "2023-09-02", "Project", "Personal");

        Main.TaskView initialTaskView = findTaskViewById(id);
        assertNotNull(initialTaskView);

        api.edit(id, "Updated Task 3", 3, "2023-09-05", "Work", "Updated");

        Main.TaskView updatedTaskView = findTaskViewById(id);
        assertNotNull(updatedTaskView);

        assertEquals(1, updatedTaskView.id);
        assertEquals("updated task 3", updatedTaskView.title);
        assertFalse(updatedTaskView.completed);
        assertEquals(3, updatedTaskView.priority);
        assertEquals("2023-09-05", updatedTaskView.dueIso);
        assertEquals("personal,updated,work", updatedTaskView.tagsCsv);
    }

    @Test
    public void testTaskDeletion() {
        int id = api.create("Task 4", 4, "2023-09-06", "Delete");

        assertNotNull(findTaskViewById(id));
        api.delete(id);
        assertNull(findTaskViewById(id));
    }

    @Test
    public void testTaskCompletion() {
        int id = api.create("Task 5", 4, "2023-09-06", "Complete", "Pending");

        Main.TaskView initialTaskView = findTaskViewById(id);
        assertNotNull(initialTaskView);

        assertFalse(initialTaskView.completed);
        api.setCompleted(id, true);
        
        Main.TaskView updatedTaskView = findTaskViewById(id);
        assertNotNull(updatedTaskView);

        assertTrue(updatedTaskView.completed);
    }

    @Test
    public void testTaskListingWithFiltersAndSorting() {
        api.create("Task 6", 3, "2023-09-05", "Work", "Urgent", "High");
        api.create("Task 7", 4, "2023-09-05", "Home");
        api.create("Task 8", 4, "2023-09-06", "Work", "Medium");
        api.create("Task 9", 3, "2023-09-05", "Work", "Urgent", "High");

        List<Main.TaskView> tasks = api.list(
                null, 
                3, 
                4, 
                null, 
                null, 
                "2023-09-05", 
                null
        );

        assertNotNull(tasks);
        assertFalse(tasks.isEmpty());
        assertEquals(3, tasks.size());

        List<String> summarizedTasks = tasks.stream()
                                           .map(Main.TaskView::toSummary)
                                           .collect(Collectors.toList());

        List<String> expected = new ArrayList<>();
        expected.add("3|task 6|3|2023-09-05|false|high,work,urgent");
        expected.add("9|task 9|3|2023-09-05|false|high,work,urgent");
        expected.add("2|task 7|4|2023-09-05|false|home");

        Collections.sort(expected);
        Collections.sort(summarizedTasks);

        assertEquals(expected, summarizedTasks);
    }

    @Test
    public void testTaskListingWithDynamicSorterSpecification() {
        api.create("Task 6", 3, "2023-09-05", "Work", "Urgent", "High");
        api.create("Task 7", 4, "2023-09-05", "Home");
        api.create("Task 8", 4, "2023-09-06", "Work", "Medium");
        api.create("Task 9", 3, "2023-09-05", "Work", "Urgent", "High");

        List<Main.TaskView> tasks = api.list(
                null, 
                null, 
                null, 
                null, 
                null, 
                null, 
                "-due,-priority,id"
        );

        assertNotNull(tasks);
        assertFalse(tasks.isEmpty());
        assertEquals(4, tasks.size());

        List<String> summarizedTasks = tasks.stream()
                                           .map(Main.TaskView::toSummary)
                                           .collect(Collectors.toList());

        List<String> expected = new ArrayList<>();
        expected.add("9|task 9|3|2023-09-05|false|high,work,urgent");
        expected.add("3|task 6|3|2023-09-05|false|high,work,urgent");
        expected.add("2|task 7|4|2023-09-05|false|home");
        expected.add("4|task 8|4|2023-09-06|false|work,medium");

        Collections.sort(expected);
        Collections.sort(summarizedTasks);

        assertEquals(expected, summarizedTasks);
    }

    @Test
    public void testTaskSummarization() {
        api.create("Task 6", 3, "2023-09-05", "Work", "Urgent", "High");
        api.create("Task 7", 4, "2023-09-05", "Home");
        List<Main.TaskView> tasks = api.list(
                null, 
                null, 
                null, 
                null, 
                null, 
                null, 
                null
        );

        assertNotNull(tasks);
        assertFalse(tasks.isEmpty());
        assertEquals(2, tasks.size());

        String summary = api.summarize(tasks);
        assertNotNull(summary);

        List<String> summarizedTasks = List.of(summary.split("\\R"));
        List<String> expected = new ArrayList<>();
        expected.add("1|task 6|3|2023-09-05|false|high,work,urgent");
        expected.add("2|task 7|4|2023-09-05|false|home");

        Collections.sort(expected);
        Collections.sort(summarizedTasks);

        assertEquals(expected, summarizedTasks);
    }

    @Test
    public void testValidationFailures() {
        IllegalArgumentException exception;

        exception = assertThrows(
                IllegalArgumentException.class, 
                () -> api.create("", 3, "2023-09-05", "Work")
        );
        assertEquals("Task title cannot be null or blank", exception.getMessage());

        exception = assertThrows(
                IllegalArgumentException.class, 
                () -> api.create("Task 6", 0, "2023-09-05", "Work")
        );
        assertEquals("Task priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(
                IllegalArgumentException.class, 
                () -> api.create("Task 6", 6, "2023-09-05", "Work")
        );
        assertEquals("Task priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(
                IllegalArgumentException.class, 
                () -> api.create("Task 6", 3, "Invalid-Date-Format", "Work")
        );
        assertEquals("Task due date must be in ISO format (yyyy-MM-dd)", exception.getMessage());
    }

    private Main.TaskView findTaskViewById(int id) {
        List<Main.TaskView> tasks = api.list(
                null, 
                null, 
                null, 
                null, 
                null, 
                null, 
                null
        );
        
        for (Main.TaskView taskView : tasks) {
            if (taskView.id == id) {
                return taskView;
            }
        }
        return null;
    }
}