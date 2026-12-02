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
    public void testEditAndList() {
        int id = api.create("Task C", 2, "2023-12-25", "Christmas");

        api.edit(id, "Updated Task C", 1, "2023-12-26", "New Tag", "Updated Christmas");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());

        Main.TaskView updatedTask = tasks.get(0);

        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(1, updatedTask.priority);
        assertEquals("2023-12-26", updatedTask.dueIso);
        assertEquals("christmas,new tag,updated christmas", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteAndList() {
        int id1 = api.create("Task D", 1, "2023-11-11");
        int id2 = api.create("Task E", 5, "2023-11-12");

        api.delete(id1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());

        Main.TaskView remainingTask = tasks.get(0);

        assertEquals(2, remainingTask.id); // id2
        assertEquals("Task E", remainingTask.title);
    }

    @Test
    public void testSetCompletedAndList() {
        int id = api.create("Task F", 5, "2023-12-12", "Year End");

        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());

        Main.TaskView updatedTask = tasks.get(0);

        assertTrue(updatedTask.completed);

        tasks = api.list(false, null, null, null, null, null, null);

        assertEquals(0, tasks.size());

        tasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, tasks.size());

        assertEquals(updatedTask.id, tasks.get(0).id);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 1, "2023-12-12", "Tag");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task G", 0, "2023-12-12", "Tag");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task H", 6, "2023-12-12", "Tag");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task I", 1, "2023-12-12invalid", "Tag");
        });
        assertEquals("Invalid ISO 8601 date", exception.getMessage());
    }

    @Test
    public void testFilteringAndListingByCompleted() {
        int idCompleted = api.create("Task Completed", 5, "2023-12-12", "Complete Tag");
        api.setCompleted(idCompleted, true);

        int idNotCompleted = api.create("Task Not Completed", 1, "2023-12-13", "Incomplete");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        assertEquals(1, tasks.size());

        Main.TaskView notCompletedTask = tasks.get(0);

        assertEquals(false, notCompletedTask.completed);

        tasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, tasks.size());

        Main.TaskView completedTask = tasks.get(0);

        assertEquals(true, completedTask.completed);
    }

    @Test
    public void testSortingByDefaultRule() {
        api.create("Task Z Last", 1, "2023-12-12", "Tag");
        api.create("Task X Mid High", 5, "2023-12-11");
        api.create("Task X Mid Low", 1, "2023-12-11");
        api.create("Task Y First", 5, null, "Tag");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, tasks.size());

        assertEquals("Task X Mid Low|Task X Mid High|Task Z Last|Task Y First", tasks.stream()
                .map(task -> String.format("%s|%d", task.title, task.priority))
                .collect(Collectors.joining("|")));
    }

    @Test
    public void testDeterministicSummarizer() {
        api.create("Task K", 1, "2023-12-12", "Tag1");
        api.create("Task L", 5, "2023-12-13", "Tag1,Tag2");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);

        assertEquals("1|Task K|1|2023-12-12|false|tag1\n" +
                "2|Task L|5|2023-12-13|false|tag1,tag2", summary);
    }
}