import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    @BeforeEach
    void setUp() {
        // Reset the API before each test
        Main.API.reset();
    }

    @Test
    void testCreateEditDeleteTasks() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit a task
        Main.API.edit(id1, "Updated Task A", 2, "2024-02-15", "Important");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Validate edited task
        assertEquals(2, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("2024-02-15", tasks.get(0).dueIso);
        assertEquals("important", tasks.get(0).tagsCsv);

        // Delete a task
        Main.API.delete(id1);

        // List all tasks again
        tasks = Main.API.list(null, null, null, null, null, null, null);

        // Validate only one task left
        assertEquals(1, tasks.size());
        assertEquals("Task B", tasks.get(0).title);
    }

    @Test
    void testTaskValidation() {
        // Attempt to create a task with an invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority Task", 0, null, "Invalid");
        });

        // Attempt to create a task with an invalid title
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(" ", 3, null, "Invalid");
        });

        // Attempt to create a task with an invalid date
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date Task", 3, "2024-13-32", "Invalid");
        });
    }

    @Test
    void testTaskFilteringAndSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-02-15", "Work", "Important");
        Main.API.create("Task D", 1, "2024-02-15", "Home");

        // Complete some tasks
        Main.API.setCompleted(2, true);
        Main.API.setCompleted(4, true);

        // List all incomplete tasks tagged "Work"
        List<Main.TaskView> tasks = Main.API.list(false, null, null, "work", null, null, null);

        // Validate results
        assertEquals(2, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task C", tasks.get(1).title);

        // List all tasks due before February 16th
        tasks = Main.API.list(null, null, null, null, "2024-02-16", null, null);

        // Validate results
        assertEquals(3, tasks.size());

        // List all tasks with priority between 2 and 5
        tasks = Main.API.list(null, 2, 5, null, null, null, null);

        // Validate results
        assertEquals(2, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task C", tasks.get(1).title);
    }

    @Test
    void testTaskSummarization() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-02-15", "Work", "Important");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);

        // Validate summary
        String expectedSummary = "1|Task A|3|2024-01-10|false|important,work\n" +
                                 "2|Task B|5||false|home\n" +
                                 "3|Task C|2|2024-02-15|false|important,work";
        assertEquals(expectedSummary, summary);
    }
}