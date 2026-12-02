import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateValidTask() {
        int id = Main.API.create("Task 1", 3, "2024-01-15", "work", "urgent");
        Main.TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Task 1", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testCreateInvalidTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-15", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testCreateInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 1", 6, "2024-01-15", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Task 1", 3, "2024-01-15", "work");
        Main.API.edit(id, "Updated Task 1", 4, "2024-02-15", "updated");
        Main.TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Updated Task 1", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-15", taskView.dueIso);
        assertEquals("updated,work", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Task 1", 3, "2024-01-15", "work");
        Main.API.delete(id);
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Task 1", 3, "2024-01-15", "work");
        Main.API.setCompleted(id, true);
        Main.TaskView taskView = Main.API.list(true, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        Main.API.create("Task 1", 3, "2024-01-15", "work");
        int id = Main.API.create("Task 2", 4, "2024-02-15", "home");
        Main.API.setCompleted(id, true);
        List<Main.TaskView> tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 2", tasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        Main.API.create("Task 1", 3, "2024-01-15", "work");
        Main.API.create("Task 2", 4, "2024-02-15", "home");
        List<Main.TaskView> tasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 1", tasks.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        Main.API.create("Task 1", 3, "2024-01-15", "work");
        Main.API.create("Task 2", 4, "2024-02-15", "home");
        List<Main.TaskView> tasks = Main.API.list(null, 3, 4, null, null, null, null);
        assertEquals(2, tasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        Main.API.create("Task 1", 3, "2024-01-15", "work");
        Main.API.create("Task 2", 4, "2024-02-15", "home");
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, "2024-02-01", "2024-02-15", null);
        assertEquals(1, tasks.size());
        assertEquals("Task 2", tasks.get(0).title);
    }

    @Test
    public void testDefaultSortOrder() {
        Main.API.create("Task 1", 3, "2024-01-15", "work");
        Main.API.create("Task 2", 4, null, "home");
        Main.API.create("Task 3", 4, "2024-02-15", "personal");
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task 2", tasks.get(0).title); // Null due date last
        assertEquals("Task 1", tasks.get(1).title); // Lower priority first
        assertEquals("Task 3", tasks.get(2).title); // Higher due date last
    }

    @Test
    public void testSummarize() {
        Main.API.create("Task 1", 3, "2024-01-15", "work");
        Main.API.create("Task 2", 4, null, "home");
        Main.TaskView task1 = new Main.TaskView(1, "Task 1", false, 3, "2024-01-15", "work");
        Main.TaskView task2 = new Main.TaskView(2, "Task 2", false, 4, "", "home");
        List<Main.TaskView> tasks = new ArrayList<>();
        tasks.add(task1);
        tasks.add(task2);
        String summary = Main.API.summarize(tasks);
        assertEquals("1|Task 1|3|2024-01-15||work\n2|Task 2|4|||home", summary);
    }
}