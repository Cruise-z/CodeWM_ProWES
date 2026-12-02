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
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testTaskCreationAndRetrieval() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        assertNotNull(tasks);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        Main.TaskView taskB = tasks.get(1);

        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertFalse(taskA.completed);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("home,work,urgent", taskA.tagsCsv);

        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertFalse(taskB.completed);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testTaskEditing() {
        int id = api.create("Task X", 4, "2023-06-05", "Personal");

        List<Main.TaskView> tasksBefore = api.list(false, null, null, null, null, null, null);

        assertNotNull(tasksBefore);
        assertEquals(1, tasksBefore.size());

        Main.TaskView initialTask = tasksBefore.get(0);

        assertEquals(1, initialTask.id);
        assertEquals("Task X", initialTask.title);
        assertFalse(initialTask.completed);
        assertEquals(4, initialTask.priority);
        assertEquals("2023-06-05", initialTask.dueIso);
        assertEquals("personal", initialTask.tagsCsv);

        api.edit(initialTask.id, "Updated Task", 3, "2023-06-06", "UpdatedTag");

        List<Main.TaskView> tasksAfter = api.list(false, null, null, null, null, null, null);

        assertNotNull(tasksAfter);
        assertEquals(1, tasksAfter.size());

        Main.TaskView updatedTask = tasksAfter.get(0);

        assertEquals(1, updatedTask.id);
        assertEquals("Updated Task", updatedTask.title);
        assertFalse(updatedTask.completed);
        assertEquals(3, updatedTask.priority);
        assertEquals("2023-06-06", updatedTask.dueIso);
        assertEquals("updatedtag", updatedTask.tagsCsv);
    }

    @Test
    public void testTaskDeletion() {
        int id = api.create("Task Z", 3, "2023-09-09", "Travel");
        List<Main.TaskView> tasksBefore = api.list(false, null, null, null, null, null, null);

        assertNotNull(tasksBefore);
        assertEquals(1, tasksBefore.size());

        Main.TaskView initialTask = tasksBefore.get(0);

        assertNotNull(initialTask.id);
        assertNotNull(initialTask.title);
        assertFalse(initialTask.completed);
        assertNotNull(initialTask.priority);
        assertNotNull(initialTask.dueIso);
        assertNotNull(initialTask.tagsCsv);

        api.delete(initialTask.id);
        List<Main.TaskView> tasksAfter = api.list(false, null, null, null, null, null, null);

        assertNotNull(tasksAfter);
        assertEquals(0, tasksAfter.size());
    }

    @Test
    public void testTaskCompletion() {
        int id = api.create("Task Completed", 3, "2023-05-05", "School");

        List<Main.TaskView> tasksBefore = api.list(false, null, null, null, null, null, null);

        assertNotNull(tasksBefore);
        assertEquals(1, tasksBefore.size());

        Main.TaskView initialTask = tasksBefore.get(0);

        assertNotNull(initialTask.id);
        assertNotNull(initialTask.title);
        assertFalse(initialTask.completed);
        assertNotNull(initialTask.priority);
        assertNotNull(initialTask.dueIso);
        assertNotNull(initialTask.tagsCsv);

        api.setCompleted(initialTask.id, true);
        List<Main.TaskView> tasksNotCompleted = api.list(false, null, null, null, null, null, null);

        assertNotNull(tasksNotCompleted);
        assertEquals(0, tasksNotCompleted.size());

        List<Main.TaskView> tasksCompleted = api.list(true, null, null, null, null, null, null);

        assertNotNull(tasksCompleted);
        assertEquals(1, tasksCompleted.size());

        Main.TaskView completedTask = tasksCompleted.get(0);

        assertNotNull(completedTask.id);
        assertNotNull(completedTask.title);
        assertTrue(completedTask.completed);
        assertNotNull(completedTask.priority);
        assertNotNull(completedTask.dueIso);
        assertNotNull(completedTask.tagsCsv);
    }

    @Test
    public void testTaskListingWithFiltersAndSorting() {
        api.create("Task A", 3, "2023-06-06", "Work", "Urgent", "Project");
        api.create("Task B", 4, "2023-06-05", "Home");
        api.create("Task C", 3, "2023-06-05", "Work", "Project");
        api.create("Task D", 3, null, "Personal");

        List<Main.TaskView> filteredTasks = api.list(
            false,
            3,
            3,
            "work",
            "2023-06-06",
            "2023-06-05",
            null
        );

        assertNotNull(filteredTasks);
        assertEquals(1, filteredTasks.size());

        Main.TaskView taskA = filteredTasks.get(0);

        assertNotNull(taskA.id);
        assertNotNull(taskA.title);
        assertFalse(taskA.completed);
        assertNotNull(taskA.priority);
        assertNotNull(taskA.dueIso);
        assertNotNull(taskA.tagsCsv);

        List<Main.TaskView> allTasks = api.list(
            null,
            null,
            null,
            null,
            null,
            null,
            "dueIso, priority, id"
        );

        assertNotNull(allTasks);
        assertEquals(4, allTasks.size());

        Main.TaskView earliestTask = allTasks.get(0);

        assertNotNull(earliestTask.id);
        assertNotNull(earliestTask.title);
        assertFalse(earliestTask.completed);
        assertNotNull(earliestTask.priority);
        assertNotNull(earliestTask.dueIso);
        assertNotNull(earliestTask.tagsCsv);

        Main.TaskView latestTask = allTasks.get(3);

        assertNotNull(latestTask.id);
        assertNotNull(latestTask.title);
        assertFalse(latestTask.completed);
        assertNotNull(latestTask.priority);
        assertNull(latestTask.dueIso);
        assertNotNull(latestTask.tagsCsv);
    }

    @Test
    public void testTaskSummarization() {
        int id1 = api.create("Task Summary A", 3, "2023-06-06", "Work", "Urgent", "Project");
        int id2 = api.create("Task Summary B", 4, "2023-06-05", "Home");
        api.create("Task Summary C", 3, null, "Personal");

        List<Main.TaskView> tasks = api.list(
            false,
            null,
            null,
            null,
            null,
            null,
            null
        );

        assertNotNull(tasks);
        assertEquals(3, tasks.size());

        String summary = api.summarize(tasks);
        String expectedSummary = String.join(
            "\n",
            "1|Task Summary B|4|2023-06-05|false|home",
            "2|Task Summary A|3|2023-06-06|false|project,work,urgent",
            "3|Task Summary C|3||false|personal"
        );

        assertNotNull(summary);
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationRules() {
        Exception ex1 = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("", 3, "2023-06-06", "Work")
        );
        assertNotNull(ex1);
        assertEquals("Task title cannot be null or blank", ex1.getMessage());

        Exception ex2 = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("Task X", 0, "2023-06-06", "Work")
        );
        assertNotNull(ex2);
        assertEquals("Task priority must be between 1 and 5", ex2.getMessage());

        Exception ex3 = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("Task X", 6, "2023-06-06", "Work")
        );
        assertNotNull(ex3);
        assertEquals("Task priority must be between 1 and 5", ex3.getMessage());

        Exception ex4 = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("Task X", 3, "Invalid-06-06", "Work")
        );
        assertNotNull(ex4);
        assertEquals("Task due date must be in ISO format (yyyy-MM-dd)", ex4.getMessage());

        Exception ex5 = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("Task X", 3, "", "Work")
        );
        assertNotNull(ex5);
        assertEquals("Task due date must be in ISO format (yyyy-MM-dd)", ex5.getMessage());

        Exception ex6 = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("Task X", 3, "2023-06-06", "")
        );
        assertNotNull(ex6);

        Exception ex7 = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("Task X", 3, "2023-06-06", null)
        );
        assertNotNull(ex7);

        Exception ex8 = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("Task X", 3, "2023-06-06", "  ", "Invalid")
        );
        assertNotNull(ex8);
        assertEquals("Task due date must be in ISO format (yyyy-MM-dd)", ex8.getMessage());
    }

    @Test
    public void testTagNormalization() {
        int id = api.create("Task Normalized", 3, "2023-06-06", "   WORK   ", "HOME  ", "  Travel  ", "  work  ");
        List<Main.TaskView> tasks = api.list(
            false,
            null,
            null,
            "work",
            null,
            null,
            null
        );

        assertNotNull(tasks);
        assertEquals(1, tasks.size());

        Main.TaskView normalizedTask = tasks.get(0);

        assertNotNull(normalizedTask.id);
        assertNotNull(normalizedTask.title);
        assertFalse(normalizedTask.completed);
        assertNotNull(normalizedTask.priority);
        assertNotNull(normalizedTask.dueIso);
        assertNotNull(normalizedTask.tagsCsv);

        List<String> sortedTags = new ArrayList<>();
        Collections.addAll(sortedTags, normalizedTask.tagsCsv.split(","));

        sortedTags.sort(Comparator.comparing(a -> a));

        List<String> expectedTags = List.of(
            "home",
            "travel",
            "work"
        );

        assertNotNull(sortedTags);
        assertEquals(expectedTags, sortedTags);
    }

    @Test
    public void testEmptyStore() {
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
        assertEquals(0, tasks.size());

        String summary = api.summarize(tasks);
        assertNotNull(summary);
        assertEquals("", summary);
    }
}