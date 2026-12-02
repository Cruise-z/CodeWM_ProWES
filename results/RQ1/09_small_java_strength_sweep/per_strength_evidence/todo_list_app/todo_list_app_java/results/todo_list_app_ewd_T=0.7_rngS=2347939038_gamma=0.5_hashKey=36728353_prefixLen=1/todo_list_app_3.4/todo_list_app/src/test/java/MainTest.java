import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, id1);
        assertEquals(2, id2);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        verifyTask(tasks, id1, "Task A", 3, "2024-01-10", false, "home,urgent,work");
        verifyTask(tasks, id2, "Task B", 5, null, false, "home");
    }

    @Test
    void testEditTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        api.edit(id1, "Task A Edited", 4, "2024-01-12");
        api.edit(id2, null, null, null, "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        verifyTask(tasks, id1, "Task A Edited", 4, "2024-01-12", false, "work");
        verifyTask(tasks, id2, "Task B", 5, null, false, "home,personal");
    }

    @Test
    void testDeleteTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        api.delete(id1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        verifyTask(tasks, id2, "Task B", 5, null, false, "home");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "Task A", 3, "2024-01-10");
        });

        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    void testSetCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        api.setCompleted(id1, true);

        List<Main.TaskView> tasksCompletedFalse = api.list(Boolean.FALSE, null, null, null, null, null, null);
        List<Main.TaskView> tasksCompletedTrue = api.list(Boolean.TRUE, null, null, null, null, null, null);

        assertEquals(1, tasksCompletedFalse.size());
        verifyTask(tasksCompletedFalse, id2, "Task B", 5, null, false, "home");

        assertEquals(1, tasksCompletedTrue.size());
        verifyTask(tasksCompletedTrue, id1, "Task A", 3, "2024-01-10", true, "work");
    }

    @Test
    void testFilterTasksByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id1, true);

        List<Main.TaskView> tasksCompletedFalse = api.list(Boolean.FALSE, null, null, null, null, null, null);
        List<Main.TaskView> tasksCompletedTrue = api.list(Boolean.TRUE, null, null, null, null, null, null);

        assertEquals(1, tasksCompletedFalse.size());
        verifyTask(tasksCompletedFalse, id2, "Task B", 5, null, false, "home");

        assertEquals(1, tasksCompletedTrue.size());
        verifyTask(tasksCompletedTrue, id1, "Task A", 3, "2024-01-10", true, "work");
    }

    @Test
    void testFilterTasksByTag() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home", "Urgent");
        int id3 = api.create("Task C", 4, "2024-01-09", "Home", "Personal");

        List<Main.TaskView> tasksWithTagHome = api.list(null, null, null, "Home", null, null, null);

        assertEquals(2, tasksWithTagHome.size());
        verifyTask(tasksWithTagHome, id2, "Task B", 5, null, false, "home,urgent");
        verifyTask(tasksWithTagHome, id3, "Task C", 4, "2024-01-09", false, "home,personal");
    }

    @Test
    void testFilterTasksByPriorityRange() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 4, "2024-01-09", "Home", "Personal");

        List<Main.TaskView> tasksWithPriority3to5 = api.list(null, 3, 5, null, null, null, null);

        assertEquals(3, tasksWithPriority3to5.size());
        verifyTask(tasksWithPriority3to5, id1, "Task A", 3, "2024-01-10", false, "work");
        verifyTask(tasksWithPriority3to5, id2, "Task B", 5, null, false, "home");
        verifyTask(tasksWithPriority3to5, id3, "Task C", 4, "2024-01-09", false, "home,personal");
    }

    @Test
    void testFilterTasksByDueDateBounds() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, "2023-12-31", "Home");
        int id3 = api.create("Task C", 4, "2024-01-09", "Home", "Personal");

        List<Main.TaskView> tasksWithDueDateBetween = api.list(null, null, null, null, "2024-01-09", "2024-01-10", null);

        assertEquals(2, tasksWithDueDateBetween.size());
        verifyTask(tasksWithDueDateBetween, id1, "Task A", 3, "2024-01-10", false, "work");
        verifyTask(tasksWithDueDateBetween, id3, "Task C", 4, "2024-01-09", false, "home,personal");
    }

    @Test
    void testSortTasksDefaultOrder() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 4, "2024-01-09", "Home", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        verifyTask(tasks, id3, "Task C", 4, "2024-01-09", false, "home,personal");
        verifyTask(tasks, id1, "Task A", 3, "2024-01-10", false, "work");
        verifyTask(tasks, id2, "Task B", 5, null, false, "home");
    }

    @Test
    void testSummarizeTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 4, "2024-01-09", "Home", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("1|Task A|3|2024-01-10|false|work%n" +
                                               "3|Task C|4|2024-01-09|false|home,personal%n" +
                                               "2|Task B|5||false|home");

        assertEquals(expectedSummary, summary);
    }

    private void verifyTask(List<Main.TaskView> tasks, int id, String title, int priority,
                           String dueIso, boolean completed, String tagsCsv) {
        Main.TaskView task = tasks.stream()
                                  .filter(t -> t.id == id)
                                  .findFirst()
                                  .orElseThrow(() -> new AssertionError("Task not found with id: " + id));

        assertEquals(title, task.title, "Title mismatch");
        assertEquals(priority, task.priority, "Priority mismatch");
        assertEquals(dueIso == null ? null : LocalDate.parse(dueIso), task.dueIso == null ? null : LocalDate.parse(task.dueIso), "Due Iso mismatch");
        assertEquals(completed, task.completed, "Completion status mismatch");
        assertEquals(tagsCsv, task.tagsCsv, "Tags CSV mismatch");
    }
}