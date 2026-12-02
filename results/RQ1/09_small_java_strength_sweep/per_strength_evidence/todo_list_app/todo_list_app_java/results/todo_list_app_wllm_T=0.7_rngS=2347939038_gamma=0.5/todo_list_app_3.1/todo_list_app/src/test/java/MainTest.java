import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    private Main.API api;
    private Task taskA, taskB, taskC;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{}); // Bootstrap
        api = new Main.API();
        api.reset(); // Ensure clean state

        // Create tasks for testing
        int idA = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int idB = api.create("Task B", 5, null, "Home");
        int idC = api.create("Task C", 2, "2024-02-15", "Personal", "Important");

        // Retrieve tasks
        Optional<Main.Task> retrievedTaskA = api.repository.findById(idA);
        Optional<Main.Task> retrievedTaskB = api.repository.findById(idB);
        Optional<Main.Task> retrievedTaskC = api.repository.findById(idC);

        assertTrue(retrievedTaskA.isPresent());
        assertTrue(retrievedTaskB.isPresent());
        assertTrue(retrievedTaskC.isPresent());

        taskA = retrievedTaskA.get();
        taskB = retrievedTaskB.get();
        taskC = retrievedTaskC.get();
    }

    @Test
    public void testCreateAndRetrieveTasks() {
        assertEquals("Task A", taskA.getTitle());
        assertEquals(3, taskA.getPriority());
        assertEquals(LocalDate.parse("2024-01-10"), taskA.getDueDate());
        assertEquals(Arrays.asList("urgent", "work").toString(), taskA.getTags().toString());

        assertEquals("Task B", taskB.getTitle());
        assertEquals(5, taskB.getPriority());
        assertEquals(null, taskB.getDueDate());
        assertEquals(Arrays.asList("home").toString(), taskB.getTags().toString());

        assertEquals("Task C", taskC.getTitle());
        assertEquals(2, taskC.getPriority());
        assertEquals(LocalDate.parse("2024-02-15"), taskC.getDueDate());
        assertEquals(Arrays.asList("important", "personal").toString(), taskC.getTags().toString());
    }

    @Test
    public void testEditTask() {
        // Edit taskA
        api.edit(taskA.getId(), "Updated Task A", 4, "2024-02-20", "Updated Tag");

        Main.Task updatedTaskA = api.repository.findById(taskA.getId()).get();
        assertEquals("Updated Task A", updatedTaskA.getTitle());
        assertEquals(4, updatedTaskA.getPriority());
        assertEquals(LocalDate.parse("2024-02-20"), updatedTaskA.getDueDate());
        assertEquals(Arrays.asList("updated tag").toString(), updatedTaskA.getTags().toString());

        // Edit taskB with only partial fields
        api.edit(taskB.getId(), "Updated Task B", null, null, "Another Tag");

        Main.Task updatedTaskB = api.repository.findById(taskB.getId()).get();
        assertEquals("Updated Task B", updatedTaskB.getTitle());
        assertEquals(5, updatedTaskB.getPriority());
        assertEquals(null, updatedTaskB.getDueDate());
        assertEquals(Arrays.asList("another tag", "home").toString(), updatedTaskB.getTags().toString());

        // Validate exception on non-existent task
        assertThrows(IllegalArgumentException.class, () -> api.edit(999, "Non-existent", null, null));
    }

    @Test
    public void testDeleteTask() {
        // Delete taskA
        api.delete(taskA.getId());

        // Verify taskA is deleted
        Optional<Main.Task> deletedTaskA = api.repository.findById(taskA.getId());
        assertTrue(deletedTaskA.isEmpty());

        // Validate exception on non-existent task
        assertThrows(IllegalArgumentException.class, () -> api.delete(999));
    }

    @Test
    public void testSetCompleted() {
        // Mark taskA as completed
        api.setCompleted(taskA.getId(), true);
        assertTrue(api.repository.findById(taskA.getId()).get().isCompleted());

        // Mark taskB as incomplete
        api.setCompleted(taskB.getId(), false);
        assertFalse(api.repository.findById(taskB.getId()).get().isCompleted());

        // Validate exception on non-existent task
        assertThrows(IllegalArgumentException.class, () -> api.setCompleted(999, true));
    }

    @Test
    public void testFilterAndSort() {
        // Complete taskB
        api.setCompleted(taskB.getId(), true);

        // List tasks not completed
        List<Main.TaskView> filteredTasks = api.list(false, 2, 4, null, null, null, null);
        assertEquals(2, filteredTasks.size());
        assertEquals("2024-01-10", filteredTasks.get(0).getDueIso());
        assertEquals("2024-02-15", filteredTasks.get(1).getDueIso());

        // List tasks completed
        List<Main.TaskView> completedTasks = api.list(true, 2, 4, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("", completedTasks.get(0).getDueIso());

        // List tasks by tag 'personal'
        List<Main.TaskView> taggedTasks = api.list(null, 2, 4, "Personal", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals("2024-02-15", taggedTasks.get(0).getDueIso());

        // List tasks by priority range 2 to 4
        List<Main.TaskView> prioritizedTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, prioritizedTasks.size());

        // List tasks by due date bounds
        List<Main.TaskView> boundTasks = api.list(null, 2, 4, null, "2024-02-16", "2024-02-14", null);
        assertEquals(0, boundTasks.size());

        boundTasks = api.list(null, 2, 4, null, "2024-02-15", "2024-02-15", null);
        assertEquals(1, boundTasks.size());

        // List tasks default sorting
        List<Main.TaskView> defaultSortedTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals("2024-02-15", defaultSortedTasks.get(0).getDueIso());
        assertEquals("2024-01-10", defaultSortedTasks.get(1).getDueIso());
    }

    @Test
    public void testSummarize() {
        // Complete taskB
        api.setCompleted(taskB.getId(), true);

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, 2, 4, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "3|Updated Task A|4|2024-02-20|false|updated tag\n" +
                                 "5|Task C|2|2024-02-15|false|personal,important";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Validate title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-10"));

        // Validate priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-01-10"));

        // Validate date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date"));

        // Validate tag normalization
        List<Main.TaskView> normTagTasks = api.list(null, 2, 4, "PERSONAL", null, null, null);
        assertEquals("personal,important", normTagTasks.get(0).getTagsCsv());
    }
}