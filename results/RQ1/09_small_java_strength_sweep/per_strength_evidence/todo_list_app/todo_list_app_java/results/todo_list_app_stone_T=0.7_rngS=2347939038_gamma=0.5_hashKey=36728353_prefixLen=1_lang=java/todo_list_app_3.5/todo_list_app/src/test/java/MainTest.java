import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset(); // Ensure clean state before each test
    }

    @Test
    public void testTaskCreation() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, id1);
        assertEquals(2, id2);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        assertEquals(1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("work,urgent", tasks.get(0).tagsCsv);

        assertEquals(2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertEquals(null, tasks.get(1).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);
    }

    @Test
    public void testTaskEdit() {
        int id = api.create("Task Edit", 4, "2023-12-01", "Personal", "Urgent");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task Edit", tasks.get(0).title);

        api.edit(id, "Task Edit Updated", 3, "2023-12-02", "UpdatedTag");
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task Edit Updated", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2023-12-02", tasks.get(0).dueIso);
        assertEquals("personal,updatedtag", tasks.get(0).tagsCsv);
    }

    @Test
    public void testTaskDeletion() {
        int id1 = api.create("Task 1", 3, "2023-09-01", "DeleteTest");
        int id2 = api.create("Task 2", 5, null, "DeleteTest");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        api.delete(id1);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        assertEquals(2, tasks.get(0).id);
    }

    @Test
    public void testTaskCompletion() {
        int id1 = api.create("Task 1", 3, "2023-09-01", "CompleteTest");
        int id2 = api.create("Task 2", 5, null, "CompleteTest");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(false, tasks.get(0).completed);
        assertEquals(false, tasks.get(1).completed);

        api.setCompleted(id1, true);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(true, tasks.get(0).completed);
        assertEquals(false, tasks.get(1).completed);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    public void testTaskValidation() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-09-01"); // Empty title
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 3, "2023-09-01"); // Null title
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Valid", 0, "2023-09-01"); // Priority out of range
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Valid", 6, "2023-09-01"); // Priority out of range
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Valid", 3, "2023-09-32"); // Invalid date
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "", 3, "2023-09-01"); // Empty title
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Task Valid", 0, "2023-09-01"); // Priority out of range
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Task Valid", 6, "2023-09-01"); // Priority out of range
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Task Valid", 3, "2023-09-32"); // Invalid date
        });
    }

    @Test
    public void testTaskListing() {
        int id1 = api.create("Task 1", 3, "2023-09-01", "Tag1", "Tag2");
        int id2 = api.create("Task 2", 5, "2023-09-02", "Tag2");
        int id3 = api.create("Task 3", 4, "2023-09-03", "Tag3");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        List<Main.TaskView> filteredByTag = api.list(null, null, null, "tag2", null, null, null);
        assertEquals(2, filteredByTag.size());

        List<Main.TaskView> filteredByPriority = api.list(null, 3, 5, null, null, null, null);
        assertEquals(3, filteredByPriority.size());

        List<Main.TaskView> filteredByDate = api.list(null, null, null, null, "2023-09-02", "2023-09-01", null);
        assertEquals(3, filteredByDate.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, pendingTasks.size());

        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasksAfterToggle = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasksAfterToggle.size());

        List<Main.TaskView> pendingTasksAfterToggle = api.list(false, null, null, null, null, null, null);
        assertEquals(2, pendingTasksAfterToggle.size());

        List<Main.TaskView> tasksSorted = api.list(null, null, null, null, null, null, null);
        assertEquals(id1, tasksSorted.get(2).id); // Completed task last
        assertEquals(id3, tasksSorted.get(0).id); // Priority 4 before 3
    }

    @Test
    public void testSummarizer() {
        int id1 = api.create("Task A", 3, "2023-09-01", "Tag1", "Tag2");
        int id2 = api.create("Task B", 5, null, "Tag2");
        int id3 = api.create("Task C", 4, "2023-09-03", "Tag3");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Task A|3|2023-09-01|false|tag1,tag2",
                "2|Task B|5|null|false|tag2",
                "3|Task C|4|2023-09-03|false|tag3"
        );

        assertEquals(expectedSummary, summary);

        api.setCompleted(id1, true);

        tasks = api.list(null, null, null, null, null, null, null);
        summary = api.summarize(tasks);
        expectedSummary = String.join("\n",
                "2|Task B|5|null|false|tag2",
                "3|Task C|4|2023-09-03|false|tag3",
                "1|Task A|3|2023-09-01|true|tag1,tag2"
        );

        assertEquals(expectedSummary, summary);
    }
}