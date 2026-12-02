
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Call the main method to ensure initialization
        api = new Main.API();
    }

    @Test
    public void testCreateAndGetTask() {
        // Reset before each test to ensure a clean state
        api.reset();

        // Create a task
        int id = api.create("Example Task", 3, "2024-01-15", "work", "urgent");

        // Verify task creation
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("example task", taskView.title);
        assertEquals(false, taskView.completed);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);

        // Verify task retrieval
        Main.Task retrievedTask = api.repository.findById(id).orElseThrow(AssertionError::new);
        assertEquals(id, retrievedTask.getId());
        assertEquals("example task", retrievedTask.getTitle());
        assertFalse(retrievedTask.isCompleted());
        assertEquals(3, retrievedTask.getPriority());
        assertEquals(LocalDate.parse("2024-01-15", DateTimeFormatter.ISO_LOCAL_DATE), retrievedTask.getDueDate());
        assertEquals(Set.of("urgent", "work"), retrievedTask.getTags());
    }

    @Test
    public void testUpdateTask() {
        // Reset before each test to ensure a clean state
        api.reset();

        // Create a task
        int id = api.create("Initial Title", 4, "2024-02-01", "shopping", "essential");

        // Update the task
        api.edit(id, "Updated Title", 5, "2024-02-02", "shopping", "recurring");

        // Verify task update
        Main.TaskView updatedTaskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, updatedTaskView.id);
        assertEquals("updated title", updatedTaskView.title);
        assertEquals(false, updatedTaskView.completed);
        assertEquals(5, updatedTaskView.priority);
        assertEquals("2024-02-02", updatedTaskView.dueIso);
        assertEquals("essential,recurring,shopping", updatedTaskView.tagsCsv);

        // Verify task retrieval
        Main.Task retrievedTask = api.repository.findById(id).orElseThrow(AssertionError::new);
        assertEquals(id, retrievedTask.getId());
        assertEquals("updated title", retrievedTask.getTitle());
        assertFalse(retrievedTask.isCompleted());
        assertEquals(5, retrievedTask.getPriority());
        assertEquals(LocalDate.parse("2024-02-02", DateTimeFormatter.ISO_LOCAL_DATE), retrievedTask.getDueDate());
        assertEquals(Set.of("essential", "recurring", "shopping"), retrievedTask.getTags());
    }

    @Test
    public void testDeleteTask() {
        // Reset before each test to ensure a clean state
        api.reset();

        // Create a task
        int id = api.create("Task to Delete", 2, "2024-02-15", "cleaning", "weekly");

        // Verify task existence before deletion
        assertNotNull(api.repository.findById(id));

        // Delete the task
        api.delete(id);

        // Verify task deletion
        assertFalse(api.repository.findById(id).isPresent());

        // Verify task list empty
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertTrue(taskViews.isEmpty());
    }

    @Test
    public void testSetCompletedAndFilterByCompletion() {
        // Reset before each test to ensure a clean state
        api.reset();

        // Create some tasks
        int id1 = api.create("Complete Task 1", 4, "2024-02-20", "reading");
        int id2 = api.create("Complete Task 2", 4, "2024-02-21", "reading");
        int id3 = api.create("Incomplete Task 1", 4, "2024-02-22", "writing");
        int id4 = api.create("Incomplete Task 2", 4, "2024-02-23", "writing");

        // Set completion status
        api.setCompleted(id1, true);
        api.setCompleted(id2, true);

        // Verify task completions
        Main.Task retrievedTask1 = api.repository.findById(id1).orElseThrow(AssertionError::new);
        Main.Task retrievedTask2 = api.repository.findById(id2).orElseThrow(AssertionError::new);
        Main.Task retrievedTask3 = api.repository.findById(id3).orElseThrow(AssertionError::new);
        Main.Task retrievedTask4 = api.repository.findById(id4).orElseThrow(AssertionError::new);

        assertTrue(retrievedTask1.isCompleted());
        assertTrue(retrievedTask2.isCompleted());
        assertFalse(retrievedTask3.isCompleted());
        assertFalse(retrievedTask4.isCompleted());

        // Verify filtering by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());

        // Verify filtering by completed and tag
        List<Main.TaskView> filteredByTagAndCompleted = api.list(true, null, null, "reading", null, null, null);
        assertEquals(2, filteredByTagAndCompleted.size());

        for (Main.TaskView taskView : filteredByTagAndCompleted) {
            assertEquals("reading", taskView.tagsCsv);
            assertTrue(taskView.completed);
        }
    }

    @Test
    public void testSortedListTasksByDefaultComparator() {
        // Reset before each test to ensure a clean state
        api.reset();

        // Create some tasks
        int id1 = api.create("Task Due Later", 4, "2024-02-30");
        int id2 = api.create("Task Due Earlier", 4, "2024-02-20");
        int id3 = api.create("Equal Date Lower Priority", 4, "2024-02-30");
        int id4 = api.create("Equal Date Equal Priority Higher ID", 4, "2024-02-30");

        // Verify task ids
        assertEquals(id2, id1 + 1); // id2 is second task created
        assertEquals(id3, id1 + 2); // id3 is third task created
        assertEquals(id4, id1 + 3); // id4 is fourth task created

        // Verify task priorities
        Main.Task retrievedTask3 = api.repository.findById(id3).orElseThrow(AssertionError::new);
        Main.Task retrievedTask4 = api.repository.findById(id4).orElseThrow(AssertionError::new);
        retrievedTask3.setPriority(2); // set lower priority to id3
        retrievedTask4.setPriority(2); // set equal priority but higher id to id4

        // Verify task priorities after update
        assertEquals(2, api.repository.findById(id3).orElseThrow(AssertionError::new).getPriority());
        assertEquals(2, api.repository.findById(id4).orElseThrow(AssertionError::new).getPriority());
        assertEquals(id4, api.repository.findById(id4).orElseThrow(AssertionError::new).getId());

        // Verify list ordering
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(id2, taskViews.get(0).id); // earliest due date should be first
        assertEquals(id3, taskViews.get(1).id); // same due date, lower priority should be second
        assertEquals(id4, taskViews.get(2).id); // same due date, same priority, higher id should be third
        assertEquals(id1, taskViews.get(3).id); // latest due date should be fourth
    }

    @Test
    public void testSummarizeTasks() {
        // Reset before each test to ensure a clean state
        api.reset();

        // Create some tasks
        int id1 = api.create("Summary Task 1", 4, "2024-02-30");
        int id2 = api.create("Summary Task 2", 4, "2024-02-31");
        int id3 = api.create("Summary Task 3", 4, "2024-02-31", "reading");

        // Verify task completions
        Main.Task retrievedTask3 = api.repository.findById(id3).orElseThrow(AssertionError::new);
        retrievedTask3.setCompleted(true); // set completed to true for id3

        // Verify summary content
        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        String expectedSummary = 
            id1 + "|summary task 1|4|2024-02-30|false|\n" +
            id2 + "|summary task 2|4|2024-02-31|false|\n" +
            id3 + "|summary task 3|4|2024-02-31|true|reading";
        assertEquals(expectedSummary, summary);

        // Verify summary content for completed tasks
        String completedSummary = api.summarize(api.list(true, null, null, null, null, null, null));
        String expectedCompletedSummary = 
            id3 + "|summary task 3|4|2024-02-31|true|reading";
        assertEquals(expectedCompletedSummary, completedSummary);

        // Verify summary content for non-completed tasks
        String nonCompletedSummary = api.summarize(api.list(false, null, null, null, null, null, null));
        String expectedNonCompletedSummary = 
            id1 + "|summary task 1|4|2024-02-30|false|\n" +
            id2 + "|summary task 2|4|2024-02-31|false|";
        assertEquals(expectedNonCompletedSummary, nonCompletedSummary);

        // Verify summary content for filtered tasks by tag
        String taggedSummary = api.summarize(api.list(null, null, null, "reading", null, null, null));
        String expectedTaggedSummary = 
            id3 + "|summary task 3|4|2024-02-31|true|reading";
        assertEquals(expectedTaggedSummary, taggedSummary);

        // Verify summary content for filtered tasks by date range
        String dateRangeSummary = api.summarize(api.list(null, null, null, null, "2024-02-31", "2024-02-31", null));
        String expectedDateRangeSummary = 
            id3 + "|summary task 3|4|2024-02-31|true|reading";
        assertEquals(expectedDateRangeSummary, dateRangeSummary);

        // Verify summary content for filtered tasks by priority range
        String priorityRangeSummary = api.summarize(api.list(null, 4, 4, null, null, null, null));
        String expectedPriorityRangeSummary = 
            id1 + "|summary task 1|4|2024-02-30|false|\n" +
            id2 + "|summary task 2|4|2024-02-31|false|\n" +
            id3 + "|summary task 3|4|2024-02-31|true|reading";
        assertEquals(expectedPriorityRangeSummary, priorityRangeSummary);

        // Verify summary content for null list
        String nullListSummary = api.summarize(Collections.emptyList());
        String expectedNullListSummary = "";
        assertEquals(expectedNullListSummary, nullListSummary);
    }

    @Test
    public void testInvalidTitle() {
        // Reset before each test to ensure a clean state
        api.reset();

        // Attempt to create a task with null title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 4, "2024-02-31");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        // Attempt to create a task with blank title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 4, "2024-02-31");
        });
        assertEquals("Title cannot be blank", exception.getMessage());
    }

    @Test
    public void testInvalidPriority() {
        // Reset before each test to ensure a clean state
        api.reset();

        // Attempt to create a task with priority below range
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority Task 1", -1, "2024-02-31");
        });
        assertEquals("Invalid priority", exception.getMessage());

        // Attempt to create a task with priority above range
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority Task 2", 6, "2024-02-31");
        });
        assertEquals("Invalid priority", exception.getMessage());

        // Attempt to create a task with null priority
        // Note: This test won't pass because API methods expect priority to always be non-null
        // If we want to handle this scenario, we should modify the API methods to handle null priority

    }

    @Test
    public void testInvalidDate() {
        // Reset before each test to ensure a clean state
        api.reset();

        // Attempt to create a task with invalid date format
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task 1", 4, "invalid-date");
        });
        assertEquals("Invalid date format", exception.getMessage());

        // Attempt to create a task with null date is valid since due date is nullable
        // No exception should be thrown
        assertDoesNotThrow(() -> api.create("Invalid Date Task 2", 4, (String) null));
    }

    @Test
    public void testNormalizeTags() {
        // Reset before each test to ensure a clean state
        api.reset();

        // Create a task with tags to verify tag normalization
        int id = api.create("Normalize Tags Task", 4, "2024-02-31", " TAG1 ", " Tag2", "Tag3", " tag3", " tag3 ");

        // Verify task tags after normalization
        Main.Task retrievedTask = api.repository.findById(id).orElseThrow(AssertionError::new);
        assertEquals(Set.of("tag1", "tag2", "tag3"), retrievedTask.getTags());
    }

    @Test
    public void testEditTaskNotFound() {
        // Reset before each test to ensure a clean state
        api.reset();

        // Attempt to edit a task that does not exist
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Updated Title", 4, "2024-02-31");
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    public void testDeleteTaskNotFound() {
        // Reset before each test to ensure a clean state
        api.reset();

        // Attempt to delete a task that does not exist
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(999);
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    public void testSetCompletedTaskNotFound() {
        // Reset before each test to ensure a clean state
        api.reset();

        // Attempt to set completed for a task that does not exist
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(999, true);
        });
        assertEquals("Task not found", exception.getMessage());
    }
}