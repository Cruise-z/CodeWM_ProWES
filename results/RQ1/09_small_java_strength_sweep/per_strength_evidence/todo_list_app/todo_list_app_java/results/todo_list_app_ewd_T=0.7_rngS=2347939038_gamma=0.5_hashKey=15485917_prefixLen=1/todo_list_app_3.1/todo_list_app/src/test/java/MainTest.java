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
        api = main.new API();
        api.reset();
    }

    @Test
    public void testMainInitialization() {
        Main main = new Main();
        assertNotNull(main);
    }

    @Test
    public void testTaskCreationAndRetrieval() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        Main.TaskView taskB = tasks.get(1);

        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertFalse(taskA.completed);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("urgent,work", taskA.tagsCsv);

        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertFalse(taskB.completed);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testTaskEditing() {
        int id = api.create("Task C", 2, "2023-12-01", "Personal", "Fun");

        List<Main.TaskView> tasksBeforeEdit = api.list(null, null, null, null, null, null, null);
        Main.TaskView taskBeforeEdit = tasksBeforeEdit.get(0);

        assertEquals(1, taskBeforeEdit.id);
        assertEquals("Task C", taskBeforeEdit.title);
        assertFalse(taskBeforeEdit.completed);
        assertEquals(2, taskBeforeEdit.priority);
        assertEquals("2023-12-01", taskBeforeEdit.dueIso);
        assertEquals("fun,personal", taskBeforeEdit.tagsCsv);

        api.edit(id, "Updated Task C", 4, "2023-12-02", "Updated Tag1", "Updated Tag2");

        List<Main.TaskView> tasksAfterEdit = api.list(null, null, null, null, null, null, null);
        Main.TaskView taskAfterEdit = tasksAfterEdit.get(0);

        assertEquals(1, taskAfterEdit.id);
        assertEquals("Updated Task C", taskAfterEdit.title);
        assertFalse(taskAfterEdit.completed);
        assertEquals(4, taskAfterEdit.priority);
        assertEquals("2023-12-02", taskAfterEdit.dueIso);
        assertEquals("updated tag1,updated tag2", taskAfterEdit.tagsCsv);
    }

    @Test
    public void testTaskDeletion() {
        int id1 = api.create("Task X", 1, "2023-12-01");
        int id2 = api.create("Task Y", 5, "2023-12-02");

        List<Main.TaskView> tasksBeforeDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasksBeforeDelete.size());

        api.delete(id1);

        List<Main.TaskView> tasksAfterDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());
        Main.TaskView remainingTask = tasksAfterDelete.get(0);

        assertEquals(2, remainingTask.id);
        assertEquals("Task Y", remainingTask.title);
        assertFalse(remainingTask.completed);
        assertEquals(5, remainingTask.priority);
        assertEquals("2023-12-02", remainingTask.dueIso);
        assertNull(remainingTask.tagsCsv);
    }

    @Test
    public void testTaskCompletion() {
        int id = api.create("Task Z", 3, null);

        List<Main.TaskView> tasksBeforeComplete = api.list(null, null, null, null, null, null, null);
        Main.TaskView taskBeforeComplete = tasksBeforeComplete.get(0);

        assertFalse(taskBeforeComplete.completed);

        api.setCompleted(id, true);

        List<Main.TaskView> tasksAfterComplete = api.list(null, true, null, null, null, null, null);
        Main.TaskView taskAfterComplete = tasksAfterComplete.get(0);

        assertTrue(taskAfterComplete.completed);
    }

    @Test
    public void testTaskListingWithFiltersAndSorting() {
        api.create("Task 1", 3, "2023-12-05", "Work", "Urgent");
        api.create("Task 2", 4, "2023-12-06", "Home");
        api.create("Task 3", 3, "2023-12-05", "Work", "Normal");

        List<Main.TaskView> tasksByDueAndPriority = api.list(
                null, 3, 4, null, "2023-12-06", null, null);

        assertEquals(1, tasksByDueAndPriority.size());
        Main.TaskView filteredTask = tasksByDueAndPriority.get(0);

        assertEquals(1, filteredTask.id);
        assertEquals("Task 1", filteredTask.title);
        assertFalse(filteredTask.completed);
        assertEquals(3, filteredTask.priority);
        assertEquals("2023-12-05", filteredTask.dueIso);
        assertEquals("normal,work", filteredTask.tagsCsv);

        List<Main.TaskView> tasksByTagAndIncomplete = api.list(
                false, null, null, "work", null, null, null);

        assertEquals(2, tasksByTagAndIncomplete.size());
        Collections.sort(tasksByTagAndIncomplete, Comparator.comparingInt(taskView -> taskView.id));

        Main.TaskView firstFilteredTask = tasksByTagAndIncomplete.get(0);
        Main.TaskView secondFilteredTask = tasksByTagAndIncomplete.get(1);

        assertEquals(1, firstFilteredTask.id);
        assertFalse(firstFilteredTask.completed);
        assertEquals(3, firstFilteredTask.priority);
        assertEquals("2023-12-05", firstFilteredTask.dueIso);
        assertEquals("normal,work", firstFilteredTask.tagsCsv);

        assertEquals(3, secondFilteredTask.id);
        assertFalse(secondFilteredTask.completed);
        assertEquals(3, secondFilteredTask.priority);
        assertEquals("2023-12-05", secondFilteredTask.dueIso);
        assertEquals("normal,work", secondFilteredTask.tagsCsv);
    }

    @Test
    public void testTaskListingWithCustomSort() {
        api.create("Task 4", 3, "2023-12-05");
        api.create("Task 5", 4, "2023-12-06");
        api.create("Task 6", 3, "2023-12-05");

        List<Main.TaskView> tasksSorted = api.list(
                null, null, null, null, null, null, "dueIso,priority,id");

        assertEquals(3, tasksSorted.size());
        Collections.sort(tasksSorted, Comparator.comparingInt(taskView -> taskView.id));

        Main.TaskView firstSortedTask = tasksSorted.get(0);
        Main.TaskView secondSortedTask = tasksSorted.get(1);
        Main.TaskView thirdSortedTask = tasksSorted.get(2);

        assertEquals(1, firstSortedTask.id);
        assertFalse(firstSortedTask.completed);
        assertEquals(3, firstSortedTask.priority);
        assertEquals("2023-12-05", firstSortedTask.dueIso);

        assertEquals(3, secondSortedTask.id);
        assertFalse(secondSortedTask.completed);
        assertEquals(3, secondSortedTask.priority);
        assertEquals("2023-12-05", secondSortedTask.dueIso);

        assertEquals(2, thirdSortedTask.id);
        assertFalse(thirdSortedTask.completed);
        assertEquals(4, thirdSortedTask.priority);
        assertEquals("2023-12-06", thirdSortedTask.dueIso);
    }

    @Test
    public void testTaskSummary() {
        api.create("Task 7", 3, "2023-12-05", "Work", "Urgent");
        api.create("Task 8", 4, "2023-12-06", "Home");
        api.create("Task 9", 3, "2023-12-05", "Work", "Normal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);
        List<String> expectedLines = new ArrayList<>();
        expectedLines.add("1|Task 7|3|2023-12-05|false|normal,work");
        expectedLines.add("2|Task 8|4|2023-12-06|false|home");
        expectedLines.add("3|Task 9|3|2023-12-05|false|urgent,work");

        Collections.sort(expectedLines);

        List<String> actualLines = List.of(summary.split("\n"));
        Collections.sort(actualLines);

        assertEquals(expectedLines, actualLines);
    }

    @Test
    public void testValidationErrorsOnCreate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-05");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 10", 0, "2023-12-05");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 10", 6, "2023-12-05");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 10", 3, "invalid-date");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }

    @Test
    public void testValidationErrorsOnEdit() {
        int id = api.create("Task 11", 3, "2023-12-05");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id, "", 3, "2023-12-05");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id, "Task 11", 0, "2023-12-05");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id, "Task 11", 6, "2023-12-05");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id, "Task 11", 3, "invalid-date");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}