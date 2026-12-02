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
        assertEquals(1, id);
    }

    @Test
    void testCreateTaskWithInvalidTitle() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-10"));
    }

    @Test
    void testCreateTaskWithInvalidPriority() {
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10"));
    }

    @Test
    void testCreateTaskWithInvalidDate() {
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date"));
    }

    @Test
    void testEditTaskSuccessfully() {
        int id = api.create("Task A", 3, "2024-01-10");
        api.edit(id, "Updated Task A", 4, "2024-02-15", "UpdatedTag1", "UpdatedTag2");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-15", taskView.dueIso);
        assertTrue(Arrays.asList("updatedtag1", "updatedtag2").containsAll(Arrays.asList(taskView.tagsCsv.split(","))));
    }

    @Test
    void testDeleteTaskSuccessfully() {
        int id = api.create("Task A", 3, "2024-01-10");
        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    void testSetTaskCompletedSuccessfully() {
        int id = api.create("Task A", 3, "2024-01-10");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    void testListTasksFilteredByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10");
        int id2 = api.create("Task B", 4, "2024-02-15");
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, incompleteTasks.size());
        assertEquals(id1, incompleteTasks.get(0).id);
        assertEquals(1, completeTasks.size());
        assertEquals(id2, completeTasks.get(0).id);
    }

    @Test
    void testListTasksFilteredByTag() {
        api.create("Task A", 3, "2024-01-10", "Tag1", "Tag2");
        api.create("Task B", 4, "2024-02-15", "Tag3", "Tag1");

        List<Main.TaskView> filteredTasks = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(2, filteredTasks.size());
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == 1));
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == 2));
    }

    @Test
    void testListTasksFilteredByPriorityRange() {
        api.create("Task A", 3, "2024-01-10");
        api.create("Task B", 4, "2024-02-15");
        api.create("Task C", 5, "2024-02-15");

        List<Main.TaskView> filteredTasks = api.list(null, 3, 4, null, null, null, null);
        assertEquals(2, filteredTasks.size());
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == 1));
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == 2));
    }

    @Test
    void testListTasksFilteredByDueBounds() {
        api.create("Task A", 3, "2024-01-10");
        api.create("Task B", 4, "2024-02-15");
        api.create("Task C", 5, "2024-02-15");

        List<Main.TaskView> filteredTasks = api.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(2, filteredTasks.size());
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == 2));
        assertTrue(filteredTasks.stream().anyMatch(task -> task.id == 3));
    }

    @Test
    void testSortTasksByDefaultComparator() {
        api.create("Task A", 3, "2024-02-15", "Tag1");
        api.create("Task B", 4, "2024-01-10", "Tag2");
        api.create("Task C", 4, "2024-01-10", "Tag3");
        api.create("Task D", 4, null, "Tag4");

        List<Integer> ids = api.list(null, null, null, null, null, null, null)
                             .stream()
                             .map(task -> task.id)
                             .collect(Collectors.toList());

        // Expected order: Task B (2024-01-10, prio 4), Task C (2024-01-10, prio 4), Task D (no due date, prio 4), Task A (2024-02-15, prio 3)
        assertEquals(Arrays.asList(2, 3, 4, 1), ids);
    }

    @Test
    void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Tag1", "Tag2");
        api.create("Task B", 4, "2024-02-15", "Tag3", "Tag1");
        api.setCompleted(2, true);

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        String expectedSummary = "1|Task A|3|2024-01-10|false|tag1,tag2\n2|Task B|4|2024-02-15|true|tag1,tag3";

        assertEquals(expectedSummary, summary);
    }
}