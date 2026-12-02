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
        api = new Main.API();
    }

    @Test
    public void testCreateTaskWithValidInputs() {
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, null, "Home");

        Main.TaskView task1 = getTaskViewById(id1);
        Main.TaskView task2 = getTaskViewById(id2);

        assertNotNull(task1);
        assertNotNull(task2);
        assertEquals(1, task1.id);
        assertEquals(2, task2.id);
        assertEquals("Task 1", task1.title);
        assertEquals(3, task1.priority);
        assertEquals("2023-12-01", task1.dueIso);
        assertTrue(task1.tagsCsv.contains("work"));
        assertTrue(task1.tagsCsv.contains("urgent"));
        assertFalse(task1.completed);
        assertEquals("Task 2", task2.title);
        assertEquals(5, task2.priority);
        assertNull(task2.dueIso);
        assertTrue(task2.tagsCsv.contains("home"));
        assertFalse(task2.completed);
    }

    @Test
    public void testEditTaskWithValidInputs() {
        int id = api.create("Task 3", 4, "2023-12-02", "Personal");

        Main.TaskView initialTask = getTaskViewById(id);
        assertNotNull(initialTask);
        assertEquals("Task 3", initialTask.title);
        assertEquals(4, initialTask.priority);
        assertEquals("2023-12-02", initialTask.dueIso);
        assertFalse(initialTask.completed);
        assertTrue(initialTask.tagsCsv.contains("personal"));

        api.edit(id, "Updated Task 3", 3, "2023-12-03", "Work", "Updated");

        Main.TaskView updatedTask = getTaskViewById(id);
        assertNotNull(updatedTask);
        assertEquals("Updated Task 3", updatedTask.title);
        assertEquals(3, updatedTask.priority);
        assertEquals("2023-12-03", updatedTask.dueIso);
        assertFalse(updatedTask.completed);
        assertTrue(updatedTask.tagsCsv.contains("work"));
        assertTrue(updatedTask.tagsCsv.contains("updated"));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task 4", 3, "2023-12-04", "Travel");
        assertNotNull(getTaskViewById(id));
        api.delete(id);
        assertNull(getTaskViewById(id));
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Task 5", 4, "2023-12-05", "School");
        Main.TaskView initialTask = getTaskViewById(id);
        assertNotNull(initialTask);
        assertFalse(initialTask.completed);

        api.setCompleted(id, true);
        Main.TaskView completedTask = getTaskViewById(id);
        assertNotNull(completedTask);
        assertTrue(completedTask.completed);

        api.setCompleted(id, false);
        Main.TaskView uncompletedTask = getTaskViewById(id);
        assertNotNull(uncompletedTask);
        assertFalse(uncompletedTask.completed);
    }

    @Test
    public void testListTasksFilteredAndSorted() {
        int id1 = api.create("Task A", 3, "2023-12-06", "Work", "Urgent");
        int id2 = api.create("Task B", 5, "2023-12-05", "Home");
        int id3 = api.create("Task C", 4, "2023-12-05", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(
                false,
                3,
                5,
                "work",
                null,
                null,
                null
        );

        assertNotNull(tasks);
        assertEquals(2, tasks.size());

        Main.TaskView firstTask = tasks.get(0);
        Main.TaskView secondTask = tasks.get(1);
        
        assertNotNull(firstTask);
        assertNotNull(secondTask);
        
        assertEquals(id1, secondTask.id);
        assertEquals(1, secondTask.priority);
        
        assertEquals(id3, firstTask.id);
        assertEquals(3, firstTask.priority);
        
        Main.TaskView firstExpected = new Main.TaskView(
                id3,
                "Task C",
                false,
                4,
                "2023-12-05",
                "personal,work");
                
        Main.TaskView secondExpected = new Main.TaskView(
                id1,
                "Task A",
                false,
                3,
                "2023-12-06",
                "urgent,work");
                
        
        assertEquals(firstTask, firstExpected);
        assertEquals(secondTask, secondExpected);
        
        tasks.forEach(task -> {
            assertTrue(task.priority >= 3 && task.priority <= 5, "Priority filter failed");
            assertTrue(task.tagsCsv.toLowerCase().contains("work"), "Tag filter failed");
            assertFalse(task.completed, "Completed status filter failed");
        });
    }

    @Test
    public void testListTasksSortedByDefault() {
        int id1 = api.create("Task X", 3, "2023-12-02", "Work", "Urgent");
        int id2 = api.create("Task Y", 4, "2023-12-02", "Home");
        int id3 = api.create("Task Z", 3, null, "Travel");
        int id4 = api.create("Task W", 4, "2023-12-02", "School");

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
        assertEquals(4, tasks.size());

        Main.TaskView firstTask = tasks.get(0);
        Main.TaskView secondTask = tasks.get(1);
        Main.TaskView thirdTask = tasks.get(2);
        Main.TaskView fourthTask = tasks.get(3);

        assertNotNull(firstTask);
        assertNotNull(secondTask);
        assertNotNull(thirdTask);
        assertNotNull(fourthTask);

        assertNull(firstTask.dueIso);
        assertEquals(1, firstTask.id);
        
        assertNotNull(secondTask.dueIso);
        assertNotNull(thirdTask.dueIso);
        
        assertEquals(LocalDate.parse("2023-12-02").toString(), secondTask.dueIso);
        assertEquals(LocalDate.parse("2023-12-02").toString(), thirdTask.dueIso);
        
        assertNotNull(fourthTask.dueIso);
        
        List<String> sortedTaskTitles = tasks.stream()
                .map(task -> task.title)
                .collect(Collectors.toList());

        List<String> expectedTitles = List.of(
                "Task Z",
                "Task X",
                "Task Y",
                "Task W"
        );
        
        assertEquals(expectedTitles, sortedTaskTitles, "Default sort failed");
    }

    @Test
    public void testSummarizeTasks() {
        int id1 = api.create("Task 6", 3, "2023-12-06", "Work", "Urgent");
        int id2 = api.create("Task 7", 4, "2023-12-05", "Home");
        int id3 = api.create("Task 8", 3, null, "Travel");
        int id4 = api.create("Task 9", 4, "2023-12-05", "School");

        List<Main.TaskView> tasks = List.of(
                new Main.TaskView(id1, "Task 6", false, 3, "2023-12-06", "urgent,work"),
                new Main.TaskView(id2, "Task 7", false, 4, "2023-12-05", "home"),
                new Main.TaskView(id3, "Task 8", false, 3, null, "travel"),
                new Main.TaskView(id4, "Task 9", false, 4, "2023-12-05", "school")
        );

        String summary = api.summarize(tasks);
        
        String expectedSummary = String.join(
                "\n",
                "8|Task 8|3|null|false|travel",
                "6|Task 6|3|2023-12-06|false|work,urgent",
                "9|Task 9|4|2023-12-05|false|school",
                "7|Task 7|4|2023-12-05|false|home"
        );
        
        assertEquals(expectedSummary, summary, "Summarization failed");
    }

    @Test
    public void testValidationRules() {
        Exception ex1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 3, "2023-12-06", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", ex1.getMessage());

        Exception ex2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-06", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", ex2.getMessage());

        Exception ex3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 10", 0, "2023-12-06", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", ex3.getMessage());

        Exception ex4 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 10", 6, "2023-12-06", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", ex4.getMessage());

        Exception ex5 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 10", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid ISO date format", ex5.getMessage());
    }

    private Main.TaskView getTaskViewById(int taskId) {
        List<Main.TaskView> tasks = api.list(
                null,
                null,
                null,
                null,
                null,
                null,
                null
        );
        
        return tasks.stream()
                .filter(task -> task.id == taskId)
                .findFirst()
                .orElse(null);
    }
}