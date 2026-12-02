import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]); // Initialize the application
        api = new Main.API();
        api.reset(); // Ensure a clean state
    }

    @Test
    void testCreateTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(1, taskA.getId());
        assertEquals("Task A", taskA.getTitle());
        assertEquals(false, taskA.isCompleted());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());
        assertEquals("urgent,work", taskA.getTagsCsv());

        Main.TaskView taskB = tasks.get(1);
        assertEquals(2, taskB.getId());
        assertEquals("Task B", taskB.getTitle());
        assertEquals(false, taskB.isCompleted());
        assertEquals(5, taskB.getPriority());
        assertEquals(null, taskB.getDueIso());
        assertEquals("home", taskB.getTagsCsv());
    }

    @Test
    void testEditTask() {
        int id = api.create("Initial Title", 2, "2023-01-01", "Tag1");

        api.edit(id, "Updated Title", 4, "2023-02-01", "Tag2");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Title", task.getTitle());
        assertEquals(4, task.getPriority());
        assertEquals("2023-02-01", task.getDueIso());
        assertEquals("tag2", task.getTagsCsv());
    }

    @Test
    void testDeleteTask() {
        int id = api.create("Task to Delete", 1, "2023-03-01", "Delete");

        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Task C", 3, "2023-04-01", "Complete");

        api.setCompleted(id, true);

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(true, task.isCompleted());
    }

    @Test
    void testFilterByCompleted() {
        int id1 = api.create("Task 1", 3, "2023-05-01", "Filter");
        int id2 = api.create("Task 2", 3, "2023-05-02", "Filter");

        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, completedTasks.get(0).getId());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(2, pendingTasks.get(0).getId());
    }

    @Test
    void testFilterByTag() {
        int id1 = api.create("Task 1", 3, "2023-06-01", "TagA", "TagB");
        int id2 = api.create("Task 2", 3, "2023-06-02", "TagB", "TagC");

        List<Main.TaskView> tasksWithTagB = api.list(null, null, null, "tagb", null, null, null);
        assertEquals(2, tasksWithTagB.size());

        List<Main.TaskView> tasksWithTagA = api.list(null, null, null, "taga", null, null, null);
        assertEquals(1, tasksWithTagA.size());
        assertEquals(1, tasksWithTagA.get(0).getId());

        List<Main.TaskView> tasksWithTagC = api.list(null, null, null, "tagc", null, null, null);
        assertEquals(1, tasksWithTagC.size());
        assertEquals(2, tasksWithTagC.get(0).getId());
    }

    @Test
    void testFilterByPriorityRange() {
        api.create("Task 1", 1, "2023-07-01");
        api.create("Task 2", 3, "2023-07-02");
        api.create("Task 3", 5, "2023-07-03");

        List<Main.TaskView> tasksWithPriorityBetween2And4 = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, tasksWithPriorityBetween2And4.size());
        assertEquals(2, tasksWithPriorityBetween2And4.get(0).getId());

        List<Main.TaskView> tasksWithPriorityAbove3 = api.list(null, 4, null, null, null, null, null);
        assertEquals(1, tasksWithPriorityAbove3.size());
        assertEquals(3, tasksWithPriorityAbove3.get(0).getId());

        List<Main.TaskView> tasksWithPriorityBelow4 = api.list(null, null, 3, null, null, null, null);
        assertEquals(2, tasksWithPriorityBelow4.size());
    }

    @Test
    void testFilterByDueBounds() {
        api.create("Task 1", 3, "2023-08-01");
        api.create("Task 2", 3, "2023-08-02");
        api.create("Task 3", 3, "2023-08-03");

        List<Main.TaskView> tasksDueOnOrAfterAugust1 = api.list(null, null, null, null, null, "2023-08-01", null);
        assertEquals(3, tasksDueOnOrAfterAugust1.size());

        List<Main.TaskView> tasksDueOnOrBeforeAugust2 = api.list(null, null, null, null, "2023-08-02", null, null);
        assertEquals(2, tasksDueOnOrBeforeAugust2.size());

        List<Main.TaskView> tasksDueBetweenAugust2AndAugust3 = api.list(null, null, null, null, "2023-08-03", "2023-08-02", null);
        assertEquals(1, tasksDueBetweenAugust2AndAugust3.size());
        assertEquals(2, tasksDueBetweenAugust2AndAugust3.get(0).getId());
    }

    @Test
    void testSorting() {
        api.create("Task 1", 3, "2023-09-01", "Tag");
        api.create("Task 2", 3, null, "Tag");
        api.create("Task 3", 5, "2023-09-02", "Tag");
        api.create("Task 4", 5, "2023-09-02", "Tag");
        api.create("Task 5", 2, "2023-09-01", "Tag");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(5, tasks.size());
        assertEquals(2, tasks.get(0).getId()); // null due date comes last
        assertEquals(3, tasks.get(1).getId()); // highest due date and highest priority
        assertEquals(4, tasks.get(2).getId()); // same due date and priority as task 3, but higher ID
        assertEquals(1, tasks.get(3).getId()); // same due date as task 5 but higher priority
        assertEquals(5, tasks.get(4).getId()); // same due date and priority as task 1 but lower ID
    }

    @Test
    void testSummarize() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("1|Task A|3|2024-01-10|false|urgent,work\n" +
                                              "2|Task B|5|null|false|home");
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-01-01")); // Empty title
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2023-01-01")); // Invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2023-01-01")); // Invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date")); // Invalid date format
    }
}