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

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateTaskWithValidData() {
        int id = Main.API.create("Buy groceries", 3, "2023-12-01", "shopping", "errands");
        assertNotNull(id);
        Main.TaskView taskView = getTaskViewById(id);
        assertEquals(1, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertFalse(taskView.completed);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-01", taskView.dueIso);
        assertEquals("errands,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTaskWithNewData() {
        int id = Main.API.create("Buy groceries", 3, "2023-12-01", "shopping", "errands");
        Main.API.edit(id, "Buy groceries online", 4, "2023-12-02", "online-shopping");
        Main.TaskView taskView = getTaskViewById(id);
        assertEquals(1, taskView.id);
        assertEquals("Buy groceries online", taskView.title);
        assertFalse(taskView.completed);
        assertEquals(4, taskView.priority);
        assertEquals("2023-12-02", taskView.dueIso);
        assertEquals("online-shopping", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Buy groceries", 3, "2023-12-01", "shopping", "errands");
        Main.API.delete(id);
        Main.TaskView taskView = getTaskViewById(id);
        assertNull(taskView);
    }

    @Test
    public void testSetTaskAsCompleted() {
        int id = Main.API.create("Buy groceries", 3, "2023-12-01", "shopping", "errands");
        Main.API.setCompleted(id, true);
        Main.TaskView taskView = getTaskViewById(id);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListTasksFilteredAndSorted() {
        Main.API.create("Buy groceries", 3, "2023-12-01", "shopping", "errands");
        Main.API.create("Clean room", 4, "2023-12-02", "home");
        Main.API.create("Write report", 2, "2023-12-03", "work");

        List<Main.TaskView> tasks = Main.API.list(
            null, // completed
            3, // minPriority
            5, // maxPriority
            "shopping", // tag
            "2023-12-02", // dueBeforeIso
            "2023-12-01", // dueAfterIso
            null // sortSpec
        );

        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertFalse(taskView.completed);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-01", taskView.dueIso);
        assertEquals("errands,shopping", taskView.tagsCsv);
    }

    @Test
    public void testSummarizeTasks() {
        Main.API.create("Buy groceries", 3, "2023-12-01", "shopping", "errands");
        Main.API.create("Clean room", 4, "2023-12-02", "home");
        Main.API.create("Write report", 2, "2023-12-03", "work");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        String summary = Main.API.summarize(tasks);
        assertEquals(
            "1|Buy groceries|3|2023-12-01||errands,shopping\n" +
            "2|Clean room|4|2023-12-02||home\n" +
            "3|Write report|2|2023-12-03||work",
            summary
        );
    }

    @Test
    public void testValidationRules() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2023-12-01", "shopping");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Buy groceries", 0, "2023-12-01", "shopping");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Buy groceries", 6, "2023-12-01", "shopping");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Buy groceries", 3, "invalid-date", "shopping");
        });
        assertTrue(exception.getMessage().startsWith("Invalid ISO date format"));
    }

    private Main.TaskView getTaskViewById(int id) {
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        for (Main.TaskView task : tasks) {
            if (task.id == id) {
                return task;
            }
        }
        return null;
    }
}