import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        this.api = main.new API();
        this.api.reset();
    }

    @Test
    public void testBasicCRUDOperations() {
        int id1 = api.create("Task 1", 3, "2023-01-01", "work");
        int id2 = api.create("Task 2", 4, "2023-02-02", "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView taskView1 = findTaskViewById(tasks, id1);
        assertNotNull(taskView1);
        assertEquals("Task 1", taskView1.title);
        assertEquals(3, taskView1.priority);
        assertEquals("2023-01-01", taskView1.dueIso);
        assertFalse(taskView1.completed);
        assertEquals("work", taskView1.tagsCsv);

        Main.TaskView taskView2 = findTaskViewById(tasks, id2);
        assertNotNull(taskView2);
        assertEquals("Task 2", taskView2.title);
        assertEquals(4, taskView2.priority);
        assertEquals("2023-02-02", taskView2.dueIso);
        assertFalse(taskView2.completed);
        assertEquals("home", taskView2.tagsCsv);

        api.edit(id1, "Updated Task 1", 5, "2023-02-02", "updated-tag");
        tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView updatedTaskView1 = findTaskViewById(tasks, id1);
        assertNotNull(updatedTaskView1);
        assertEquals("Updated Task 1", updatedTaskView1.title);
        assertEquals(5, updatedTaskView1.priority);
        assertEquals("2023-02-02", updatedTaskView1.dueIso);
        assertFalse(updatedTaskView1.completed);
        assertEquals("updated-tag", updatedTaskView1.tagsCsv);

        api.delete(id1);
        tasks = api.list(null, null, null, null, null, null, null);

        assertNull(findTaskViewById(tasks, id1));

        assertNotNull(findTaskViewById(tasks, id2));
    }

    @Test
    public void testTaskCompletion() {
        int id1 = api.create("Task 1", 3, "2023-01-01", "work");
        int id2 = api.create("Task 2", 4, "2023-02-02", "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView taskView1 = findTaskViewById(tasks, id1);
        assertNotNull(taskView1);
        assertFalse(taskView1.completed);

        Main.TaskView taskView2 = findTaskViewById(tasks, id2);
        assertNotNull(taskView2);
        assertFalse(taskView2.completed);

        api.setCompleted(id1, true);
        tasks = api.list(true, null, null, null, null, null, null);

        Main.TaskView completedTaskView1 = findTaskViewById(tasks, id1);
        assertNotNull(completedTaskView1);
        assertTrue(completedTaskView1.completed);

        tasks = api.list(false, null, null, null, null, null, null);

        assertNull(findTaskViewById(tasks, id1));

        assertNotNull(findTaskViewById(tasks, id2));
    }

    @Test
    public void testTaskFiltering() {
        int id1 = api.create("Task 1", 3, "2023-01-01", "work");
        int id2 = api.create("Task 2", 4, "2023-02-02", "home");
        int id3 = api.create("Task 3", 3, "2023-02-02", "work");

        List<Main.TaskView> tasksByCompleted = api.list(false, 3, 4, null, "2023-02-02", "2023-02-02", null);

        assertEquals(1, tasksByCompleted.size());
        Main.TaskView taskView = tasksByCompleted.get(0);
        assertEquals(id2, taskView.id);
        assertEquals(4, taskView.priority);
        assertEquals("2023-02-02", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("home", taskView.tagsCsv);

        List<Main.TaskView> tasksByTag = api.list(null, 3, 4, "work", null, null, null);

        assertEquals(1, tasksByTag.size());
        Main.TaskView taskViewByTag = tasksByTag.get(0);
        assertEquals(id1, taskViewByTag.id);
        assertEquals(3, taskViewByTag.priority);
        assertEquals("2023-01-01", taskViewByTag.dueIso);
        assertFalse(taskViewByTag.completed);
        assertEquals("work", taskViewByTag.tagsCsv);

        List<Main.TaskView> tasksByDueBounds = api.list(null, 3, 4, null, "2023-02-02", "2023-02-02", null);

        assertEquals(1, tasksByDueBounds.size());
        Main.TaskView taskViewByDueBounds = tasksByDueBounds.get(0);
        assertEquals(id2, taskViewByDueBounds.id);
        assertEquals(4, taskViewByDueBounds.priority);
        assertEquals("2023-02-02", taskViewByDueBounds.dueIso);
        assertFalse(taskViewByDueBounds.completed);
        assertEquals("home", taskViewByDueBounds.tagsCsv);
    }

    @Test
    public void testTaskSorting() {
        int id1 = api.create("Task 3", 3, "2023-02-02", "work");
        int id2 = api.create("Task 2", 4, "2023-02-02", "home");
        int id3 = api.create("Task 4", 3, "2023-02-02", "work");
        int id4 = api.create("Task 1", 4, null, "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        List<LocalDate> expectedDueDates = List.of(
                null,
                LocalDate.parse("2023-02-02"),
                LocalDate.parse("2023-02-02"),
                LocalDate.parse("2023-02-02")
        );
        List<Integer> expectedIds = List.of(id4, id2, id1, id3);

        for (int i = 0; i < expectedIds.size(); i++) {
            assertEquals(expectedIds.get(i), tasks.get(i).id);
            assertEquals(expectedDueDates.get(i), tasks.get(i).dueIso == null ? null : LocalDate.parse(tasks.get(i).dueIso));
        }

        List<Main.TaskView> tasksByCustomSorter = api.list(null, 3, 4, null, null, null, "custom");
        for (int i = 0; i < expectedIds.size(); i++) {
            assertEquals(expectedIds.get(i), tasksByCustomSorter.get(i).id);
            assertEquals(expectedDueDates.get(i), tasksByCustomSorter.get(i).dueIso == null ? null : LocalDate.parse(tasksByCustomSorter.get(i).dueIso));
        }
    }

    @Test
    public void testTaskSummarization() {
        int id1 = api.create("Task 1", 3, "2023-01-01", "work");
        int id2 = api.create("Task 2", 4, "2023-02-02", "home");
        int id3 = api.create("Task 3", 3, "2023-02-02", "work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        List<String> expectedSummaryLines = List.of(
                id1 + "|Task 1|3|2023-01-01|false|work",
                id2 + "|Task 2|4|2023-02-02|false|home",
                id3 + "|Task 3|3|2023-02-02|false|work"
        );

        Collections.sort(tasks, Main.Sorters.defaultComparator());
        StringBuilder summaryBuilder = new StringBuilder();
        for (Main.TaskView task : tasks) {
            summaryBuilder.append(api.summarize(Collections.singletonList(task)));
            summaryBuilder.append("\n");
        }

        String summary = summaryBuilder.toString().trim();
        List<String> actualSummaryLines = List.of(summary.split("\\n"));

        assertEquals(expectedSummaryLines, actualSummaryLines);

        List<Main.TaskView> filteredTasks = api.list(true, null, null, null, null, null, null);

        String emptySummary = api.summarize(filteredTasks);

        assertTrue(emptySummary.isEmpty());
    }

    @Test
    public void testValidationRules() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-02-02", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", 6, "2023-02-02", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format, expected iso format yyyy-MM-dd", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", 3, "", "work");
        });
        assertNull(exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", null, "2023-02-02", "");
        });
        assertNull(exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", null, "", "");
        });
        assertNull(exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", null, "", null);
        });
        assertNull(exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", null, "", "    ");
        });
        assertNull(exception.getMessage());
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