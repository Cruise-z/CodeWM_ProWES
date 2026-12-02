
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testMainEntryPoint() {
        Main.main(new String[0]);
        // Main entry point should not throw any exception and return immediately
    }

    @Test
    public void testCreateAndGetTask() {
        int id = Main.API.create("Buy groceries", 3, "2024-02-15", "shopping", "essential");
        assertNotNull(Main.API.findById(id));

        Main.API.create("Walk the dog", 2, null, "petcare");
        assertNotNull(Main.API.findById(id + 1));
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Initial Title", 4, "2024-02-15", "initialTag");
        Main.API.edit(id, "Updated Title", 5, "2024-02-20", "updatedTag1", "updatedTag2");

        Main.Task task = Main.API.findById(id).orElseThrow(AssertionError::new);
        assertEquals("Updated Title", task.getTitle());
        assertEquals(5, task.getPriority());
        assertEquals(LocalDate.parse("2024-02-20", FORMATTER), task.getDueDate());
        assertEquals(Set.of("updatedtag1", "updatedtag2"), task.getTags());
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Task to delete", 4, "2024-02-15", "deleteTag");
        Main.API.delete(id);
        assertFalse(Main.API.findById(id).isPresent());
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Complete me", 4, "2024-02-15", "completionTag");
        Main.API.setCompleted(id, true);

        Main.Task task = Main.API.findById(id).orElseThrow(AssertionError::new);
        assertTrue(task.isCompleted());
    }

    @Test
    public void testListWithFiltersAndSorting() {
        Main.API.create("Task A", 3, "2024-02-15", "A1", "A2");
        Main.API.create("Task B", 5, null, "B");
        Main.API.create("Task C", 4, "2024-02-20", "A1", "C2");

        Main.API.setCompleted(2, true);

        List<Main.TaskView> filteredTasks = Main.API.list(null, 4, 5, "A1", null, null, null);
        assertEquals(2, filteredTasks.size());

        Main.TaskView taskA1 = filteredTasks.get(0);
        Main.TaskView taskA2 = filteredTasks.get(1);

        // Verify taskA1 details
        assertEquals(3, taskA1.id);
        assertEquals("Task A", taskA1.title);
        assertFalse(taskA1.completed);
        assertEquals(3, taskA1.priority);
        assertEquals(LocalDate.parse("2024-02-15", FORMATTER).toString(), taskA1.dueIso);
        assertEquals("a1,a2", taskA1.tagsCsv);

        // Verify taskA2 details
        assertEquals(6, taskA2.id);
        assertEquals("Task C", taskA2.title);
        assertFalse(taskA2.completed);
        assertEquals(4, taskA2.priority);
        assertEquals(LocalDate.parse("2024-02-20", FORMATTER).toString(), taskA2.dueIso);
        assertEquals("a1,c2", taskA2.tagsCsv);

        // Verify default sorting by dueDate (ascending) priority (descending) id (ascending)
        Main.TaskView taskA1First = filteredTasks.get(0);
        Main.TaskView taskA2Second = filteredTasks.get(1);

        // taskA1 is earlier in time than taskA2, so it should come first regardless of priority.
        assertNotNull(taskA1First.dueIso);
        assertNotNull(taskA2Second.dueIso);
        assertTrue(LocalDate.parse(taskA1First.dueIso, FORMATTER).isBefore(LocalDate.parse(taskA2Second.dueIso, FORMATTER)));
    }

    @Test
    public void testSummarizeTasks() {
        Main.API.create("Summary Task 1", 4, "2024-02-15", "Tag1");
        Main.API.create("Summary Task 2", 3, null, "Tag1", "Tag2");
        Main.API.create("Summary Task 3", 4, "2024-02-20", "Tag1", "Tag3");
        Main.API.create("Summary Task 4", 4, "2024-02-20", "Tag1", "Tag3", "Tag4");

        Main.API.setCompleted(2, true);

        String summary = Main.API.summarize(Main.API.list(null, null, null, null, null, null, null));

        String expectedSummary = 
            "1|Summary Task 4|4|2024-02-20|true|tag1,tag3,tag4\n" +
            "2|Summary Task 3|4|2024-02-20|false|tag1,tag3\n" +
            "3|Summary Task 1|4|2024-02-15|false|tag1\n" +
            "4|Summary Task 2|3||true|tag1,tag2";

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testInvalidTitleThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 4, "2024-02-15", "Tag1");
        });
        assertEquals("Title cannot be blank", exception.getMessage());
    }

    @Test
    public void testInvalidPriorityThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority", 6, "2024-02-15", "Tag1");
        });
        assertEquals("Invalid priority", exception.getMessage());
    }

    @Test
    public void testInvalidDateThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date", 4, "invalid-date", "Tag1");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }

    @Test
    public void testNormalizeTitle() {
        String normalizedTitle = new Main.Validator().normalizeTitle(" Example Task ");
        assertEquals("Example Task", normalizedTitle);
    }

    @Test
    public void testNormalizeTags() {
        Main.Validator validator = new Main.Validator();
        String[] tagsArray = {"   tag1  ", "Tag2", "Tag3", " tag3", " TAG1"};
        SortedSet<String> normalizedTags = validator.normalizeTags(tagsArray);
        assertEquals(SortedSet.of("tag1", "tag2", "tag3"), normalizedTags);
    }
}