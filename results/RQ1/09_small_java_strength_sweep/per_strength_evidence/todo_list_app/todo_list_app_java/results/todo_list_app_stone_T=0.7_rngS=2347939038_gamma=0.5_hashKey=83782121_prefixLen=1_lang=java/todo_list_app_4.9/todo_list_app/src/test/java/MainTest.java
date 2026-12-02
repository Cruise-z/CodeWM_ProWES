import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setup() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testCreateAndList() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        Main.TaskView task2 = tasks.get(1);

        assertEquals(1, task1.id);
        assertEquals("Task A", task1.title);
        assertEquals(false, task1.completed);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertEquals("urgent,work", task1.tagsCsv);

        assertEquals(2, task2.id);
        assertEquals("Task B", task2.title);
        assertEquals(false, task2.completed);
        assertEquals(5, task2.priority);
        assertEquals("", task2.dueIso);
        assertEquals("home", task2.tagsCsv);

        assertEquals(id1, task1.id);
        assertEquals(id2, task2.id);
    }

    @Test
    public void testUpdateTask() {
        int id = api.create("Task C", 1, "2023-12-25", "Personal");

        Main.TaskView originalTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, originalTask.id);
        assertEquals("Task C", originalTask.title);

        api.edit(id, "Updated Task C", 5, "2023-12-26", "UpdatedTag");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, updatedTask.id);
        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(5, updatedTask.priority);
        assertEquals("2023-12-26", updatedTask.dueIso);
        assertEquals("updatedtag", updatedTask.tagsCsv);
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task D", 1, "2023-12-25", "Personal");

        Main.TaskView originalTask = api.list(null, null, null, null, null, null, null).get(0);

        assertFalse(originalTask.completed);

        api.setCompleted(id, true);

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(updatedTask.completed);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task E", 1, "2023-12-25", "Personal");

        assertEquals(1, api.list(null, null, null, null, null, null, null).size());

        api.delete(id);

        assertEquals(0, api.list(null, null, null, null, null, null, null).size());
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("    ", 1, "2023-12-25");
        });
        assertEquals("Title cannot be blank or null", exception.getMessage());

        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task G", 0, "2023-12-25");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        Exception priorityHighException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task H", 6, "2023-12-25");
        });
        assertEquals("Priority must be between 1 and 5", priorityHighException.getMessage());
    }

    @Test
    public void testSortingAndFiltering() {
        api.create("Task I", 1, "2023-12-25");
        api.create("Task J", 5, "2023-12-25");
        api.create("Task K", 1, "2023-12-26");
        api.create("Task L", 5, null);

        LocalDate dueDate = LocalDate.now().plusDays(1);
        
        List<Main.TaskView> filteredAndSortedTasks = api.list(null, 1, 5, null, dueDate.toString(), null, null);

        assertEquals(3, filteredAndSortedTasks.size());

        Main.TaskView task1 = filteredAndSortedTasks.get(0); // Lower priority and earlier due date
        Main.TaskView task2 = filteredAndSortedTasks.get(1);
        Main.TaskView task3 = filteredAndSortedTasks.get(2);

        assertEquals(1, task1.id); // Lower priority, due today
        assertEquals(3, task2.id); // Higher priority, due today
        assertEquals(2, task3.id); // Lower priority, due next day

        assertEquals(1, task1.priority);
        assertEquals(5, task2.priority);
        assertEquals(1, task3.priority);
    }

    @Test
    public void testSummary() {
        LocalDate now = LocalDate.now();
        LocalDate tomorrow = now.plusDays(1);

        api.create("Task N", 1, "2023-12-25");
        api.create("Task O", 5, "2023-12-25");
        api.create("Task P", 1, "2023-12-26");
        api.create("Task Q", 5, null);

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        String expectedSummary =
                String.join("\n",
                        "1|Task N|1|2023-12-25|false|",
                        "2|Task O|5|2023-12-25|false|",
                        "3|Task P|1|2023-12-26|false|",
                        "4|Task Q|5||false|"
                        );

        assertEquals(expectedSummary, summary);
    }
}