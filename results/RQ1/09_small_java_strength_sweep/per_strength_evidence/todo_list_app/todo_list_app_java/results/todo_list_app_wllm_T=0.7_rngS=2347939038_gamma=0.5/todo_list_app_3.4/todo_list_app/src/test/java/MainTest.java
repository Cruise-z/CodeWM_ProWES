import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{}); // Initialize the runtime
        api = new Main.API();
        api.reset(); // Ensure clean state for tests
    }

    @Test
    public void testCreateValidTask() {
        int id = api.create("Learn Java", 3, "2024-01-15", "Study", "Important");
        assertTrue(id >= 1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskView = tasks.get(0);
        assertEquals(id, taskView.getId());
        assertEquals("Learn Java", taskView.getTitle());
        assertEquals(false, taskView.isCompleted());
        assertEquals(3, taskView.getPriority());
        assertEquals(LocalDate.of(2024, 1, 15), taskView.getDueDate());
        assertEquals("important,study", taskView.getTagsCsv());
    }

    @Test
    public void testCreateInvalidTaskPriority() {
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-01-15", "Invalid"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 0, "2024-01-15", "Invalid"));
    }

    @Test
    public void testCreateInvalidTaskTitle() {
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-15", "Invalid"));
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-15", "Invalid"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-15", "Invalid"));
    }

    @Test
    public void testCreateInvalidTaskDueDate() {
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 3, "invalid-date", "Invalid"));
        // Null and empty strings should be accepted as null LocalDate values
        api.create("Valid Task with null due date", 2, null);
        api.create("Valid Task with empty due date", 2, "");
    }

    @Test
    public void testEditTask() {
        int id = api.create("Initial Task Title", 2, "2024-02-01", "Initial");
        api.edit(id, "Updated Task Title", 4, "2024-02-02", "Updated");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView updatedTaskView = tasks.get(0);
        assertEquals(id, updatedTaskView.getId());
        assertEquals("Updated Task Title", updatedTaskView.getTitle());
        assertEquals(false, updatedTaskView.isCompleted());
        assertEquals(4, updatedTaskView.getPriority());
        assertEquals(LocalDate.of(2024, 2, 2), updatedTaskView.getDueDate());
        assertEquals("updated", updatedTaskView.getTagsCsv());
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task to be deleted", 3, "2024-02-02", "Temporary");
        List<Main.TaskView> tasksBeforeDeletion = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksBeforeDeletion.size());

        api.delete(id);
        List<Main.TaskView> tasksAfterDeletion = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasksAfterDeletion.size());

        // Deleting a non-existent task should throw an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> api.delete(id));
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Complete me", 2, "2024-02-02", "Action Item");
        List<Main.TaskView> incompleteTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        api.setCompleted(id, true);
        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());

        Main.TaskView completedTaskView = completeTasks.get(0);
        assertEquals(id, completedTaskView.getId());
        assertEquals("Complete me", completedTaskView.getTitle());
        assertEquals(true, completedTaskView.isCompleted());
        assertEquals(LocalDate.of(2024, 2, 2), completedTaskView.getDueDate());
        assertEquals("action item", completedTaskView.getTagsCsv());
    }

    @Test
    public void testFilterByCompleted() {
        int idCompleted = api.create("Completed Task", 2, "2024-02-02", "Done");
        int idPending = api.create("Pending Task", 2, "2024-02-02", "Pending");
        api.setCompleted(idCompleted, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, allTasks.size());
    }

    @Test
    public void testFilterByTag() {
        int idTagA = api.create("Task with Tag A", 2, "2024-02-02", "TagA", "TagB");
        int idTagB = api.create("Task with Tag B", 2, "2024-02-02", "TagB");

        List<Main.TaskView> tasksWithTagA = api.list(null, null, null, "TagA", null, null, null);
        assertEquals(1, tasksWithTagA.size());

        List<Main.TaskView> tasksWithTagB = api.list(null, null, null, "TagB", null, null, null);
        assertEquals(2, tasksWithTagB.size());

        List<Main.TaskView> tasksWithNonExistentTag = api.list(null, null, null, "TagC", null, null, null);
        assertEquals(0, tasksWithNonExistentTag.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        int idLowPriority = api.create("Low Priority", 1, "2024-02-02", "TagA");
        int idMediumPriority = api.create("Medium Priority", 3, "2024-02-02", "TagB");
        int idHighPriority = api.create("High Priority", 5, "2024-02-02", "TagC");

        List<Main.TaskView> lowToMediumPriorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, lowToMediumPriorityTasks.size());

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 6, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());

        List<Main.TaskView> noPriorityMatchTasks = api.list(null, 6, 6, null, null, null, null);
        assertEquals(0, noPriorityMatchTasks.size());

        List<Main.TaskView> allPriorityTasks = api.list(null, 1, 5, null, null, null, null);
        assertEquals(3, allPriorityTasks.size());

        List<Main.TaskView> openPriorityMatchTasks = api.list(null, 2, null, null, null, null);
        assertEquals(2, openPriorityMatchTasks.size());

        List<Main.TaskView> openPriorityMatchTasks2 = api.list(null, null, 4, null, null, null);
        assertEquals(2, openPriorityMatchTasks2.size());
    }

    @Test
    public void testFilterByDueBounds() {
        int idEarlyTask = api.create("Early Task", 2, "2024-02-02", "TagA");
        int idMidTask = api.create("Mid Task", 2, "2024-02-04", "TagB");
        int idLateTask = api.create("Late Task", 2, "2024-02-06", "TagC");

        List<Main.TaskView> withinBoundsTasks = api.list(null, null, null, null, "2024-02-04", "2024-02-04", null);
        assertEquals(1, withinBoundsTasks.size());

        List<Main.TaskView> withinInclusiveBoundsTasks = api.list(null, null, null, null, "2024-02-06", "2024-02-02", null);
        assertEquals(3, withinInclusiveBoundsTasks.size());

        List<Main.TaskView> noBoundsMatchTasks = api.list(null, null, null, null, "2024-02-01", "2024-02-01", null);
        assertEquals(0, noBoundsMatchTasks.size());

        List<Main.TaskView> openBeforeTasks = api.list(null, null, null, null, "2024-02-04", null, null);
        assertEquals(2, openBeforeTasks.size());

        List<Main.TaskView> openAfterTasks = api.list(null, null, null, null, null, "2024-02-04", null);
        assertEquals(2, openAfterTasks.size());
    }

    @Test
    public void testSortingDefault() {
        api.create("First Task", 2, "2024-02-04", "TagA");
        api.create("Second Task", 2, "2024-02-02", "TagB");
        api.create("Third Task", 2, "2024-02-02", "TagC");
        api.create("Fourth Task with null due date", 2, null, "TagD");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals(LocalDate.of(2024, 2, 2), tasks.get(0).getDueDate());
        assertEquals(LocalDate.of(2024, 2, 2), tasks.get(1).getDueDate());
        assertEquals(null, tasks.get(2).getDueDate());
        assertEquals(LocalDate.of(2024, 2, 4), tasks.get(3).getDueDate());
    }

    @Test
    public void testSummary() {
        int idTaskA = api.create("Task A", 2, "2024-02-02", "TagA", "TagB");
        int idTaskB = api.create("Task B", 4, "2024-02-04", "TagB");
        api.setCompleted(idTaskA, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        String expectedSummary = 
            "1|Task A|2|2024-02-02|true|taga,tagb\n" +
            "2|Task B|4|2024-02-04|false|tagb";
        String actualSummary = api.summarize(tasks);
        assertEquals(expectedSummary, actualSummary);
    }
}