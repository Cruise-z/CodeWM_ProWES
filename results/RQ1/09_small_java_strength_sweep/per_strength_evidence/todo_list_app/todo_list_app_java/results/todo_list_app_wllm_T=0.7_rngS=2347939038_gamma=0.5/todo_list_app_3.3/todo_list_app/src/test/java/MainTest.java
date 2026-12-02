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
        assertThrows(IllegalArgumentException.class, () -> this.api.create("Valid Title", 6, "2024-01-11", "Invalid"));
        // Empty title
        assertThrows(IllegalArgumentException.class, () -> this.api.create("", 3, "2024-01-11", "Invalid"));
        // Null title
        assertThrows(IllegalArgumentException.class, () -> this.api.create(null, 3, "2024-01-11", "Invalid"));
        // Invalid due date format
        assertThrows(IllegalArgumentException.class, () -> this.api.create("Valid Title", 3, "invalid-date", "Invalid"));
    }

    @Test
    public void testEditTask() {
        this.api.edit(this.taskA.getId(), "Updated Task A", 4, "2024-02-20", "Updated", "NewTag");
        Main.Task updatedTaskA = this.getTaskById(this.taskA.getId());

        assertEquals(updatedTaskA.getTitle(), "Updated Task A");
        assertEquals(updatedTaskA.getPriority(), 4);
        assertEquals(updatedTaskA.getDueDate(), LocalDate.of(2024, 2, 20));
        assertEquals(updatedTaskA.getTags(), new TreeSet<>(Arrays.asList("updated", "newtag")));
    }

    @Test
    public void testDeleteTask() {
        this.api.delete(this.taskB.getId());
        Optional<Main.Task> taskAfterDeletion = this.getTaskById(this.taskB.getId());

        assertTrue(taskAfterDeletion.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        this.api.setCompleted(this.taskC.getId(), true);
        Main.Task updatedTaskC = this.getTaskById(this.taskC.getId());

        assertTrue(updatedTaskC.isCompleted());
    }

    @Test
    public void testFilterByCompletion() {
        this.api.setCompleted(this.taskB.getId(), true);
        List<Main.TaskView> filteredByIncomplete = this.api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> filteredByComplete = this.api.list(true, null, null, null, null, null, null);

        assertEquals(filteredByIncomplete.size(), 2); // taskA, taskC
        assertEquals(filteredByComplete.size(), 1);   // taskB
    }

    @Test
    public void testFilterByTag() {
        List<Main.TaskView> filteredByTagWork = this.api.list(null, null, null, "work", null, null, null);
        List<Main.TaskView> filteredByTagHome = this.api.list(null, null, null, "home", null, null, null);
        List<Main.TaskView> filteredByTagStudy = this.api.list(null, null, null, "study", null, null, null);

        assertEquals(filteredByTagWork.size(), 1);   // taskA
        assertEquals(filteredByTagHome.size(), 1);   // taskB
        assertEquals(filteredByTagStudy.size(), 1);  // taskC
    }

    @Test
    public void testFilterByPriorityRange() {
        List<Main.TaskView> filteredByPriority1to2 = this.api.list(null, 1, 2, null, null, null, null);
        List<Main.TaskView> filteredByPriority3to5 = this.api.list(null, 3, 5, null, null, null, null);

        assertEquals(filteredByPriority1to2.size(), 1);   // taskC
        assertEquals(filteredByPriority3to5.size(), 2);   // taskA, taskB
    }

    @Test
    public void testFilterByDueBounds() {
        List<Main.TaskView> filteredByDueBefore = this.api.list(null, null, null, null, "2024-02-15", null, null);
        List<Main.TaskView> filteredByDueAfter = this.api.list(null, null, null, null, null, "2024-02-15", null);
        List<Main.TaskView> filteredByDueBetween = this.api.list(null, null, null, null, "2024-02-15", "2024-02-15", null);

        assertEquals(filteredByDueBefore.size(), 2);   // taskA, taskB
        assertEquals(filteredByDueAfter.size(), 2);    // taskB, taskC
        assertEquals(filteredByDueBetween.size(), 1);  // taskC
    }

    @Test
    public void testSortDefault() {
        this.api.setCompleted(this.taskC.getId(), true);
        List<Main.TaskView> sortedTasks = this.api.list(null, null, null, null, null, null, null);
        List<Integer> expectedIdsOrder = Arrays.asList(this.taskB.getId(), this.taskC.getId(), this.taskA.getId());

        List<Integer> actualIdsOrder = sortedTasks.stream()
                                                .map(Main.TaskView::id)
                                                .collect(Collectors.toList());

        assertEquals(actualIdsOrder, expectedIdsOrder); // taskB, taskC, taskA
    }

    @Test
    public void testSummarize() {
        this.api.setCompleted(this.taskC.getId(), true);
        List<Main.TaskView> taskViews = this.api.list(null, null, null, null, null, null, null);
        String summary = this.api.summarize(taskViews);
        String expectedSummary = 
            "2|Task B|5|null|true|home\n" +
            "3|Task C|2|2024-02-15|true|school,study\n" +
            "1|Task A|3|2024-01-10|false|urgent,work";

        assertEquals(summary, expectedSummary);
    }

    private Optional<Main.Task> getTaskById(int id) {
        return this.api.repository.findById(id);
    }
}