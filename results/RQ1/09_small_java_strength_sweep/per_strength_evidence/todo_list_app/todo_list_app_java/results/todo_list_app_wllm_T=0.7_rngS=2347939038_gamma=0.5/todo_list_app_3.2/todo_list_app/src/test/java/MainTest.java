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
        Main.main(new String[]{}); // Ensure main is called first
        this.api = new Main.API();
        this.api.reset();

        // Creating tasks
        this.taskA = new Main.Task(
                this.api.create("Task A", 3, "2024-01-10", "Work", "Urgent"),
                "Task A", false, 3,
                LocalDate.of(2024, 1, 10),
                new TreeSet<>(Arrays.asList("work", "urgent"))
        );

        this.taskB = new Main.Task(
                this.api.create("Task B", 5, null, "Home"),
                "Task B", false, 5,
                null,
                new TreeSet<>(Arrays.asList("home"))
        );

        this.taskC = new Main.Task(
                this.api.create("Task C", 2, "2024-02-15", "School", "Study"),
                "Task C", false, 2,
                LocalDate.of(2024, 2, 15),
                new TreeSet<>(Arrays.asList("school", "study"))
        );
    }

    @Test
    public void testMain() {
        Main.main(new String[]{}); // Ensure main is called first
        assertTrue(true, "Main method executed successfully");
    }

    @Test
    public void testCreateValidTasks() {
        assertEquals(this.taskA.getId(), 1);
        assertEquals(this.taskB.getId(), 2);
        assertEquals(this.taskC.getId(), 3);
    }

    @Test
    public void testCreateInvalidPriorityAndTitle() {
        // Invalid priority
        assertThrows(IllegalArgumentException.class, () -> this.api.create("Valid Title", 6, "2024-01-11", "Tag1"));
        // Empty title
        assertThrows(IllegalArgumentException.class, () -> this.api.create("   ", 3, "2024-01-11", "Tag1"));
        // Null title
        assertThrows(IllegalArgumentException.class, () -> this.api.create(null, 3, "2024-01-11", "Tag1"));
        // Blank title
        assertThrows(IllegalArgumentException.class, () -> this.api.create("     ", 3, "2024-01-11", "Tag1"));
        // Invalid due date format
        assertThrows(IllegalArgumentException.class, () -> this.api.create("Valid Title", 3, "invalid-date", "Tag1"));
    }

    @Test
    public void testEditTasks() {
        // Edit existing task with new title and due date
        this.api.edit(this.taskA.getId(), "Updated Task A", null, "2024-02-01");
        Main.Task updatedTaskA = this.api.repository.findById(this.taskA.getId()).get();
        assertEquals(updatedTaskA.getTitle(), "Updated Task A");
        assertEquals(updatedTaskA.getDueDate(), LocalDate.of(2024, 2, 1));

        // Edit existing task with new priority
        this.api.edit(this.taskB.getId(), null, 4, null);
        Main.Task updatedTaskB = this.api.repository.findById(this.taskB.getId()).get();
        assertEquals(updatedTaskB.getPriority(), 4);

        // Edit existing task with new tags
        this.api.edit(this.taskC.getId(), null, null, null, "NewTag1", "NewTag2");
        Main.Task updatedTaskC = this.api.repository.findById(this.taskC.getId()).get();
        assertEquals(updatedTaskC.getTags(), new TreeSet<>(Arrays.asList("school", "study", "newtag1", "newtag2")));

        // Edit non-existent task
        assertThrows(IllegalArgumentException.class, () -> this.api.edit(999, "Non-existent task", null, null));
    }

    @Test
    public void testDeleteTasks() {
        this.api.delete(this.taskA.getId());
        Optional<Main.Task> deletedTaskA = this.api.repository.findById(this.taskA.getId());
        assertTrue(deletedTaskA.isEmpty());

        this.api.delete(this.taskB.getId());
        Optional<Main.Task> deletedTaskB = this.api.repository.findById(this.taskB.getId());
        assertTrue(deletedTaskB.isEmpty());

        this.api.delete(this.taskC.getId());
        Optional<Main.Task> deletedTaskC = this.api.repository.findById(this.taskC.getId());
        assertTrue(deletedTaskC.isEmpty());

        // Delete non-existent task
        assertThrows(IllegalArgumentException.class, () -> this.api.delete(999));
    }

    @Test
    public void testSetCompletedTasks() {
        this.api.setCompleted(this.taskA.getId(), true);
        Main.Task updatedTaskA = this.api.repository.findById(this.taskA.getId()).get();
        assertTrue(updatedTaskA.isCompleted());

        this.api.setCompleted(this.taskB.getId(), false);
        Main.Task updatedTaskB = this.api.repository.findById(this.taskB.getId()).get();
        assertFalse(updatedTaskB.isCompleted());

        // Complete non-existent task
        assertThrows(IllegalArgumentException.class, () -> this.api.setCompleted(999, true));
    }

    @Test
    public void testFilterAndSortingTasks() {
        // List tasks by completed
        List<Main.TaskView> filteredByCompletedFalse = this.api.list(false, null, null, null, null, null, null);
        assertEquals(filteredByCompletedFalse.size(), 3); // A, B, C are not completed yet

        // List tasks by completed and due before 2024-02-01 (inclusive)
        List<Main.TaskView> filteredByDue = this.api.list(null, null, null, null, "2024-02-01", null, null);
        assertEquals(filteredByDue.size(), 2); // A, B are due before 2024-02-01

        // List tasks by completed and due after 2024-01-31 (inclusive)
        List<Main.TaskView> filteredByDueAfter = this.api.list(null, null, null, null, null, "2024-01-31", null);
        assertEquals(filteredByDueAfter.size(), 2); // A, C are due after 2024-01-31

        // List tasks by completed and due range 2024-02-01 to 2024-02-31 (inclusive)
        List<Main.TaskView> filteredByDueRange = this.api.list(null, null, null, null, "2024-02-31", "2024-02-01", null);
        assertEquals(filteredByDueRange.size(), 2); // A, C are within the range 2024-02-01 to 2024-02-31

        // List tasks by completed and priority range 2 to 4 (inclusive)
        List<Main.TaskView> filteredByPriorityRange = this.api.list(null, 2, 4, null, null, null, null);
        assertEquals(filteredByPriorityRange.size(), 2); // A, C are within the priority range 2 to 4

        // List tasks by completed and specific tag "home"
        List<Main.TaskView> filteredByTagHome = this.api.list(null, null, null, "home", null, null, null);
        assertEquals(filteredByTagHome.size(), 1); // Only B contains the tag "home"

        // List tasks by completed and specific tag "study"
        List<Main.TaskView> filteredByTagStudy = this.api.list(null, null, null, "study", null, null, null);
        assertEquals(filteredByTagStudy.size(), 1); // Only C contains the tag "study"

        // List tasks by completed and multiple filters
        List<Main.TaskView> filteredByMultiple = this.api.list(null, 2, 4, "school", "2024-02-31", "2024-02-01", null);
        assertEquals(filteredByMultiple.size(), 1); // Only C matches all filters
    }

    @Test
    public void testSummarizeTasks() {
        // Summarize all tasks
        List<Main.TaskView> allTasks = this.api.list(null, null, null, null, null, null, null);
        String summary = this.api.summarize(allTasks);
        String expectedSummary = 
            "1|Task A|3|2024-01-10|false|work,urgent\n" +
            "2|Task B|5|null|false|home\n" +
            "3|Task C|2|2024-02-15|false|school,study";
        assertEquals(summary, expectedSummary);

        // Summarize with some completed
        this.api.setCompleted(2, true);
        List<Main.TaskView> updatedTasks = this.api.list(null, null, null, null, null, null, null);
        String updatedSummary = this.api.summarize(updatedTasks);
        String expectedUpdatedSummary = 
            "1|Task A|3|2024-01-10|false|work,urgent\n" +
            "2|Task B|5|null|true|home\n" +
            "3|Task C|2|2024-02-15|false|school,study";
        assertEquals(updatedSummary, expectedUpdatedSummary);

        // Summarize with no tasks
        this.api.reset();
        List<Main.TaskView> noTasks = this.api.list(null, null, null, null, null, null, null);
        String emptySummary = this.api.summarize(noTasks);
        assertEquals(emptySummary, "");
    }
}