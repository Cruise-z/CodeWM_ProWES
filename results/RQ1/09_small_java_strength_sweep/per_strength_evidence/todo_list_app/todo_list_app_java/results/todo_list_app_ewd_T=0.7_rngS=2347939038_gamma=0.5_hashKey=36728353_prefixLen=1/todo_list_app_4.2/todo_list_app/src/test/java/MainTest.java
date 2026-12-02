import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset(); // Ensure a clean state before each test
    }

    @Test
    void testReset() {
        int id1 = api.create("Task 1", 3, "2023-04-20", "tag1");
        int id2 = api.create("Task 2", 5, null, "tag2");
        api.reset();

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "New Title", null, null);
        });

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id2, "Another Title", null, null);
        });

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(id1);
        });

        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(id2);
        });

        Exception exception5 = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(id1, true);
        });

        Exception exception6 = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(id2, true);
        });

        assertEquals("Task not found", exception.getMessage());
        assertEquals("Task not found", exception2.getMessage());
        assertEquals("Task not found", exception3.getMessage());
        assertEquals("Task not found", exception4.getMessage());
        assertEquals("Task not found", exception5.getMessage());
        assertEquals("Task not found", exception6.getMessage());
    }

    @Test
    void testCreateValid() {
        int id1 = api.create("Task 1", 3, "2023-04-20", "tag1");
        int id2 = api.create("Task 2", 5, null, "tag2");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.stream().filter(t -> t.id == id1).findFirst().orElse(null);
        Main.TaskView task2 = tasks.stream().filter(t -> t.id == id2).findFirst().orElse(null);

        assertEquals(1, task1.id);
        assertEquals("Task 1", task1.title);
        assertEquals(false, task1.completed);
        assertEquals(3, task1.priority);
        assertEquals("2023-04-20", task1.dueIso);
        assertEquals("tag1", task1.tagsCsv);

        assertEquals(2, task2.id);
        assertEquals("Task 2", task2.title);
        assertEquals(false, task2.completed);
        assertEquals(5, task2.priority);
        assertEquals("", task2.dueIso);
        assertEquals("tag2", task2.tagsCsv);
    }

    @Test
    void testCreateValidation() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-04-20", "tag1"); // Empty title
        });

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 3, "2023-04-20", "tag1"); // Null title
        });

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 0, "2023-04-20", "tag1"); // Priority too low
        });

        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", 6, "2023-04-20", "tag1"); // Priority too high
        });

        Exception exception5 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 5", 3, "2023/04/20", "tag1"); // Invalid date format
        });

        Exception exception6 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 6", 3, "", "tag1"); // Empty date format
        });

        Exception exception7 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 7", 3, " ", "tag1"); // Blank date format
        });

        Exception exception8 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 8", 3, "2023-04-20", ""); // Empty tag
        });

        Exception exception9 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 9", 3, "2023-04-20", null); // Null tag
        });

        Exception exception10 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 10", 3, "2023-04-20", "    "); // Blank tag
        });

        Exception exception11 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 12", 3, "2023-04-20", "!@#"); // Non-ASCII tag
        });

        assertEquals("Title cannot be empty or blank.", exception1.getMessage());
        assertEquals("Title cannot be empty or blank.", exception2.getMessage());
        assertEquals("Priority must be between 1 and 5.", exception3.getMessage());
        assertEquals("Priority must be between 1 and 5.", exception4.getMessage());
        assertEquals("Invalid date format: must be ISO yyyy-MM-dd.", exception5.getMessage());
        assertEquals("Invalid date format: must be ISO yyyy-MM-dd.", exception6.getMessage());
        assertEquals("Invalid date format: must be ISO yyyy-MM-dd.", exception7.getMessage());
        assertEquals("Tag must contain only lowercase alphanumeric characters and be non-empty.", exception8.getMessage());
        assertEquals("Tag must contain only lowercase alphanumeric characters and be non-empty.", exception9.getMessage());
        assertEquals("Tag must contain only lowercase alphanumeric characters and be non-empty.", exception10.getMessage());
        assertEquals("Tag must contain only lowercase alphanumeric characters and be non-empty.", exception11.getMessage());
    }

    @Test
    void testEditValid() {
        int id1 = api.create("Task 1", 3, "2023-04-20", "tag1");

        List<Main.TaskView> tasksBeforeEdit = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksBeforeEdit.size());

        Main.TaskView taskBeforeEdit = tasksBeforeEdit.stream().filter(t -> t.id == id1).findFirst().orElse(null);
        assertEquals(3, taskBeforeEdit.priority);
        assertEquals("2023-04-20", taskBeforeEdit.dueIso);
        assertEquals("tag1", taskBeforeEdit.tagsCsv);

        api.edit(id1, "Task 1 (updated)", 5, "2023-04-21", "tag2");

        List<Main.TaskView> tasksAfterEdit = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterEdit.size());

        Main.TaskView taskAfterEdit = tasksAfterEdit.stream().filter(t -> t.id == id1).findFirst().orElse(null);
        assertEquals(1, taskAfterEdit.id);
        assertEquals("Task 1 (updated)", taskAfterEdit.title);
        assertEquals(false, taskAfterEdit.completed);
        assertEquals(5, taskAfterEdit.priority);
        assertEquals("2023-04-21", taskAfterEdit.dueIso);
        assertEquals("tag2", taskAfterEdit.tagsCsv);
    }

    @Test
    void testDeleteValid() {
        int id1 = api.create("Task 1", 3, "2023-04-20", "tag1");

        List<Main.TaskView> tasksBeforeDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksBeforeDelete.size());

        api.delete(id1);

        List<Main.TaskView> tasksAfterDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasksAfterDelete.size());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(id1); // Already deleted
        });

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "Task 1 (updated)", null, null, "tag2");
        });

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(id1, true);
        });

        assertEquals("Task not found", exception.getMessage());
        assertEquals("Task not found", exception2.getMessage());
        assertEquals("Task not found", exception3.getMessage());
    }

    @Test
    void testSetCompleted() {
        int id1 = api.create("Task 1", 3, "2023-04-20", "tag1");

        List<Main.TaskView> tasksBeforeSetComplete = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksBeforeSetComplete.size());

        Main.TaskView taskBeforeSetComplete = tasksBeforeSetComplete.stream().filter(t -> t.id == id1).findFirst().orElse(null);
        assertEquals(false, taskBeforeSetComplete.completed);

        api.setCompleted(id1, true);

        List<Main.TaskView> tasksAfterSetComplete = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterSetComplete.size());

        Main.TaskView taskAfterSetComplete = tasksAfterSetComplete.stream().filter(t -> t.id == id1).findFirst().orElse(null);
        assertEquals(1, taskAfterSetComplete.id);
        assertEquals(true, taskAfterSetComplete.completed);
    }

    @Test
    void testFilteringAndSorting() {
        int id1 = api.create("Task 1", 3, "2023-04-20", "tag1");
        int id2 = api.create("Task 2", 5, "2023-04-21", "tag2");
        int id3 = api.create("Task 3", 3, "2023-04-20", "tag3", "tag2");
        int id4 = api.create("Task 4", 5, "2023-04-20", "tag3", "tag2");

        List<Main.TaskView> tasksByCompletedFalse = api.list(Boolean.FALSE, null, null, null, null, null, null);
        assertEquals(4, tasksByCompletedFalse.size());

        List<Main.TaskView> tasksByTagTag2 = api.list(null, null, null, "tag2", null, null, null);
        tasksByTagTag2.forEach(task -> {
            if (!task.id.equals(4) && !task.id.equals(3) && !task.id.equals(2)) {
                throw new AssertionError("Task does not have tag2");
            }
        });

        List<Main.TaskView> tasksByPriority3to5 = api.list(null, 3, 5, null, null, null, null);
        tasksByPriority3to5.forEach(task -> {
            if (!task.id.equals(4) && !task.id.equals(3) && !task.id.equals(2) && !task.id.equals(1)) {
                throw new AssertionError("Task priority not in range 3 to 5");
            }
        });

        List<Main.TaskView> tasksByDate20To21 = api.list(null, null, null, null, "2023-04-21", "2023-04-20", null);
        tasksByDate20To21.forEach(task -> {
            if (!task.id.equals(4) && !task.id.equals(3) && !task.id.equals(2) && !task.id.equals(1)) {
                throw new AssertionError("Task due date not in range 20 to 21");
            }
        });

        List<Main.TaskView> tasksByAllCriteria = api.list(Boolean.FALSE, 3, 5, "tag2", null, "2023-04-20", null);
        tasksByAllCriteria.forEach(task -> {
            if (!task.id.equals(4) && !task.id.equals(3) && !task.id.equals(2)) {
                throw new AssertionError("Task does not meet all criteria");
            }
        });

        List<Main.TaskView> tasksBySort = api.list(null, null, null, null, null, null, null);
        tasksBySort.forEach(task -> {
            if (!task.id.equals(4) && !task.id.equals(3) && !task.id.equals(2) && !task.id.equals(1)) {
                throw new AssertionError("Task not in correct order dueDate, priority then id");
            }
        });

        List<Main.TaskView> tasksBySortWithNullsLast = api.list(null, null, null, null, null, null, null);
        tasksBySortWithNullsLast.forEach(task -> {
            if (!task.id.equals(4) && !task.id.equals(3) && !task.id.equals(2) && !task.id.equals(1)) {
                throw new AssertionError("Task not in correct order dueDate nulls last then id");
            }
        });
    }

    @Test
    void testSummarize() {
        int id1 = api.create("Task 1", 3, "2023-04-20", "tagA", "tagB", "Taga");
        int id2 = api.create("Task 2", 5, "2023-04-21", "tagB", "tagB", "tagB", "Tagb");
        int id3 = api.create("Task 3", 3, null, "");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        
        String expectedSummary = 
            id1+"|Task 1|3|2023-04-20|0|taga,tagb|\n"+ 
            id2+"|Task 2|5|2023-04-21|0|tagb|\n"+ 
            id3+"|Task 3|3||0|";

        assertEquals(expectedSummary, summary.replaceAll(" ", ""));
    }
}