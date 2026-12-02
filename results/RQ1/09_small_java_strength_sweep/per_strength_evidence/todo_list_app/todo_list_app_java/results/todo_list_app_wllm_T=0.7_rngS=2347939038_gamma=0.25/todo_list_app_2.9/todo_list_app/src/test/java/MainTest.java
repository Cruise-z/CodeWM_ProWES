import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateEditDelete() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit tasks
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated", "Tag1");
        api.edit(id2, "Updated Task B", null, null, "Tag2");

        // Verify edit
        Main.TaskView taskA = api.list(null, null, null, "Updated", null, null, null).get(0);
        Main.TaskView taskB = api.list(null, null, null, "Tag2", null, null, null).get(0);
        assertEquals("Updated Task A", taskA.title);
        assertEquals(4, taskA.priority);
        assertEquals(LocalDate.parse("2024-02-15"), taskA.getDueDate());
        assertTrue(taskA.tagsCsv.contains("updated"));
        assertTrue(taskA.tagsCsv.contains("tag1"));
        assertEquals("Updated Task B", taskB.title);
        assertTrue(taskB.tagsCsv.contains("tag2"));

        // Delete tasks
        api.delete(id1);
        api.delete(id2);

        // Verify deletion
        assertEquals(0, api.list(null, null, null, null, null, null, null).size());
    }

    @Test
    public void testCompletionToggle() {
        // Create tasks
        int id1 = api.create("Task C", 2, "2024-03-20");
        int id2 = api.create("Task D", 4, null);

        // Verify initial state
        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);
        assertFalse(api.list(null, null, null, null, null, null, null).get(1).completed);

        // Toggle completion
        api.setCompleted(id1, true);
        api.setCompleted(id2, true);

        // Verify updated state
        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed);
        assertTrue(api.list(null, null, null, null, null, null, null).get(1).completed);

        // Toggle back
        api.setCompleted(id1, false);

        // Verify updated state again
        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);
        assertTrue(api.list(null, null, null, null, null, null, null).get(1).completed);
    }

    @Test
    public void testFiltering() {
        // Create tasks
        api.create("Task E", 1, "2024-04-30", "Tag3", "Tag4");
        api.create("Task F", 5, null, "Tag3");
        api.create("Task G", 4, "2024-05-31", "Tag3", "Tag5");

        // Filter by completed
        assertEquals(0, api.list(false, null, null, null, null, null, null).size());
        assertEquals(0, api.list(true, null, null, null, null, null, null).size());

        // Filter by tag
        assertEquals(3, api.list(null, null, null, "Tag3", null, null, null).size());
        assertEquals(2, api.list(null, null, null, "Tag3", null, null, null).size());

        // Filter by priority range
        assertEquals(2, api.list(null, 4, 5, null, null, null, null).size());
        assertEquals(1, api.list(null, 1, 1, null, null, null, null).size());

        // Filter by due bounds
        assertEquals(2, api.list(null, null, null, null, "2024-06-30", "2024-04-30", null).size());
        assertEquals(1, api.list(null, null, null, null, "2024-04-30", "2024-04-30", null).size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task H", 3, "2024-06-01");
        api.create("Task I", 4, "2024-05-31");
        api.create("Task J", 4, "2024-05-31");
        api.create("Task K", 5, null);

        // Verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(LocalDate.parse("2024-05-31"), tasks.get(0).getDueDate());
        assertEquals(LocalDate.parse("2024-05-31"), tasks.get(1).getDueDate());
        assertEquals(LocalDate.parse("2024-06-01"), tasks.get(2).getDueDate());
        assertNull(tasks.get(3).getDueDate());
        assertEquals(4, tasks.get(0).priority);
        assertEquals(4, tasks.get(1).priority);
        assertEquals(3, tasks.get(2).priority);
        assertEquals(5, tasks.get(3).priority);
        assertEquals(2, tasks.get(0).id); // Lower id first for identical due and priority
        assertEquals(3, tasks.get(1).id); // Lower id first for identical due and priority

        // Verify custom sorting is ignored in this setup
        String customSortSpec = "custom";
        tasks = api.list(null, null, null, null, null, null, customSortSpec);
        assertEquals(LocalDate.parse("2024-05-31"), tasks.get(0).getDueDate());
        assertEquals(LocalDate.parse("2024-05-31"), tasks.get(1).getDueDate());
        assertEquals(LocalDate.parse("2024-06-01"), tasks.get(2).getDueDate());
        assertNull(tasks.get(3).getDueDate());
        assertEquals(4, tasks.get(0).priority);
        assertEquals(4, tasks.get(1).priority);
        assertEquals(3, tasks.get(2).priority);
        assertEquals(5, tasks.get(3).priority);
        assertEquals(2, tasks.get(0).id); // Lower id first for identical due and priority
        assertEquals(3, tasks.get(1).id); // Lower id first for identical due and priority
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task L", 2, "2024-07-15", "TagA", "TagB");
        api.create("Task M", 4, "2024-07-14", "TagA");
        api.create("Task N", 4, "2024-07-14", "TagA");
        api.create("Task O", 5, null, "TagA");

        // Summarize tasks
        String summary = api.summarize(api.list(null, null, null, "TagA", null, null, null));
        String expectedSummary = 
            "2|Task M|4|2024-07-14|false|taga\n" +
            "3|Task N|4|2024-07-14|false|taga\n" +
            "1|Task L|2|2024-07-15|false|taga,tagb\n" +
            "4|Task O|5||false|taga";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority Task", 6, "2024-08-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority Task", 0, "2024-08-01"));

        // Invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create(" ", 3, "2024-08-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-08-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-08-01"));

        // Invalid date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 3, "invalid-date"));

        // Tag normalization
        String summary = api.summarize(Arrays.asList(new Main.TaskView(1, "Normalize Tags Task", false, 3, "2024-08-01", " TagA ,TAGB, TAGA ")));
        String expectedSummary = "1|Normalize Tags Task|3|2024-08-01|false|taga,tagb";
        assertEquals(expectedSummary, summary);

        // Tag duplicates removed
        String summaryWithDuplicates = api.summarize(Arrays.asList(new Main.TaskView(2, "Duplicate Tags Task", false, 3, "2024-08-02", "TagA,TagA,TagA")));
        String expectedSummaryWithoutDuplicates = "2|Duplicate Tags Task|3|2024-08-02|false|taga";
        assertEquals(expectedSummaryWithoutDuplicates, summaryWithDuplicates);
    }
}