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
        int id1 = api.create("Task 1", 3, "2023-09-01", "work");
        int id2 = api.create("Task 2", 4, "2023-09-02", "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        Main.TaskView task2 = tasks.get(1);

        assertEquals(1, task1.id);
        assertEquals("Task 1", task1.title);
        assertEquals(3, task1.priority);
        assertEquals("2023-09-01", task1.dueIso);
        assertFalse(task1.completed);
        assertEquals("work", task1.tagsCsv);

        assertEquals(2, task2.id);
        assertEquals("Task 2", task2.title);
        assertEquals(4, task2.priority);
        assertEquals("2023-09-02", task2.dueIso);
        assertFalse(task2.completed);
        assertEquals("home", task2.tagsCsv);

        api.edit(id1, "Updated Task 1", null, null);

        tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView updatedTask1 = tasks.get(0);

        assertEquals(1, updatedTask1.id);
        assertEquals("Updated Task 1", updatedTask1.title);
        assertEquals(3, updatedTask1.priority);
        assertEquals("2023-09-01", updatedTask1.dueIso);
        assertFalse(updatedTask1.completed);
        assertEquals("work", updatedTask1.tagsCsv);

        api.delete(id1);

        tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());

        Main.TaskView remainingTask = tasks.get(0);

        assertEquals(2, remainingTask.id);
        assertEquals("Task 2", remainingTask.title);
        assertEquals(4, remainingTask.priority);
        assertEquals("2023-09-02", remainingTask.dueIso);
        assertFalse(remainingTask.completed);
        assertEquals("home", remainingTask.tagsCsv);
    }

    @Test
    public void testValidationRules() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("", 3, "2023-09-01", "work")
        );
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("Task 3", 6, "2023-09-01", "work")
        );
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("Task 3", 3, "invalid-date", "work")
        );
        assertEquals("Invalid date format, expected ISO format (yyyy-MM-dd)", exception.getMessage());
    }

    @Test
    public void testFilteringAndSorting() {
        api.create("Task 1", 3, "2023-09-05", "work");
        api.create("Task 2", 4, "2023-09-02", "home");
        api.create("Task 3", 4, "2023-09-02", "work");
        api.create("Task 4", 4, null, "home");
        api.create("Task 5", 3, "2023-09-02", "work");
        api.create("Task 6", 3, "2023-09-02", "home");

        List<Main.TaskView> filteredTasks = api.list(
            false,
            3,
            4,
            "work",
            "2023-09-05",
            "2023-09-02",
            null
        );

        assertEquals(3, filteredTasks.size());

        Main.TaskView task3 = filteredTasks.get(0);
        Main.TaskView task5 = filteredTasks.get(1);
        Main.TaskView task1 = filteredTasks.get(2);

        assertEquals(1, task1.id);
        assertEquals(5, task3.id);
        assertEquals(3, task5.id);
        
        List<Main.TaskView> sortedTasks = api.list(
            null,
            null,
            null,
            null,
            null,
            null,
            null
        );
        
        sortedTasks.sort(Comparator.comparing((Main.TaskView t) -> t.dueIso == null ? LocalDate.MAX : LocalDate.parse(t.dueIso))
                                 .thenComparingInt(t -> -t.priority)
                                 .thenComparingInt(t -> t.id));

        Main.TaskView firstTask = sortedTasks.get(0);

        assertNull(firstTask.dueIso);
        assertEquals(4, firstTask.priority);
        assertEquals(4, firstTask.id);
        
        Main.TaskView secondTask = sortedTasks.get(1);
        
        assertNotNull(secondTask.dueIso);
        assertEquals(4, secondTask.priority);
        assertEquals(2, secondTask.id);
        
        Main.TaskView thirdTask = sortedTasks.get(2);
        
        assertNotNull(thirdTask.dueIso);
        assertEquals(4, thirdTask.priority);
        assertEquals(6, thirdTask.id);
        
        Main.TaskView fourthTask = sortedTasks.get(3);
        
        assertNotNull(fourthTask.dueIso);
        assertEquals(3, fourthTask.priority);
        assertEquals(1, fourthTask.id);
        
        Main.TaskView fifthTask = sortedTasks.get(4);
        
        assertNotNull(fifthTask.dueIso);
        assertEquals(3, fifthTask.priority);
        assertEquals(3, fifthTask.id);
        
        Main.TaskView sixthTask = sortedTasks.get(5);
        
        assertNotNull(sixthTask.dueIso);
        assertEquals(3, sixthTask.priority);
        assertEquals(5, sixthTask.id);
    }
    
    @Test
    public void testDeterministicSummarizer() {
        int id1 = api.create("Task 1", 3, "2023-09-05", "work");
        int id2 = api.create("Task 2", 4, "2023-09-02", "home");
        int id3 = api.create("Task 3", 4, "2023-09-02", "work");
        api.setCompleted(id2, true);
        
        List<Main.TaskView> tasks = api.list(
            null,
            null,
            null,
            null,
            null,
            null,
            null
        );
        
        tasks.sort(Comparator.comparing((Main.TaskView t) -> t.dueIso == null ? LocalDate.MAX : LocalDate.parse(t.dueIso))
                           .thenComparingInt(t -> -t.priority)
                           .thenComparingInt(t -> t.id));
        
        String summary = api.summarize(tasks);
        
        assertEquals(
            "1|Task 1|3|2023-09-05|false|work" + 
            "\n2|Task 2|4|2023-09-02|true|home" + 
            "\n3|Task 3|4|2023-09-02|false|work", 
            summary
        );
    }
    
    @Test
    public void testTagNormalization() {
        int id1 = api.create("Task 1 ", 3, "  2023-09-05", "  work ", "  urgent  ");
        List<Main.TaskView> tasks = api.list(
            null,
            null,
            null,
            "work",
            null,
            null,
            null
        );
        
        Main.TaskView task1 = tasks.get(0);

        assertEquals(1, task1.id);
        assertEquals("Task 1", task1.title);
        assertEquals(3, task1.priority);
        assertEquals("2023-09-05", task1.dueIso);
        assertFalse(task1.completed);
        assertEquals("urgent,work", task1.tagsCsv);
        
        List<Main.TaskView> filteredTasks = api.list(
            null,
            null,
            null,
            "urgent",
            null,
            null,
            null
        );
        
        Main.TaskView normalizedTask = filteredTasks.get(0);

        assertNotNull(normalizedTask);
        assertEquals(1, normalizedTask.id);
        assertEquals("Task 1", normalizedTask.title);
        assertEquals(3, normalizedTask.priority);
        assertEquals("2023-09-05", normalizedTask.dueIso);
        assertFalse(normalizedTask.completed);
        assertEquals("urgent,work", normalizedTask.tagsCsv);
    }
    
    @Test
    public void testEmptyListSummary() {
        List<Main.TaskView> tasks = new ArrayList<>(Collections.emptyList());
        String summary = api.summarize(tasks);
        
        assertTrue(summary.isEmpty());
    }
}