
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateTaskWithValidInput() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        id = api.create("Task B", 5, null, "Home");
        assertEquals(2, id);
    }

    @Test
    public void testCreateTaskWithInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date"));
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task A", 4, "2024-02-15", "Updated Tag");
        
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(id, taskView.getId());
        assertEquals("Updated Task A", taskView.getTitle());
        assertEquals(4, taskView.getPriority());
        assertEquals("2024-02-15", taskView.getDueIso());
        assertEquals("updated tag", taskView.getTagsCsv());
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task A", 3, "2024-01-10");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).isCompleted());
    }

    @Test
    public void testListTasksWithFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task A", tasks.get(0).getTitle());

        tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).getTitle());

        tasks = api.list(null, null, null, null, "2024-01-31", "2024-01-01", null);
        assertEquals(1, tasks.size());
        assertEquals("Task A", tasks.get(0).getTitle());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||true|home";
        assertEquals(expectedSummary, summary);
    }
}