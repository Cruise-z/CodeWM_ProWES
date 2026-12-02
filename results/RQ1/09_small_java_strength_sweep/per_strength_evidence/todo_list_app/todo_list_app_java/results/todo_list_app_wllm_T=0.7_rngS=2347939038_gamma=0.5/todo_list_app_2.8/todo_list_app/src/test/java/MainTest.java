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

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{}); // Call the main method to ensure initialization
        this.api = new Main.API();
        this.api.reset(); // Reset the repository and ID generator before each test
    }

    @Test
    public void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Verify task details
        verifyTask(tasks.get(0), id1, "Task A", false, 3, LocalDate.of(2024, 1, 10), Arrays.asList("urgent", "work"));
        verifyTask(tasks.get(1), id2, "Task B", false, 5, null, Arrays.asList("home"));
    }

    @Test
    public void testEditTask() {
        // Create a task
        int id = api.create("Initial Task", 2, "2024-02-15", "Initial");

        // Edit the task
        api.edit(id, "Updated Task Title", 4, "2024-02-16", "Updated");

        // List tasks to verify changes
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Verify updated task details
        verifyTask(tasks.get(0), id, "Updated Task Title", false, 4, LocalDate.of(2024, 2, 16), Arrays.asList("updated"));
    }

    @Test
    public void testDeleteTask() {
        // Create tasks
        int id1 = api.create("Task C", 2, "2024-02-20");
        int id2 = api.create("Task D", 4, "2024-02-25");

        // Delete a task
        api.delete(id1);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Verify remaining task details
        verifyTask(tasks.get(0), id2, "Task D", false, 4, LocalDate.of(2024, 2, 25), Collections.emptyList());
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int id1 = api.create("Task E", 2, "2024-02-20");
        int id2 = api.create("Task F", 4, "2024-02-25");

        // Mark a task as completed
        api.setCompleted(id1, true);

        // List tasks to verify completion state
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Verify completed task details
        verifyTask(tasks.get(0), id1, "Task E", true, 2, LocalDate.of(2024, 2, 20), Collections.emptyList());
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task G", 2, "2024-02-20", "Tag1");
        api.create("Task H", 4, "2024-02-25", "Tag2");

        // List tasks filtered by tag
        List<Main.TaskView> tasksByTag1 = api.list(null, null, null, "Tag1", null, null, null);
        assertEquals(1, tasksByTag1.size());

        List<Main.TaskView> tasksByTag2 = api.list(null, null, null, "Tag2", null, null, null);
        assertEquals(1, tasksByTag2.size());

        // Verify filtered tasks
        verifyTask(tasksByTag1.get(0), 1, "Task G", false, 2, LocalDate.of(2024, 2, 20), Arrays.asList("tag1"));
        verifyTask(tasksByTag2.get(0), 2, "Task H", false, 4, LocalDate.of(2024, 2, 25), Arrays.asList("tag2"));
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Task I", 2, "2024-02-20");
        api.create("Task J", 4, "2024-02-25");

        // List tasks filtered by priority range
        List<Main.TaskView> tasksInRange = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, tasksInRange.size());

        // Verify filtered tasks
        verifyTask(tasksInRange.get(0), 1, "Task I", false, 2, LocalDate.of(2024, 2, 20), Collections.emptyList());
        verifyTask(tasksInRange.get(1), 2, "Task J", false, 4, LocalDate.of(2024, 2, 25), Collections.emptyList());

        // List tasks filtered by higher priority range
        List<Main.TaskView> tasksInHigherRange = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, tasksInHigherRange.size());

        // Verify filtered tasks
        verifyTask(tasksInHigherRange.get(0), 2, "Task J", false, 4, LocalDate.of(2024, 2, 25), Collections.emptyList());
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Task K", 2, "2024-02-20");
        api.create("Task L", 4, "2024-02-25");

        // List tasks filtered by due date bounds
        List<Main.TaskView> tasksInBounds = api.list(null, null, null, null, "2024-02-25", "2024-02-20", null);
        assertEquals(2, tasksInBounds.size());

        // Verify filtered tasks
        verifyTask(tasksInBounds.get(0), 1, "Task K", false, 2, LocalDate.of(2024, 2, 20), Collections.emptyList());
        verifyTask(tasksInBounds.get(1), 2, "Task L", false, 4, LocalDate.of(2024, 2, 25), Collections.emptyList());

        // List tasks filtered by upper bound date
        List<Main.TaskView> tasksUpperBound = api.list(null, null, null, null, "2024-02-24", null, null);
        assertEquals(1, tasksUpperBound.size());

        // Verify filtered tasks
        verifyTask(tasksUpperBound.get(0), 1, "Task K", false, 2, LocalDate.of(2024, 2, 20), Collections.emptyList());

        // List tasks filtered by lower bound date
        List<Main.TaskView> tasksLowerBound = api.list(null, null, null, null, null, "2024-02-24", null);
        assertEquals(1, tasksLowerBound.size());

        // Verify filtered tasks
        verifyTask(tasksLowerBound.get(0), 2, "Task L", false, 4, LocalDate.of(2024, 2, 25), Collections.emptyList());
    }

    @Test
    public void testSortTasks() {
        // Create tasks
        api.create("Task M", 2, "2024-02-20");
        api.create("Task N", 4, "2024-02-25");
        api.create("Task O", 4, "2024-02-25", "Tag1");
        api.create("Task P", 2, "2024-02-20");

        // List tasks to verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Verify sorted order
        verifyTask(tasks.get(0), 1, "Task M", false, 2, LocalDate.of(2024, 2, 20), Collections.emptyList());
        verifyTask(tasks.get(1), 4, "Task P", false, 2, LocalDate.of(2024, 2, 20), Collections.emptyList());
        verifyTask(tasks.get(2), 2, "Task N", false, 4, LocalDate.of(2024, 2, 25), Collections.emptyList());
        verifyTask(tasks.get(3), 3, "Task O", false, 4, LocalDate.of(2024, 2, 25), Arrays.asList("tag1"));
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        int id1 = api.create("Task Q", 2, "2024-02-20");
        int id2 = api.create("Task R", 4, "2024-02-25", "Tag1");
        api.setCompleted(id2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task Q|2|2024-02-20|false|\n2|Task R|4|2024-02-25|true|tag1";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testInvalidPriority() {
        // Attempt to create a task with an invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-02-30"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 0, "2024-02-30"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", -1, "2024-02-30"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 10, "2024-02-30"));
    }

    @Test
    public void testInvalidTitle() {
        // Attempt to create a task with an invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 2, "2024-02-30"));
        assertThrows(IllegalArgumentException.class, () -> api.create("", 2, "2024-02-30"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 2, "2024-02-30"));
    }

    @Test
    public void testInvalidDate() {
        // Attempt to create a task with an invalid date
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 2, "invalid-date"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 2, "2024-02-30"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 2, "2024-02-31"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 2, "2024-13-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 2, "2024-00-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 2, "2024-02-"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 2, ""));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 2, " "));
    }

    @Test
    public void testNullTags() {
        // Create a task with null tags
        int id = api.create("Task S", 2, "2024-02-30", (String[]) null);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Verify task details
        verifyTask(tasks.get(0), id, "Task S", false, 2, LocalDate.of(2024, 2, 30), Collections.emptyList());
    }

    @Test
    public void testNormalizeTags() {
        // Create a task with duplicate and mixed case tags
        int id = api.create("Task T", 2, "2024-02-30", "Tag1", "Tag2", "tag1", " TAG3 ", "  ", "Tag2 ");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Verify task details
        verifyTask(tasks.get(0), id, "Task T", false, 2, LocalDate.of(2024, 2, 30), Arrays.asList("tag1", "tag2", "tag3"));
    }

    private void verifyTask(Main.TaskView taskView, int id, String title, boolean completed, int priority,
                             LocalDate dueDate, List<String> tags) {
        assertEquals(id, taskView.id);
        assertEquals(title, taskView.title);
        assertEquals(completed, taskView.completed);
        assertEquals(priority, taskView.priority);
        assertEquals(Optional.ofNullable(dueDate).map(LocalDate::toString).orElse(""), taskView.dueIso);
        assertEquals(String.join(",", tags), taskView.tagsCsv);
    }
}