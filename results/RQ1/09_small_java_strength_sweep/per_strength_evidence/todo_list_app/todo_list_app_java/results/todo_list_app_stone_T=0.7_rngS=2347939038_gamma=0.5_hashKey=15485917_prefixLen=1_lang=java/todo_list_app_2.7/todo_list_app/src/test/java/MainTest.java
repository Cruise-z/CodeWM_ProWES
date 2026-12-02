import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateValidTask() {
        int id = Main.API.create("Buy groceries", 3, "2023-12-01", "shopping", "urgent");
        assertNotNull(id);
        assertEquals(1, id);

        id = Main.API.create("Clean room", 2, null, "home");
        assertNotNull(id);
        assertEquals(2, id);
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Buy groceries", 3, "2023-12-01", "shopping", "urgent");

        Main.API.edit(id, "Buy groceries online", 4, "2023-12-02", "shopping", "online");
        Main.TaskView taskView = getTaskViewById(id);
        assertNotNull(taskView);
        assertEquals("Buy groceries online", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-12-02", taskView.dueIso);
        assertEquals("online,shopping", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Buy groceries", 3, "2023-12-01", "shopping", "urgent");

        Main.API.delete(id);
        Main.TaskView taskView = getTaskViewById(id);
        assertNull(taskView);
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Clean room", 2, null, "home");

        Main.API.setCompleted(id, true);
        Main.TaskView taskView = getTaskViewById(id);
        assertNotNull(taskView);
        assertTrue(taskView.completed);

        Main.API.setCompleted(id, false);
        taskView = getTaskViewById(id);
        assertNotNull(taskView);
        assertFalse(taskView.completed);
    }

    @Test
    public void testListWithFiltersAndSorting() {
        Main.API.create("Buy groceries", 3, "2023-12-01", "shopping", "urgent");
        Main.API.create("Clean room", 2, null, "home");
        Main.API.create("Walk the dog", 4, "2023-12-02", "pet");
        Main.API.setCompleted(2, true);  // Mark "Clean room" as completed

        List<Main.TaskView> tasks = Main.API.list(
                false,  // completed
                3,  // minPriority
                5,  // maxPriority
                "shopping",  // tag
                null,  // dueBeforeIso
                null,  // dueAfterIso
                null  // sortSpec
        );
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertNotNull(taskView);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-01", taskView.dueIso);
        assertEquals("shopping,urgent", taskView.tagsCsv);
    }

    @Test
    public void testSummarize() {
        Main.API.create("Buy groceries", 3, "2023-12-01", "shopping", "urgent");
        Main.API.create("Clean room", 2, null, "home");
        Main.API.create("Walk the dog", 4, "2023-12-02", "pet");

        List<Main.TaskView> tasks = Main.API.list(
                null,  // completed
                null,  // minPriority
                null,  // maxPriority
                null,  // tag
                null,  // dueBeforeIso
                null,  // dueAfterIso
                null  // sortSpec
        );

        String summary = Main.API.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Buy groceries|3|2023-12-01|false|shopping,urgent",
                "2|Clean room|2||false|home",
                "3|Walk the dog|4|2023-12-02|false|pet"
        );
        assertEquals(expectedSummary, summary);
    }

    private Main.TaskView getTaskViewById(int id) {
        List<Main.TaskView> tasks = Main.API.list(
                null,  // completed
                null,  // minPriority
                null,  // maxPriority
                null,  // tag
                null,  // dueBeforeIso
                null,  // dueAfterIso
                null  // sortSpec
        );
        return tasks.stream()
                     .filter(taskView -> taskView.id == id)
                     .findFirst()
                     .orElse(null);
    }
}