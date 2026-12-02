import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateAndListTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(id1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(false, taskA.completed);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals(id2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(false, taskB.completed);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id = api.create("Initial Title", 2, "2024-01-15", "Initial Tag");

        api.edit(id, "Updated Title", 4, "2024-02-15", "Updated Tag");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(id, updatedTask.id);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(false, updatedTask.completed);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-15", updatedTask.dueIso);
        assertEquals("updated tag", updatedTask.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = api.create("Task to Delete", 1, "2024-01-01", "Delete Tag");

        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Complete This Task", 3, "2024-01-12", "Complete Tag");

        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView completedTask = tasks.get(0);
        assertEquals(id, completedTask.id);
        assertEquals("Complete This Task", completedTask.title);
        assertEquals(true, completedTask.completed);
        assertEquals(3, completedTask.priority);
        assertEquals("2024-01-12", completedTask.dueIso);
        assertEquals("complete tag", completedTask.tagsCsv);
    }

    @Test
    void testFilterByCompleted() {
        int id1 = api.create("Completed Task", 4, "2024-02-01", "Completed Tag");
        api.setCompleted(id1, true);
        int id2 = api.create("Pending Task", 2, "2024-02-02", "Pending Tag");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(id2, pendingTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        int id1 = api.create("Task with Tag1", 3, "2024-02-01", "Tag1");
        int id2 = api.create("Task with Tag2", 2, "2024-02-02", "Tag2");

        List<Main.TaskView> tasksWithTag1 = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(1, tasksWithTag1.size());
        assertEquals(id1, tasksWithTag1.get(0).id);

        List<Main.TaskView> tasksWithTag2 = api.list(null, null, null, "tag2", null, null, null);
        assertEquals(1, tasksWithTag2.size());
        assertEquals(id2, tasksWithTag2.get(0).id);
    }

    @Test
    void testFilterByPriorityRange() {
        int id1 = api.create("Low Priority Task", 1, "2024-02-01", "Low");
        int id2 = api.create("High Priority Task", 5, "2024-02-02", "High");

        List<Main.TaskView> lowToMediumTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(1, lowToMediumTasks.size());
        assertEquals(id1, lowToMediumTasks.get(0).id);

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(id2, highPriorityTasks.get(0).id);
    }

    @Test
    void testFilterByDueBounds() {
        int id1 = api.create("Task Due Today", 3, "2024-02-15", "Today");
        int id2 = api.create("Task Due Tomorrow", 2, "2024-02-16", "Tomorrow");

        List<Main.TaskView> tasksOnOrBeforeTomorrow = api.list(null, null, null, null, "2024-02-16", null, null);
        assertEquals(2, tasksOnOrBeforeTomorrow.size());

        List<Main.TaskView> tasksOnOrAfterToday = api.list(null, null, null, null, null, "2024-02-15", null);
        assertEquals(2, tasksOnOrAfterToday.size());

        List<Main.TaskView> tasksBetweenTodayAndTomorrow = api.list(null, null, null, null, "2024-02-16", "2024-02-15", null);
        assertEquals(2, tasksBetweenTodayAndTomorrow.size());

        List<Main.TaskView> tasksOnSpecificDay = api.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(1, tasksOnSpecificDay.size());
        assertEquals(id1, tasksOnSpecificDay.get(0).id);
    }

    @Test
    void testSortTasks() {
        int id1 = api.create("Task A", 3, "2024-02-15", "Tag1");
        int id2 = api.create("Task B", 2, "2024-02-15", "Tag2");
        int id3 = api.create("Task C", 3, null, "Tag3");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());

        assertEquals(id3, sortedTasks.get(0).id); // Null due date comes first
        assertEquals(id2, sortedTasks.get(1).id); // Lower priority comes after higher priority
        assertEquals(id1, sortedTasks.get(2).id); // Higher ID comes after lower ID with same priority and due date
    }

    @Test
    void testSummarizeTasks() {
        int id1 = api.create("Task A", 3, "2024-02-15", "Tag1");
        int id2 = api.create("Task B", 2, "2024-02-16", "Tag2");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals(
                id3 + "|Task C|3||true|tag3\n" +
                id2 + "|Task B|2|2024-02-16|true|tag2\n" +
                id1 + "|Task A|3|2024-02-15|false|tag1",
                summary
        );
    }

    @Test
    void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-02-15", "Tag1");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-02-15", "Tag1");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "Tag1");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}