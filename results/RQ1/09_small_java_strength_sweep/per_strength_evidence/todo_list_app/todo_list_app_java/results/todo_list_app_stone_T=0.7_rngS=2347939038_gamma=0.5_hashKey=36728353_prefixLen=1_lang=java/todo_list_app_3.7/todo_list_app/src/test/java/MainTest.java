import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset(); // Ensure a clean state before each test
    }

    @Test
    public void testReset() {
        int id = api.create("Task 1", 3, "2023-04-04", "Tag 1");
        assertTrue(api.list(null, null, null, null, null, null, null).size() > 0);
        
        api.reset();
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testCreate() {
        int id = api.create("Task 1", 3, "2023-04-04", "Tag 1");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 1", tasks.get(0).getTitle());
        assertEquals(3, tasks.get(0).getPriority());
        assertEquals("2023-04-04", tasks.get(0).getDueIso());
        assertEquals("tag 1", tasks.get(0).getTagsCsv());
        assertEquals(false, tasks.get(0).isCompleted());

        int id2 = api.create("Task 2", 5, null, "Tag 2");
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> "Task 2".equals(task.getTitle()) && task.getDueIso() == null));
    }

    @Test
    public void testEdit() {
        int id = api.create("Task 1", 3, "2023-04-04", "Tag 1");

        api.edit(id, "Task 1 Updated", 4, "2023-04-05", "Tag 3", "Tag 4");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("Task 1 Updated", tasks.get(0).getTitle());
        assertEquals(4, tasks.get(0).getPriority());
        assertEquals("2023-04-05", tasks.get(0).getDueIso());
        assertTrue(tasks.get(0).getTagsCsv().split(",").length == 2);
    }

    @Test
    public void testDelete() {
        int id = api.create("Task 1", 3, "2023-04-04", "Tag 1");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        api.delete(id);
        tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task 1", 3, "2023-04-04", "Tag 1");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertFalse(tasks.get(0).isCompleted());

        api.setCompleted(id, true);
        tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.get(0).isCompleted());

        api.setCompleted(id, false);
        tasks = api.list(null, null, null, null, null, null, null);
        assertFalse(tasks.get(0).isCompleted());
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Task 1", 3, "2023-04-04", "Tag 1");
        api.setCompleted(id1, true);

        int id2 = api.create("Task 2", 3, "2023-04-04", "Tag 1");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).getTitle().equals("Task 1"));

        assertEquals(1, pendingTasks.size());
        assertTrue(pendingTasks.get(0).getTitle().equals("Task 2"));
    }

    @Test
    public void testFilterByTag() {
        api.create("Task 1", 3, "2023-04-04", "Tag 1");
        int id2 = api.create("Task 2", 3, "2023-04-04", "Tag 2");

        List<Main.TaskView> tasksWithTag1 = api.list(null, null, null, "Tag 1", null, null, null);
        List<Main.TaskView> tasksWithTag2 = api.list(null, null, null, "Tag 2", null, null, null);

        assertEquals(1, tasksWithTag1.size());
        assertTrue(tasksWithTag1.get(0).getTitle().equals("Task 1"));

        assertEquals(1, tasksWithTag2.size());
        assertTrue(tasksWithTag2.get(0).getTitle().equals("Task 2"));
    }

    @Test
    public void testFilterByPriorityRange() {
        int id1 = api.create("Task 1", 3, "2023-04-04", "Tag 1");
        int id2 = api.create("Task 2", 5, "2023-04-04", "Tag 2");

        List<Main.TaskView> tasksWithPriority3to5 = api.list(null, 3, 5, null, null, null, null);
        List<Main.TaskView> tasksWithPriority3 = api.list(null, 3, 3, null, null, null, null);

        assertEquals(2, tasksWithPriority3to5.size());

        assertEquals(1, tasksWithPriority3.size());
        assertTrue(tasksWithPriority3.get(0).getTitle().equals("Task 1"));
    }

    @Test
    public void testFilterByDueDates() {
        int id1 = api.create("Task 1", 3, "2023-04-04", "Tag 1");
        int id2 = api.create("Task 2", 3, "2023-04-05", "Tag 2");

        List<Main.TaskView> tasksBeforeApril5 = api.list(null, null, null, null, "2023-04-04", null, null);
        List<Main.TaskView> tasksOnOrAfterApril4 = api.list(null, null, null, null, null, "2023-04-04", null);

        assertEquals(2, tasksOnOrAfterApril4.size());

        assertEquals(2, tasksOnOrAfterApril4.size());

        assertEquals(1, tasksBeforeApril5.size());
        assertTrue(tasksBeforeApril5.get(0).getTitle().equals("Task 1"));
    }

    @Test
    public void testSortingDefault() {
        int id1 = api.create("Task 3", 3, "2023-04-04", "Tag 1");
        int id2 = api.create("Task 2", 5, "2023-04-04", "Tag 2");
        int id3 = api.create("Task 1", 5, null, "Tag 3");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());

        assertTrue(tasks.get(0).getTitle().equals("Task 3") && "2023-04-04".equals(tasks.get(0).getDueIso()) && tasks.get(0).getPriority() == 3);
        assertTrue(tasks.get(1).getTitle().equals("Task 2") && "2023-04-04".equals(tasks.get(1).getDueIso()) && tasks.get(1).getPriority() == 5);
        assertTrue(tasks.get(2).getTitle().equals("Task 1") && tasks.get(2).getDueIso() == null && tasks.get(2).getPriority() == 5);
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task 3", 3, "2023-04-04", "Tag 1");
        int id2 = api.create("Task 2", 5, "2023-04-04", "Tag 2");
        int id3 = api.create("Task 1", 5, null, "Tag 3", "Tag 4");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task 3|3|2023-04-04|false|tag 1\n" +
                     "2|Task 2|5|2023-04-04|false|tag 2\n" +
                     "3|Task 1|5||false|tag 3,tag 4", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-04-04", "Tag 1")); // Empty title
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2023-04-04", "Tag 1")); // Null title
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 0, "2023-04-04", "Tag 1")); // Priority too low
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 6, "2023-04-04", "Tag 1")); // Priority too high
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "invalid-date", "Tag 1")); // Invalid date
    }
}