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
    public void testCreateTaskWithValidData() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Task A", taskView.getTitle());
        assertEquals(3, taskView.getPriority());
        assertEquals("2024-01-10", taskView.getDueIso());
        assertEquals("urgent,work", taskView.getTagsCsv());
    }

    @Test
    public void testCreateTaskWithInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testCreateTaskWithInvalidTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Updated Task A", 5, "2024-01-11", "Updated", "Tag");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", taskView.getTitle());
        assertEquals(5, taskView.getPriority());
        assertEquals("2024-01-11", taskView.getDueIso());
        assertEquals("tag,updated,urgent,work", taskView.getTagsCsv());
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(taskId);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(taskId, true);
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.isCompleted());
    }

    @Test
    public void testListTasksWithFiltersAndSort() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-09", "Home");
        api.create("Task C", 1, null, "Work");

        List<Main.TaskView> tasks = api.list(false, 1, 5, "work", "2024-01-15", "2024-01-01", null);
        assertEquals(2, tasks.size());
        assertEquals("Task C", tasks.get(0).getTitle());
        assertEquals("Task A", tasks.get(1).getTitle());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home", summary);
    }
}