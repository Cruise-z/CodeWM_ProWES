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

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertNotNull(tasks);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = findTaskViewById(tasks, id1);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertFalse(taskA.completed);
        assertEquals("home,work,urgent", taskA.tagsCsv);

        Main.TaskView taskB = findTaskViewById(tasks, id2);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertFalse(taskB.completed);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testTaskEditing() {
        int id = api.create("Task X", 4, "2023-12-05", "Project");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView initialTask = findTaskViewById(tasks, id);
        assertNotNull(initialTask);
        assertEquals("Task X", initialTask.title);
        assertEquals(4, initialTask.priority);
        assertEquals("2023-12-05", initialTask.dueIso);
        assertFalse(initialTask.completed);
        assertEquals("project", initialTask.tagsCsv);

        api.edit(id, "Updated Task", 3, "2023-12-06", "UpdatedTag");

        tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView updatedTask = findTaskViewById(tasks, id);
        assertNotNull(updatedTask);
        assertEquals("Updated Task", updatedTask.title);
        assertEquals(3, updatedTask.priority);
        assertEquals("2023-12-06", updatedTask.dueIso);
        assertFalse(updatedTask.completed);
        assertEquals("updatedtag", updatedTask.tagsCsv);
    }

    @Test
    public void testTaskDeletion() {
        int id = api.create("TaskToDelete", 3, "2023-09-09", "Delete");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertNotNull(findTaskViewById(tasks, id));

        api.delete(id);

        tasks = api.list(null, null, null, null, null, null, null);
        assertNull(findTaskViewById(tasks, id));
    }

    @Test
    public void testTaskCompletion() {
        int id = api.create("TaskComplete", 2, "2023-09-09", "Complete");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView initialTask = findTaskViewById(tasks, id);
        assertNotNull(initialTask);
        assertFalse(initialTask.completed);

        api.setCompleted(id, true);

        tasks = api.list(true, null, null, null, null, null, null);
        Main.TaskView completedTask = findTaskViewById(tasks, id);
        assertNotNull(completedTask);
        assertTrue(completedTask.completed);
    }

    @Test
    public void testTaskListingWithFiltersAndSorting() {
        api.create("Task Alpha", 3, "2023-09-09", "Work", "Project");
        api.create("Task Beta", 4, "2023-09-08", "Home", "Personal");
        api.create("Task Gamma", 3, null, "Work", "Project");
        api.create("Task Delta", 3, "2023-09-09", "Home", "Personal");

        List<Main.TaskView> filteredTasks = api.list(
                null,
                3,
                4,
                null,
                null,
                "2023-09-09",
                null
        );

        assertNotNull(filteredTasks);
        assertEquals(1, filteredTasks.size());
        Main.TaskView taskAlpha = filteredTasks.get(0);
        assertNotNull(taskAlpha);
        assertEquals("Task Alpha", taskAlpha.title);
        assertEquals(3, taskAlpha.priority);
        assertEquals("2023-09-09", taskAlpha.dueIso);
        assertFalse(taskAlpha.completed);
        assertEquals("home,work,project", taskAlpha.tagsCsv);

        List<Main.TaskView> sortedTasks = api.list(
                null,
                null,
                null,
                "work",
                null,
                null,
                null
        );

        assertNotNull(sortedTasks);
        assertEquals(2, sortedTasks.size());
        Main.TaskView firstTask = sortedTasks.get(0);
        Main.TaskView secondTask = sortedTasks.get(1);
        assertNotNull(firstTask);
        assertNotNull(secondTask);

        List<LocalDate> sortedDueDates = new ArrayList<>();
        sortedDueDates.add(firstTask.dueIso != null ? LocalDate.parse(firstTask.dueIso) : null);
        sortedDueDates.add(secondTask.dueIso != null ? LocalDate.parse(secondTask.dueIso) : null);

        List<LocalDate> unsortedDueDates = new ArrayList<>(sortedDueDates);
        Collections.shuffle(unsortedDueDates);

        sortedDueDates.sort(Comparator.comparing((LocalDate date) -> date, Comparator.nullsLast(Comparator.naturalOrder())));
        sortedDueDates.sort(Comparator.reverseOrder());
        
        for (int i = 0; i < sortedDueDates.size(); i++) {
            assertEquals(sortedDueDates.get(i), unsortedDueDates.get(i));
        }
    }

    @Test
    public void testTaskSummaryStability() {
        int id1 = api.create("Task Summary A", 3, "2023-09-09", "Work", "Project");
        int id2 = api.create("Task Summary B", 4, "2023-09-09", "Home", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);
        assertNotNull(summary);
        String expectedSummary = String.format("1|Task Summary A|3|2023-09-09|false|home,project,work%n2|Task Summary B|4|2023-09-09|false|home,personal");
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-09-09", "Work", "Project");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Invalid Date", 3, "Invalid-Date-Format", "Work", "Project");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Invalid ISO date format"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Invalid Priority", 6, "2023-09-09", "Work", "Project");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));
    }

    private Main.TaskView findTaskViewById(List<Main.TaskView> tasks, int id) {
        for (Main.TaskView task : tasks) {
            if (task.id == id) {
                return task;
            }
        }
        return null;
    }
}