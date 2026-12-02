import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
    public void testCreateAndRetrieveTask() {
        int id = api.create("Example Task", 3, "2023-11-30", "Urgent", "Study");
        assertNotNull(api.findById(id));

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Example Task", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-11-30", taskView.dueIso);
        assertEquals("study,urgent", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Example Task", 3, "2023-11-30", "Urgent", "Study");
        api.edit(id, "Updated Task", 4, "2023-12-31", "Updated Tag");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Updated Task", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-12-31", taskView.dueIso);
        assertEquals("updated tag", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Example Task", 3, "2023-11-30", "Urgent", "Study");
        api.delete(id);
        assertTrue(api.findById(id).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Example Task", 3, "2023-11-30", "Urgent", "Study");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Completed Task", 4, "2023-11-30", "Urgent");
        api.create("Active Task", 4, "2023-11-30", "Study");
        int id = api.create("Completed But New", 4, "2023-11-30", "Travel");
        api.setCompleted(id, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());

        List<Main.TaskView> activeTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, activeTasks.size());
    }

    @Test
    public void testFilterByTag() {
        api.create("Example Task", 3, "2023-11-30", "Urgent", "Study");
        api.create("Another Task", 4, "2023-11-30", "Urgent", "Travel");
        api.create("Solo Task", 4, "2023-11-30");

        List<Main.TaskView> tasksWithTag = api.list(null, null, null, "Urgent", null, null, null);
        assertEquals(2, tasksWithTag.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Example Task", 3, "2023-11-30");
        api.create("Mid Priority Task", 4, "2023-11-30");
        api.create("High Priority Task", 5, "2023-11-30");

        List<Main.TaskView> midToHighPriority = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, midToHighPriority.size());

        List<Main.TaskView> lowPriority = api.list(null, 1, 2, null, null, null, null);
        assertEquals(0, lowPriority.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Example Task", 3, "2023-11-30");
        api.create("Mid Task", 4, "2023-12-31");
        api.create("Late Task", 5, "2024-01-31");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2023-12-31", "2023-11-30", null);
        assertEquals(2, tasksBetweenDates.size());

        List<Main.TaskView> tasksOnSameDate = api.list(null, null, null, null, "2023-11-30", "2023-11-30", null);
        assertEquals(1, tasksOnSameDate.size());
    }

    @Test
    public void testSortedList() {
        api.create("Example Task", 3, "2023-11-30");
        api.create("Mid Priority Task", 4, "2023-11-30");
        api.create("Late Task", 5, "2024-01-31");
        api.create("Late Task Without Date", 4, null);

        List<Main.TaskView> list = api.list(null, null, null, null, null, null, null);
        assertEquals("Late Task Without Date", list.get(0).title);
        assertEquals("Example Task", list.get(1).title);
        assertEquals("Mid Priority Task", list.get(2).title);
        assertEquals("Late Task", list.get(3).title);
    }

    @Test
    public void testSummarize() {
        api.create("Example Task", 3, "2023-11-30", "Urgent", "Study");
        api.create("Completed Task", 4, "2023-11-30", "Travel");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals(
                "1|Example Task|3|2023-11-30|false|study,urgent\n" +
                "2|Completed Task|4|2023-11-30|true|travel",
                summary
        );
    }

    @Test
    public void testNormalizeAndValidateTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-11-30");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 3, "2023-11-30");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testValidatePriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Example Task", 6, "2023-11-30");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Example Task", 0, "2023-11-30");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testParseDateIsNullSafe() {
        assertNotNull(api.create("Example Task", 3, null));
    }

    @Test
    public void testNormalizeTags() {
        int id = api.create("Example Task", 3, "2023-11-30", "Urgent", "Study   ", "Travel   ", "Urgent");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("study,travel,urgent", taskView.tagsCsv);
    }
}