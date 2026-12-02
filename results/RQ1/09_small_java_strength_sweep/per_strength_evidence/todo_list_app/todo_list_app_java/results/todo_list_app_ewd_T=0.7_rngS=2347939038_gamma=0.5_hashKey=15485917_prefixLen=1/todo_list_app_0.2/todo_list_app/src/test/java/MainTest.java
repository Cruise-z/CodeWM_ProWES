import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateValidTask() {
        int id = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        id = Main.API.create("Task B", 5, null, "Home");
        assertEquals(2, id);
    }

    @Test
    public void testCreateInvalidTask() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task C", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task D", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        Main.API.edit(id, "Updated Task A", 2, "2024-01-15", "Personal");
        Main.TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", taskView.title);
        assertEquals(2, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertEquals("personal", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.delete(id);
        assertTrue(Main.API.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.setCompleted(id, true);
        Main.TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListTasks() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-11", "Work");

        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(false, 2, 5, "work", null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task C", tasks.get(0).title);
        assertEquals("Task A", tasks.get(1).title);

        tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task B", tasks.get(0).title);

        tasks = Main.API.list(null, null, null, "home", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task B", tasks.get(0).title);

        tasks = Main.API.list(null, 4, 5, null, "2024-01-11", "2024-01-10", null);
        assertEquals(1, tasks.size());
        assertEquals("Task B", tasks.get(0).title);
    }

    @Test
    public void testSummarizeTasks() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-11", "Work");

        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||true|home\n3|Task C|2|2024-01-11|false|work", summary);
    }
}