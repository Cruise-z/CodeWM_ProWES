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
        api.edit(id, "Updated Task", 4, "2023-12-31", "UpdatedUrgent", "UpdatedStudy");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Updated Task", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-12-31", taskView.dueIso);
        assertEquals("updatedstudy,updatedurgent", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Example Task", 3, "2023-11-30", "Urgent", "Study");
        api.delete(id);
        assertFalse(api.findById(id).isPresent());

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Example Task", 3, "2023-11-30", "Urgent", "Study");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListWithFilters_and_SortByDefault() {
        api.create("Example Task 1", 4, "2023-11-30", "Urgent", "Study");
        api.create("Example Task 2", 4, "2023-11-30", "Urgent", "Study");
        api.create("Example Task 3", 4, "2023-11-30", "Urgent", "Study");

        List<Main.TaskView> tasks = api.list(null, 4, 4, "Urgent", null, null, null);
        assertEquals(3, tasks.size());

       (tasks = api.list(null, 4, 4, "Urgent", "2023-11-30", "2023-11-30", null)) ;
        assertEquals(3, tasks.size());

       (tasks = api.list(null, 4, 4, "Urgent", "2023-11-29", "2023-11-31", null)) ;
        assertEquals(3, tasks.size());

       (tasks = api.list(null, 4, 4, "Urgent", "2023-11-31", null, null)) ;
        assertEquals(0, tasks.size());

       (tasks = api.list(null, 4, 4, "Urgent", null, "2023-11-29", null)) ;
        assertEquals(0, tasks.size());

       (tasks = api.list(null, 4, 4, "Urgent", null, null, "pri-due-asc")) ;
        assertEquals(3, tasks.size());

       (tasks = api.list(null, 4, 4, "Urgent", null, null, null)) ;
        assertEquals(3, tasks.size());
    }

    @Test
    public void testSummarize() {
        api.create("Example Task 1", 4, "2023-11-30", "Urgent", "Study");
        api.create("Example Task 2", 4, "2023-11-30", "Urgent", "Study");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertNotNull(summary);
        assertTrue(summary.contains("1|Example Task 1|4|2023-11-30|false|study,urgent"));
        assertTrue(summary.contains("2|Example Task 2|4|2023-11-30|false|study,urgent"));
    }

    @Test
    public void testValidation() {
        Exception exceptionNullTitle = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-11-30", "Urgent", "Study"));
        assertNotNull(exceptionNullTitle.getMessage());

        Exception exceptionNullPriority = assertThrows(IllegalArgumentException.class, () -> api.create("Example Task", 6, "2023-11-30", "Urgent", "Study"));
        assertNotNull(exceptionNullPriority.getMessage());

        Exception exceptionNullDateFormat = assertThrows(IllegalArgumentException.class, () -> api.create("Example Task", 3, "not_a_date", "Urgent", "Study"));
        assertNotNull(exceptionNullDateFormat.getMessage());
    }
}