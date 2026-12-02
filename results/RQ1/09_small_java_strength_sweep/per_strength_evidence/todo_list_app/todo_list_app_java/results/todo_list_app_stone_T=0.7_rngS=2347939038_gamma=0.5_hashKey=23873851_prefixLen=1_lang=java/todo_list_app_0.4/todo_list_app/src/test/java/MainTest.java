import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateValidTask() {
        int taskId = api.create("Sample Task", 3, "2023-10-01", "work", "important");
        assertNotNull(taskId);
        assertTrue(taskId > 0);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Sample Task", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-10-01", taskView.dueIso);
        assertEquals("important,work", taskView.tagsCsv);
    }

    @Test
    public void testCreateInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority Task", 6, "2023-10-01", "work");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());
    }

    @Test
    public void testCreateInvalidTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-10-01", "work");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());
    }

    @Test
    public void testCreateInvalidDueDate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 3, "invalid-date", "work");
        });
        assertEquals("Due date must be in ISO format (yyyy-MM-dd).", exception.getMessage());
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 3, "2023-10-01", "work");
        api.edit(taskId, "Updated Title", 4, "2023-10-15", "urgent");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Updated Title", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-10-15", taskView.dueIso);
        assertEquals("urgent", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 3, "2023-10-01", "work");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete Me", 3, "2023-10-01", "work");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(taskId, taskView.id);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        int completedTaskId = api.create("Completed Task", 3, "2023-10-01", "work");
        api.setCompleted(completedTaskId, true);
        int incompleteTaskId = api.create("Incomplete Task", 2, "2023-10-02", "home");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(completedTaskId, completedTasks.get(0).id);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(incompleteTaskId, incompleteTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        int taskWithTagId = api.create("Task with Tag", 3, "2023-10-01", "work", "urgent");
        int taskWithoutTagId = api.create("Task without Tag", 2, "2023-10-02", "home");

        List<Main.TaskView> tasksWithWorkTag = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, tasksWithWorkTag.size());
        assertEquals(taskWithTagId, tasksWithWorkTag.get(0).id);

        List<Main.TaskView> tasksWithUrgentTag = api.list(null, null, null, "urgent", null, null, null);
        assertEquals(1, tasksWithUrgentTag.size());
        assertEquals(taskWithTagId, tasksWithUrgentTag.get(0).id);

        List<Main.TaskView> tasksWithoutHomeTag = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, tasksWithoutHomeTag.size());
        assertEquals(taskWithoutTagId, tasksWithoutHomeTag.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        int lowPriorityTaskId = api.create("Low Priority Task", 1, "2023-10-01", "work");
        int highPriorityTaskId = api.create("High Priority Task", 5, "2023-10-02", "home");

        List<Main.TaskView> tasksWithPriority1To3 = api.list(null, 1, 3, null, null, null, null);
        assertEquals(1, tasksWithPriority1To3.size());
        assertEquals(lowPriorityTaskId, tasksWithPriority1To3.get(0).id);

        List<Main.TaskView> tasksWithPriority3To5 = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, tasksWithPriority3To5.size());

        List<Main.TaskView> tasksWithPriority4To5 = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, tasksWithPriority4To5.size());
        assertEquals(highPriorityTaskId, tasksWithPriority4To5.get(0).id);
    }

    @Test
    public void testFilterByDueBounds() {
        int taskBeforeBoundsId = api.create("Task Before Bounds", 3, "2023-09-01", "work");
        int taskWithinBoundsId = api.create("Task Within Bounds", 3, "2023-10-01", "home");
        int taskAfterBoundsId = api.create("Task After Bounds", 3, "2023-11-01", "urgent");

        List<Main.TaskView> tasksWithinBounds = api.list(null, null, null, null, "2023-10-31", "2023-10-01", null);
        assertEquals(1, tasksWithinBounds.size());
        assertEquals(taskWithinBoundsId, tasksWithinBounds.get(0).id);

        List<Main.TaskView> tasksOnDueDate = api.list(null, null, null, null, "2023-10-01", "2023-10-01", null);
        assertEquals(1, tasksOnDueDate.size());
        assertEquals(taskWithinBoundsId, tasksOnDueDate.get(0).id);

        List<Main.TaskView> tasksWithNullDueDate = api.create("Task Without Due Date", 3, null, "personal");
        List<Main.TaskView> tasksWithNullDueDateFiltered = api.list(null, null, null, null, "2023-12-31", "2023-01-01", null);
        assertEquals(1, tasksWithNullDueDateFiltered.size());
        assertEquals(tasksWithNullDueDate, tasksWithNullDueDateFiltered.get(0).id);
    }

    @Test
    public void testSortTasks() {
        int task1Id = api.create("Task 1", 3, "2023-10-01", "work");
        int task2Id = api.create("Task 2", 2, "2023-10-02", "home");
        int task3Id = api.create("Task 3", 3, "2023-10-01", "urgent");
        int task4Id = api.create("Task 4", 3, null, "personal");

        List<Main.TaskView> tasksDefaultSort = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasksDefaultSort.size());
        assertEquals(task4Id, tasksDefaultSort.get(0).id); // Null due dates last
        assertEquals(task1Id, tasksDefaultSort.get(1).id); // Lower priority than task3
        assertEquals(task3Id, tasksDefaultSort.get(2).id); // Same due date, higher priority
        assertEquals(task2Id, tasksDefaultSort.get(3).id); // Latest due date

        List<Main.TaskView> tasksCustomSort = api.list(null, null, null, null, null, null, "priority,id");
        assertEquals(4, tasksCustomSort.size());
        assertEquals(task2Id, tasksCustomSort.get(0).id); // Lowest priority
        assertEquals(task1Id, tasksCustomSort.get(1).id); // Same priority, lower id
        assertEquals(task3Id, tasksCustomSort.get(2).id); // Same priority, higher id
        assertEquals(task4Id, tasksCustomSort.get(3).id); // Same priority, highest id
    }

    @Test
    public void testSummarizeTasks() {
        int task1Id = api.create("Task 1", 3, "2023-10-01", "work");
        int task2Id = api.create("Task 2", 2, "2023-10-02", "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("%d|Task 1|3|2023-10-01|false|work%n%d|Task 2|2|2023-10-02|false|home", task1Id, task2Id);
        assertEquals(expectedSummary, summary);
    }
}