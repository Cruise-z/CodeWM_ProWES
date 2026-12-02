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
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testMainEntry() {
        Main main = new Main();
        main.main(new String[]{});
        // No assertion needed as main is expected to return without side effects
    }

    @Test
    public void testTaskCreationAndDeletion() {
        int id1 = api.create("Task 1", 3, "2023-01-01", "work");
        int id2 = api.create("Task 2", 4, "2023-02-02", "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        api.delete(id1);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertFalse(tasks.stream().anyMatch(t -> t.id == id1));

        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testTaskEditing() {
        int id = api.create("Task 3", 3, "2023-01-01", "work");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView initialTask = tasks.get(0);
        assertEquals(1, initialTask.id);
        assertEquals("Task 3", initialTask.title);
        assertEquals(3, initialTask.priority);
        assertEquals(LocalDate.parse("2023-01-01"), LocalDate.parse(initialTask.dueIso));
        assertFalse(initialTask.completed);
        assertEquals(Collections.singleton("work"), Set.copyOf(List.of(initialTask.tagsCsv.split(","))));

        api.edit(id, "Updated Task 3", 4, "2023-02-02", "updated-tag", "another-tag");
        tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(1, updatedTask.id);
        assertEquals("Updated Task 3", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals(LocalDate.parse("2023-02-02"), LocalDate.parse(updatedTask.dueIso));
        assertFalse(updatedTask.completed);
        assertEquals(Set.of("updated-tag", "another-tag"), Set.copyOf(List.of(updatedTask.tagsCsv.split(","))));
    }

    @Test
    public void testTaskCompletion() {
        int id = api.create("Task 4", 3, "2023-01-01", "work");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView initialTask = tasks.get(0);
        assertFalse(initialTask.completed);

        api.setCompleted(id, true);
        tasks = api.list(true, null, null, null, null, null, null);

        Main.TaskView completedTask = tasks.get(0);
        assertTrue(completedTask.completed);
    }

    @Test
    public void testTaskListingWithFiltersAndSorting() {
        api.create("Task 5", 3, "2023-01-05", "work");
        api.create("Task 6", 4, "2023-02-06", "home");
        api.create("Task 7", 4, "2023-02-06", "work");
        api.create("Task 8", 3, null, "personal");

        List<Main.TaskView> tasks = api.list(
                null, // completed
                3,    // minPriority
                4,    // maxPriority
                "work", // tag
                null, // dueBeforeIso
                null, // dueAfterIso
                null  // sortSpec
        );

        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Task 5", task.title);
        assertEquals(3, task.priority);
        assertEquals(LocalDate.parse("2023-01-05"), LocalDate.parse(task.dueIso));
        assertFalse(task.completed);
        assertEquals(Collections.singleton("work"), Set.copyOf(List.of(task.tagsCsv.split(","))));
    }

    @Test
    public void testTaskSummaryStability() {
        api.create("Task 9", 3, "2023-09-09", "work");
        api.create("Task 10", 4, "2023-09-09", "home");
        List<Main.TaskView> tasks = api.list(
                null, // completed
                null, // minPriority
                null, // maxPriority
                null, // tag
                null, // dueBeforeIso
                null, // dueAfterIso
                null  // sortSpec
        );
        
        String expectedSummary = String.join(
                "\n",
                "1|Task 9|3|2023-09-09|false|work",
                "2|Task 10|4|2023-09-09|false|home"
        );
        
        assertEquals(expectedSummary, api.summarize(tasks));

        tasks = api.list(
                null, // completed
                null, // minPriority
                null, // maxPriority
                null, // tag
                null, // dueBeforeIso
                null, // dueAfterIso
                "-dueIso,priority,-id"  // custom sortSpec
        );
        
        expectedSummary = String.join(
                "\n",
                "2|Task 10|4|2023-09-09|false|home",
                "1|Task 9|3|2023-09-09|false|work"
        );
        
        assertEquals(expectedSummary, api.summarize(tasks));
    }

    @Test
    public void testValidationFailures() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-09-09", "work");
        });
        assertEquals("Title cannot be null or blank", e.getMessage());

        e = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 12", 6, "2023-09-09", "work");
        });
        assertEquals("Priority must be between 1 and 5", e.getMessage());

        e = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 13", 3, "invalid-date", "work");
        });
        assertEquals("Date format must be yyyy-MM-dd", e.getMessage());
        
        int id = api.create("Task 13", 3, "2023-09-09", "work");
        
        e = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id, "", 3, "2023-09-09", "work");
        });
        assertEquals("Title cannot be null or blank", e.getMessage());

        e = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id, "Updated Task 13", 6, "2023-09-09", "work");
        });
        assertEquals("Priority must be between 1 and 5", e.getMessage());

        e = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id, "Updated Task 13", 3, "invalid-date", "work");
        });
        assertEquals("Date format must be yyyy-MM-dd", e.getMessage());

        e = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(123, "Updated Task 13", 3, "2023-09-09", "work");
        });
        assertEquals("Task with id 123 not found", e.getMessage());
        
        api.delete(id);
        
        e = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id, "Updated Task 13", 3, "2023-09-09", "work");
        });
        assertEquals("Task with id " + id + " not found", e.getMessage());

        e = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(id);
        });
        assertEquals("Task with id " + id + " not found", e.getMessage());

        e = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(id, true);
        });
        assertEquals("Task with id " + id + " not found", e.getMessage());
    }
}