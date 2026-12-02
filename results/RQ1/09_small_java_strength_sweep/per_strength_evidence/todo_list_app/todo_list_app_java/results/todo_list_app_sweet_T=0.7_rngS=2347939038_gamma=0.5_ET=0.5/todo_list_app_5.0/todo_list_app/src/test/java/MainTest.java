import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap and initialize resources
        api = new Main.API();
        api.reset(); // Ensure clean state for each test
    }

    @Test
    void testCreateValidTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        id = api.create("Task B", 5, null, "Home");
        assertEquals(2, id);
    }

    @Test
    void testCreateInvalidTask() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-15");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 2, "invalid-date");
        });
        assertEquals("Invalid date format. Expected: yyyy-MM-dd", exception.getMessage());

        // Empty title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 2, "2024-01-15");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Blank title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 2, "2024-01-15");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    void testEditTask() {
        int id = api.create("Task E", 4, "2024-02-01", "Personal");

        // Edit title and priority
        api.edit(id, "Updated Task E", 2, null);
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task E", updatedTask.title);
        assertEquals(2, updatedTask.priority);

        // Edit due date and tags
        api.edit(id, null, null, "2024-02-15", "Updated", "Tag1");
        updatedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("2024-02-15", updatedTask.dueIso);
        assertEquals("tag1,updated", updatedTask.tagsCsv);

        // Edit non-existent task
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Non-existing Task", 2, null);
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    void testDeleteTask() {
        int id = api.create("Task F", 2, "2024-02-20");
        assertFalse(api.list(null, null, null, null, null, null, null).isEmpty());

        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());

        // Delete non-existent task
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(999);
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Task G", 2, "2024-02-25", "Important");

        // Complete task
        api.setCompleted(id, true);
        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.completed);

        // Incomplete task
        api.setCompleted(id, false);
        completedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertFalse(completedTask.completed);

        // Complete non-existent task
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(999, true);
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    void testFilterByCompleted() {
        int id1 = api.create("Task H", 2, "2024-03-01");
        int id2 = api.create("Task I", 2, "2024-03-02");
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id1, incompleteTasks.get(0).id);

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, allTasks.size());

        List<Main.TaskView> incompleteTasksEmpty = api.list(true, null, null, null, null, null, null);
        assertTrue(incompleteTasksEmpty.isEmpty());
    }

    @Test
    void testFilterByTag() {
        int id1 = api.create("Task J", 2, "2024-03-04", "Office");
        int id2 = api.create("Task K", 2, "2024-03-05", "Office", "Project");

        List<Main.TaskView> officeTasks = api.list(null, null, null, "office", null, null, null);
        assertEquals(2, officeTasks.size());

        List<Main.TaskView> projectTasks = api.list(null, null, null, "project", null, null, null);
        assertEquals(1, projectTasks.size());
        assertEquals(id2, projectTasks.get(0).id);

        List<Main.TaskView> nonExistentTasks = api.list(null, null, null, "NonExistingTag", null, null, null);
        assertTrue(nonExistentTasks.isEmpty());
    }

    @Test
    void testFilterByPriorityRange() {
        int id1 = api.create("Task L", 2, "2024-03-06");
        int id2 = api.create("Task M", 4, "2024-03-07");
        int id3 = api.create("Task N", 4, "2024-03-08");
        int id4 = api.create("Task O", 5, "2024-03-09");

        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals(id1, lowPriorityTasks.get(0).id);

        List<Main.TaskView> middlePriorityTasks = api.list(null, 3, 4, null, null, null, null);
        assertEquals(2, middlePriorityTasks.size());

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(3, highPriorityTasks.size());

        List<Main.TaskView> noPriorityMatchTasks = api.list(null, 6, 6, null, null, null, null);
        assertTrue(noPriorityMatchTasks.isEmpty());
    }

    @Test
    void testFilterByDueBounds() {
        int id1 = api.create("Task P", 2, "2024-03-12");
        int id2 = api.create("Task Q", 2, "2024-03-15");
        int id3 = api.create("Task R", 2, "2024-03-20");

        List<Main.TaskView> withinBoundsTasks = api.list(null, null, null, null, "2024-03-15", "2024-03-15", null);
        assertEquals(1, withinBoundsTasks.size());
        assertEquals(id2, withinBoundsTasks.get(0).id);

        List<Main.TaskView> overlappingBoundsTasks = api.list(null, null, null, null, "2024-03-14", "2024-03-16", null);
        assertEquals(2, overlappingBoundsTasks.size());

        List<Main.TaskView> outsideBoundsTasks = api.list(null, null, null, null, "2024-03-11", "2024-03-11", null);
        assertTrue(outsideBoundsTasks.isEmpty());

        List<Main.TaskView> noDueDateTasks = api.create("Task S", 2, null);
        List<Main.TaskView> allTasksIncludingNullDates = api.list(null, null, null, null, null, null, null);
        assertEquals(4, allTasksIncludingNullDates.size());
    }

    @Test
    void testSortDefault() {
        int id1 = api.create("Task T", 2, "2024-04-01");
        int id2 = api.create("Task U", 4, "2024-04-02");
        int id3 = api.create("Task V", 4, "2024-04-02"); // Same priority but higher id
        int id4 = api.create("Task W", 2, null);
        int id5 = api.create("Task X", 4, "2024-04-02"); // Same priority but even higher id

        List<Main.TaskView> defaultSortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(id4, defaultSortedTasks.get(0).id); // Null due date should be last
        assertEquals(id1, defaultSortedTasks.get(1).id); // Then by ascending due date
        assertEquals(id2, defaultSortedTasks.get(2).id); // Then by descending priority
        assertEquals(id3, defaultSortedTasks.get(3).id); // Then by ascending id
        assertEquals(id5, defaultSortedTasks.get(4).id); // Then by ascending id
    }

    @Test
    void testSummarize() {
        int id1 = api.create("Task Y", 2, "2024-05-01", "Office");
        int id2 = api.create("Task Z", 4, "2024-05-02", "Personal");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals(
                "1|Task Y|2|2024-05-01||office\n2|Task Z|4|2024-05-02|done|personal",
                summary
        );

        // Summarize with empty tasks
        String emptySummary = api.summarize(List.of());
        assertEquals("", emptySummary);
    }
}