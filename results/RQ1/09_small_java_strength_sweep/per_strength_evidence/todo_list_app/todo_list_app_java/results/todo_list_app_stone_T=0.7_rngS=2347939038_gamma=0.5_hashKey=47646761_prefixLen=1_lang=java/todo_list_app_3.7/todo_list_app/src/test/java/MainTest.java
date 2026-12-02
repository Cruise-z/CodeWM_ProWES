import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testMainDoesNothing() {
        Main.main(new String[]{});
    }

    @Test
    void testCreateWithValidInput() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);
        verifyTask(taskId, "Task A", 3, "2024-01-10", false, Set.of("work", "urgent"));

        taskId = api.create("Task B", 5, null, "Home");
        assertEquals(2, taskId);
        verifyTask(taskId, "Task B", 5, null, false, Set.of("home"));
    }

    @Test
    void testEditWithValidInput() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.edit(taskId, "Task A Updated", 5, "2024-01-11", "Updated", "Tag2");
        verifyTask(taskId, "Task A Updated", 5, "2024-01-11", false, Set.of("updated", "tag2"));

        api.edit(taskId, null, null, null, "Tag3", "Tag4");
        verifyTask(taskId, "Task A Updated", 5, "2024-01-11", false, Set.of("updated", "tag2", "tag3", "tag4"));

        api.edit(taskId, "Task A Final Update", null, null, "Tag5");
        verifyTask(taskId, "Task A Final Update", 5, "2024-01-11", false, Set.of("updated", "tag2", "tag3", "tag4", "tag5"));
    }

    @Test
    void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.delete(taskId);
        assertFalse(api.repository.all().stream().anyMatch(t -> t.getId() == taskId));
    }

    @Test
    void testSetCompletedTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.setCompleted(taskId, true);
        verifyTask(taskId, "Task A", 3, "2024-01-10", true, Set.of("work", "urgent"));

        api.setCompleted(taskId, false);
        verifyTask(taskId, "Task A", 3, "2024-01-10", false, Set.of("work", "urgent"));
    }

    @Test
    void testFilterByCompleted() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 5, "2024-01-09", "Shopping");
        api.create("Task D", 5, "2024-01-09", "Entertainment");

        api.setCompleted(2, true);
        api.setCompleted(4, true);

        List<Main.TaskView> completedTasks = api.list(Boolean.TRUE, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);  // Task B
        assertEquals(4, completedTasks.get(1).id);  // Task D
    }

    @Test
    void testFilterByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent", "Meeting");
        api.create("Task B", 5, null, "Home", "Chores");
        api.create("Task C", 5, "2024-01-09", "Shopping");
        api.create("Task D", 5, "2024-01-09", "Entertainment", "Movies");
        api.create("Task E", 5, "2024-01-09", "Entertainment", "Board games");

        List<Main.TaskView> taggedTasks = api.list(null, null, null, "meeting", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals(1, taggedTasks.get(0).id);  // Task A

        taggedTasks = api.list(null, null, null, "entertainment", null, null, null);
        assertEquals(2, taggedTasks.size());
    }

    @Test
    void testFilterByPriorityRange() {
        api.create("Task A", 1, "2024-01-10", "Work", "Urgent", "Meeting");
        api.create("Task B", 5, null, "Home", "Chores");
        api.create("Task C", 5, "2024-01-09", "Shopping");
        api.create("Task D", 5, "2024-01-09", "Entertainment", "Movies");
        api.create("Task E", 5, "2024-01-09", "Entertainment", "Board games");

        List<Main.TaskView> priorityTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(4, priorityTasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        api.create("Task A", 1, "2024-01-01", "Work", "Urgent", "Meeting");
        api.create("Task B", 5, "2024-01-01", "Home", "Chores");
        api.create("Task C", 5, "2024-01-09", "Shopping");
        api.create("Task D", 5, "2024-01-09", "Entertainment", "Movies");
        api.create("Task E", 5, null, "Entertainment", "Board games");

        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-09", "2024-01-09", null);
        assertEquals(2, dueTasks.size());
    }

    @Test
    void testSortTasks() {
        api.create("Task A", 5, "2024-01-09", "Work", "Urgent", "Meeting");
        api.create("Task B", 5, "2024-01-09", "Work", "Chores");
        api.create("Task C", 5, null, "Shopping");
        api.create("Task D", 5, "2024-01-09", "Entertainment", "Movies");
        api.create("Task E", 5, "2024-01-09", "Entertainment", "Board games");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        assertEquals(5, sortedTasks.size());
        assertEquals("2024-01-09", sortedTasks.get(0).dueIso);
        assertEquals("2024-01-09", sortedTasks.get(1).dueIso);
        assertEquals("2024-01-09", sortedTasks.get(2).dueIso);
        assertEquals("2024-01-09", sortedTasks.get(3).dueIso);
        assertNull(sortedTasks.get(4).dueIso);
        assertEquals(4, sortedTasks.get(0).id); // Task D, highest priority among same due dates
        assertEquals(5, sortedTasks.get(1).id); // Task E, next highest priority
        assertEquals(1, sortedTasks.get(2).id); // Task A, next
        assertEquals(2, sortedTasks.get(3).id); // Task B, next
        assertEquals(3, sortedTasks.get(4).id); // Task C, no due date
    }

    @Test
    void testSummarizeTasks() {
        api.create("Task A", 5, "2024-01-09", "Work", "Urgent", "Meeting");
        api.create("Task B", 5, "2024-01-09", "Work", "Chores");
        api.create("Task C", 5, null, "Shopping");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.join("\n",
            "1|Task A|5|2024-01-09|false|meeting,urgent,work",
            "2|Task B|5|2024-01-09|false|work,chores",
            "3|Task C|5|null|false|shopping"
        );
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testResetFunctionality() {
        api.create("Task A", 5, "2024-01-09", "Work", "Urgent", "Meeting");

        api.reset();
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 5, "invalid-date"));

        int taskId = api.create("Task A", 5, "2024-01-01");

        assertThrows(NullPointerException.class, () -> api.edit(taskId, null, 6, "invalid-date"));

        api.edit(taskId, "Task A", null, null, "invalid-tag");

        api.edit(taskId, null, 5, null, "Tag A", "", "   ", null);

        assertThrows(NullPointerException.class, () -> api.edit(-1, "Task A", 5, null, "Tag A"));
    }

    private void verifyTask(int id, String title, int priority, String dueIso, boolean completed, Set<String> tags) {
        Optional<Main.Task> optionalTask = api.repository.findById(id);
        assertTrue(optionalTask.isPresent());

        Main.Task task = optionalTask.get();
        assertEquals(title, task.getTitle());
        assertEquals(priority, task.getPriority());
        assertEquals(dueIso == null ? null : LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE), task.getDueDate());
        assertEquals(completed, task.isCompleted());
        assertEquals(tags, task.getTags());
    }
}