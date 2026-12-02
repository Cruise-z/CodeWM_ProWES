import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
    }

    @Test
    void testMainMethodReturnsImmediately() {
        // This test ensures that the main method does not block or cause side effects.
        Main.main(new String[]{});
    }

    @Test
    void testCreateTaskWithValidInput() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).stream()
                .filter(tv -> tv.id == id)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Task A", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertTrue(taskView.tagsCsv.contains("work"));
        assertTrue(taskView.tagsCsv.contains("urgent"));
    }

    @Test
    void testCreateTaskWithInvalidPriority() {
        assertThrows(IllegalArgumentException.class, () -> api.create("Task B", 6, null, "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, null, "Home"));
    }

    @Test
    void testCreateTaskWithInvalidTitle() {
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, null, "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, null, "Home"));
    }

    @Test
    void testCreateTaskWithInvalidDate() {
        assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 3, "invalid-date", "Home"));
    }

    @Test
    void testEditTaskWithValidInput() {
        int id = api.create("Initial Title", 2, "2024-02-15", "Home");
        api.edit(id, "Updated Title", 4, "2024-02-20", "Updated", "Tag");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).stream()
                .filter(tv -> tv.id == id)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Updated Title", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-20", taskView.dueIso);
        assertTrue(taskView.tagsCsv.contains("updated"));
        assertTrue(taskView.tagsCsv.contains("tag"));
    }

    @Test
    void testDeleteTask() {
        int id = api.create("Task E", 1, null, "Clean");
        api.delete(id);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().noneMatch(tv -> tv.id == id));
    }

    @Test
    void testSetTaskCompleted() {
        int id = api.create("Task F", 5, null, "Review");
        api.setCompleted(id, true);
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).stream()
                .filter(tv -> tv.id == id)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));
        assertTrue(taskView.completed);

        api.setCompleted(id, false);
        taskView = api.list(null, null, null, null, null, null, null).stream()
                .filter(tv -> tv.id == id)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));
        assertFalse(taskView.completed);
    }

    @Test
    void testFilterTasksByCompleted() {
        int id1 = api.create("Task G1", 3, "2024-03-01", "Meeting");
        int id2 = api.create("Task G2", 4, "2024-03-02", "Call");
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, allTasks.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
    }

    @Test
    void testFilterTasksByTag() {
        int id1 = api.create("Task H1", 2, "2024-04-01", "Documentation");
        int id2 = api.create("Task H2", 3, "2024-04-02", "Documentation", "Review");

        List<Main.TaskView> filteredTasks = api.list(null, null, null, "documentation", null, null, null);
        assertEquals(2, filteredTasks.size());

        List<Main.TaskView> filteredByTagAndPriority = api.list(null, 3, 3, "review", null, null, null);
        assertEquals(1, filteredByTagAndPriority.size());
    }

    @Test
    void testSortTasksByDefaultComparator() {
        api.create("Task I1", 3, "2024-05-01", "Tag1");
        api.create("Task I2", 4, null, "Tag1");
        api.create("Task I3", 4, "2024-04-30", "Tag1");
        api.create("Task I4", 4, "2024-04-30", "Tag1");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task I3", tasks.get(0).title);
        assertEquals("Task I4", tasks.get(1).title);
        assertEquals("Task I1", tasks.get(2).title);
        assertEquals("Task I2", tasks.get(3).title);
    }

    @Test
    void testSummarizeTasks() {
        api.create("Task J1", 3, "2024-06-01", "Tag1", "Tag2");
        api.create("Task J2", 4, null, "Tag1");

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        String expectedSummary = "1|Task J1|3|2024-06-01|false|tag1,tag2\n2|Task J2|4||false|tag1";
        assertEquals(expectedSummary, summary);
    }
}