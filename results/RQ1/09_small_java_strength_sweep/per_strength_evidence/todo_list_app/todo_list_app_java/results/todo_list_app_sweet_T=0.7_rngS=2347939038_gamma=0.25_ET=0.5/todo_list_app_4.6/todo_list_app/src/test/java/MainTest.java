import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.API.reset();
    }

    @Test
    void testMainEntryPoint() {
        Main.main(new String[]{});
        // No assertions needed as the main method should only initialize resources and return immediately
    }

    @Test
    void testCreateAndGetTasks() {
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        assertNotNull(Main.API.findById(id1).orElse(null));
        assertNotNull(Main.API.findById(id2).orElse(null));

        assertEquals(id1, 1);
        assertEquals(id2, 2);

        Main.API.edit(id1, "Updated Task A", 4, "2024-02-15", "UpdatedTag1", "UpdatedTag2");
        Main.API.edit(id2, "Updated Task B", 4, "2024-02-15", "UpdatedTag3");

        Main.API.setCompleted(id2, true);

        // Verify updated Task A
        var updatedTaskA = Main.API.findById(id1).orElse(null);
        assertNotNull(updatedTaskA);
        assertEquals("Updated Task A", updatedTaskA.getTitle());
        assertEquals(4, updatedTaskA.getPriority());
        assertEquals(LocalDate.parse("2024-02-15"), updatedTaskA.getDueDate());
        assertEquals(Set.of("updatedtag1", "updatedtag2"), updatedTaskA.getTags());

        // Verify updated Task B
        var updatedTaskB = Main.API.findById(id2).orElse(null);
        assertNotNull(updatedTaskB);
        assertEquals("Updated Task B", updatedTaskB.getTitle());
        assertEquals(4, updatedTaskB.getPriority());
        assertEquals(LocalDate.parse("2024-02-15"), updatedTaskB.getDueDate());
        assertTrue(updatedTaskB.isCompleted());
        assertEquals(Set.of("updatedtag3"), updatedTaskB.getTags());
    }

    @Test
    void testDeleteTask() {
        int id = Main.API.create("Task to Delete", 3, "2024-01-10");

        assertNotNull(Main.API.findById(id).orElse(null));

        Main.API.delete(id);

        assertFalse(Main.API.findById(id).isPresent());
    }

    @Test
    void testListWithFiltersAndSorting() {
        Main.API.create("Task 1", 4, "2024-01-15", "Tag1");
        Main.API.create("Task 2", 4, "2024-01-15", "Tag1");
        Main.API.create("Task 3", 4, "2024-01-15", "Tag1", "Tag2");
        Main.API.create("Task 4", 4, "2024-01-15", "Tag1", "Tag2");
        Main.API.create("Task 5", 4, "2024-01-15", "Tag1", "Tag2");

        Main.API.setCompleted(2, true);
        Main.API.setCompleted(3, true);
        Main.API.setCompleted(5, true);

        // No filter, list all incomplete tasks sorted by defaults
        List<Main.TaskView> filteredTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(2, filteredTasks.size());

        // Filter with completed and dueBefore
        List<Main.TaskView> filteredByCompletionAndDue = Main.API.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(2, filteredByCompletionAndDue.size());

        // Filter with tags
        List<Main.TaskView> filteredByTag = Main.API.list(null, null, null, "tag2", null, null, null);
        assertEquals(2, filteredByTag.size());

        // Check the sorted order (default sort order: due asc, priority desc, id asc)
        Main.API.create("Task 6", 4, "2024-01-14", "Tag1");
        Main.API.create("Task 7", 4, "2024-01-14", "Tag1", "Tag2");
        Main.API.create("Task 8", 4, "2024-01-14", "Tag1", "Tag2");
        Main.API.create("Task 9", 4, "2024-01-14", "Tag1", "Tag2");  // same priority, id asc should apply

        List<Main.TaskView> allFilteredSortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("3|Task 6|4|2024-01-14|false|tag1", allFilteredSortedTasks.get(0).toString());
        assertEquals("3|Task 6|4|2024-01-14|false|tag1", allFilteredSortedTasks.get(2).toString());

        // Check custom sort order (id descending should result in reversed list)
        List<Main.TaskView> allFilteredCustomSortedTasks = Main.API.list(null, null, null, null, null, null, "id descending");
        assertEquals("3|Task 6|4|2024-01-14|false|tag1", allFilteredCustomSortedTasks.get(2).toString());
        assertEquals("3|Task 6|4|2024-01-14|false|tag1", allFilteredCustomSortedTasks.get(0).toString());
    }

    @Test
    void testSummarize() {
        Main.API.create("Task Sum1", 4, "2024-01-15", "Tag1");
        Main.API.create("Task Sum2", 4, "2024-01-15", "Tag1", "Tag2");
        Main.API.create("Task Sum3", 4, "2024-01-15", "Tag1", "Tag2", "Tag3");
        Main.API.create("Task Sum4", 4, "2024-01-15", "Tag1", "Tag2", "Tag3", "Tag4");
        Main.API.create("Task Sum5", 4, "2024-01-15", "Tag1", "Tag2", "Tag3", "Tag4", "Tag5");

        Main.API.setCompleted(2, true);
        Main.API.setCompleted(3, true);
        Main.API.setCompleted(5, true);

        List<Main.TaskView> allTasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(allTasks);

        String expectedSummary = "1|Task Sum1|4|2024-01-15|false|tag1\n" +
                                "4|Task Sum4|4|2024-01-15|false|tag1,tag2,tag3,tag4\n";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Invalid Title (null or empty strings)
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 4, "2024-01-15", "Tag1");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        // Invalid Priority (outside the accepted range)
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority Task", 6, "2024-01-15", "Tag1");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid Due Date (wrong format)
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date Task", 4, "invalid-date", "Tag1");
        });
        assertEquals("Invalid date format, must be ISO YYYY-MM-DD", exception.getMessage());

        // Tag Normalization (no exception should be thrown for normalized tags)
        Main.API.create("Normalize Tags Task", 4, "2024-01-15", " TagNormalize ", " TAG_NORMALIZE "); // Spaces and mixed case
    }
}