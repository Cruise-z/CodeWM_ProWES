import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset(); // Ensure clean state for each test
    }

    @Test
    public void testTaskCreation() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, id1);
        assertEquals(2, id2);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        assertEquals(1, tasks.get(0).getId());
        assertEquals("Task A", tasks.get(0).getTitle());
        assertEquals(3, tasks.get(0).getPriority());
        assertEquals("2024-01-10", tasks.get(0).getDueIso());
        assertEquals("work,urgent", tasks.get(0).getTagsCsv());

        assertEquals(2, tasks.get(1).getId());
        assertEquals("Task B", tasks.get(1).getTitle());
        assertEquals(5, tasks.get(1).getPriority());
        assertEquals("", tasks.get(1).getDueIso());
        assertEquals("home", tasks.get(1).getTagsCsv());
    }

    @Test
    public void testTaskValidation() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 0, "2024-01-10", "Work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-10", "Work");
        });

        assertThrows(DateTimeParseException.class, () -> {
            api.create("Task C", 3, "2024-01-32", "Work");
        });

        int id = api.create("Task Valid", 3, "2024-01-10", "ValidTag");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, id);
        assertEquals(1, tasks.size());
        assertEquals("validtag", tasks.get(0).getTagsCsv());
    }

    @Test
    public void testTaskEditing() {
        int id = api.create("Task Edit", 3, "2024-01-10", "Initial");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task Edit", tasks.get(0).getTitle());
        assertEquals("3", tasks.get(0).getPriority());
        assertEquals("2024-01-10", tasks.get(0).getDueIso());
        assertEquals("initial", tasks.get(0).getTagsCsv());

        api.edit(id, "Edited Title", 5, "2025-01-01", "Tag1", "Tag2");
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Edited Title", tasks.get(0).getTitle());
        assertEquals("5", tasks.get(0).getPriority());
        assertEquals("2025-01-01", tasks.get(0).getDueIso());
        assertEquals("tag1,tag2", tasks.get(0).getTagsCsv());
    }

    @Test
    public void testTaskDeletion() {
        int id = api.create("Task Delete", 3, "2024-01-10", "DeleteTag");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        api.delete(id);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());

        assertThrows(IllegalArgumentException.class, () -> {
            api.delete(id);
        });
    }

    @Test
    public void testTaskCompletion() {
        int id = api.create("Task Complete", 3, "2024-01-10", "CompleteTag");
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
    public void testTaskListing() {
        int id1 = api.create("Task 1", 3, "2024-01-12", "TagA");
        int id2 = api.create("Task 2", 5, "2024-01-10", "TagB", "TagC");
        int id3 = api.create("Task 3", 3, null, "TagB", "TagD");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        tasks = api.list(null, 3, 3, null, null, null, null);
        assertEquals(2, tasks.size());

        tasks = api.list(null, null, null, "tagB", null, null, null);
        assertEquals(2, tasks.size());

        tasks = api.list(null, null, null, null, "2024-01-12", null, null);
        assertEquals(2, tasks.size());

        tasks = api.list(null, null, null, null, null, "2024-01-09", null);
        assertEquals(3, tasks.size());

        tasks = api.list(null, null, null, null, "2024-01-09", null, null);
        assertEquals(0, tasks.size());

        tasks = api.list(null, null, null, null, null, null, Main.Sorters.fromString("customSortSpec").toString());
        assertEquals(3, tasks.size()); // Assuming customSortSpec behaves the same as default
    }

    @Test
    public void testSummarizer() {
        int id1 = api.create("Task 1", 3, "2024-01-09", "Tag1", "Tag2");
        int id2 = api.create("Task 2", 5, "2024-01-07", "Tag3", "Tag2");
        api.setCompleted(id1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        String summary = api.summarize(tasks);
        String expectedSummary = 
            id2 + "|Task 2|5|2024-01-07|false|tag2,tag3\n" +
            id1 + "|Task 1|3|2024-01-09|true|tag1,tag2";

        assertEquals(expectedSummary, summary);
    }
}