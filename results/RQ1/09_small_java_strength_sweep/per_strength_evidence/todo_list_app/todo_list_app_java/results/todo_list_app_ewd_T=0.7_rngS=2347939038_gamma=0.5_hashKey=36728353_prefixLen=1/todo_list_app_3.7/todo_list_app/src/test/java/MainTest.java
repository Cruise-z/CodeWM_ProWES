import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main().new API();
        api.reset(); // Ensure clean state before each test
    }

    @Test
    void testReset() {
        int taskId = api.create("Task 1", 3, "2023-01-01");
        api.reset();
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testCreate() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tagA", "tagB");
        int taskId2 = api.create("Task 2", 5, null, "tagB", "tagC");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.stream().filter(task -> task.getId() == taskId1).findFirst().orElse(null);
        Main.TaskView task2 = tasks.stream().filter(task -> task.getId() == taskId2).findFirst().orElse(null);

        assertNotNull(task1);
        assertNotNull(task2);

        assertEquals("Task 1", task1.getTitle());
        assertEquals(3, task1.getPriority());
        assertEquals("2023-01-01", task1.getDueIso());
        assertEquals("taga,tagb", task1.getTagsCsv());

        assertEquals("Task 2", task2.getTitle());
        assertEquals(5, task2.getPriority());
        assertNull(task2.getDueIso());
        assertEquals("tagb,tagc", task2.getTagsCsv());
    }

    @Test
    void testEditValid() {
        int taskId = api.create("Task 1", 3, "2023-01-01");

        api.edit(taskId, "Task 1 Edited", 5, "2023-01-02", "tagX");

        Main.TaskView editedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Task 1 Edited", editedTask.getTitle());
        assertEquals(5, editedTask.getPriority());
        assertEquals("2023-01-02", editedTask.getDueIso());
        assertEquals("tagx", editedTask.getTagsCsv());
    }

    @Test
    void testEditInvalidId() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(-999999999, "Should Fail", 3, null);
        });

        String expectedMessage = "Task not found";
        String actualMessage = exception.getMessage();
        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    void testDeleteValid() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01");
        int taskId2 = api.create("Task 2", 5, null);

        api.delete(taskId1);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView remainingTask = tasks.get(0);
        assertEquals("Task 2", remainingTask.getTitle());
        assertEquals(2, remainingTask.getId());
    }

    @Test
    void testDeleteInvalidId() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(-999999999);
        });

        String expectedMessage = "Task not found";
        String actualMessage = exception.getMessage();
        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    void testSetCompleted() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01");
        int taskId2 = api.create("Task 2", 5, null);

        api.setCompleted(taskId1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView completedTask = tasks.stream().filter(task -> task.getId() == taskId1).findFirst().orElse(null);
        assertNotNull(completedTask);
        assertTrue(completedTask.isCompleted());

        Main.TaskView pendingTask = tasks.stream().filter(task -> task.getId() == taskId2).findFirst().orElse(null);
        assertNotNull(pendingTask);
        assertFalse(pendingTask.isCompleted());
    }

    @Test
    void testFilterByCompleted() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01");
        int taskId2 = api.create("Task 2", 5, null);
        int taskId3 = api.create("Task 3", 4, "2023-01-03", "tagA");

        api.setCompleted(taskId2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals(2, pendingTasks.size());

        assertEquals("Task 2", completedTasks.get(0).getTitle());
        List<String> pendingTitles = pendingTasks.stream().map(Main.TaskView::getTitle).collect(Collectors.toList());
        assertTrue(pendingTitles.containsAll(Arrays.asList("Task 1", "Task 3")));
    }

    @Test
    void testFilterByTag() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tagA", "tagB");
        int taskId2 = api.create("Task 2", 5, null, "tagB", "tagC");
        int taskId3 = api.create("Task 3", 4, "2023-01-03", "tagD");

        List<Main.TaskView> tasksWithTagB = api.list(null, null, null, "tagB", null, null, null);
        List<Main.TaskView> tasksWithUnknownTag = api.list(null, null, null, "tagZ", null, null, null);

        assertEquals(2, tasksWithTagB.size());
        List<String> tasksWithBIds = tasksWithTagB.stream().map(Main.TaskView::getId).map(String::valueOf).collect(Collectors.toList());
        assertTrue(tasksWithBIds.containsAll(Arrays.asList(String.valueOf(taskId1), String.valueOf(taskId2))));

        assertEquals(0, tasksWithUnknownTag.size());
    }

    @Test
    void testFilterByPriorityRange() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01");
        int taskId2 = api.create("Task 2", 5, null);
        int taskId3 = api.create("Task 3", 4, "2023-01-03", "tagA");

        List<Main.TaskView> tasksWithPriority3to5 = api.list(null, 3, 5, null, null, null, null);
        List<Main.TaskView> tasksWithPriorityAbove3 = api.list(null, 4, null, null, null, null, null);
        List<Main.TaskView> tasksWithPriorityBelow5 = api.list(null, null, 4, null, null, null, null);

        assertEquals(3, tasksWithPriority3to5.size());
        List<String> tasksWithPriority3to5Titles = tasksWithPriority3to5.stream().map(Main.TaskView::getTitle).collect(Collectors.toList());
        assertTrue(tasksWithPriority3to5Titles.containsAll(Arrays.asList("Task 1", "Task 2", "Task 3")));

        assertEquals(2, tasksWithPriorityAbove3.size());
        List<String> tasksWithPriorityAbove3Titles = tasksWithPriorityAbove3.stream().map(Main.TaskView::getTitle).collect(Collectors.toList());
        assertTrue(tasksWithPriorityAbove3Titles.containsAll(Arrays.asList("Task 2", "Task 3")));

        assertEquals(2, tasksWithPriorityBelow5.size());
        List<String> tasksWithPriorityBelow5Titles = tasksWithPriorityBelow5.stream().map(Main.TaskView::getTitle).collect(Collectors.toList());
        assertTrue(tasksWithPriorityBelow5Titles.containsAll(Arrays.asList("Task 1", "Task 3")));
    }

    @Test
    void testFilterByDueDates() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01");
        int taskId2 = api.create("Task 2", 5, "2023-01-02");
        int taskId3 = api.create("Task 3", 4, "2023-01-04");

        List<Main.TaskView> tasksBetweenJan1AndJan2 = api.list(null, null, null, null, "2023-01-02", "2023-01-02", null);
        List<Main.TaskView> tasksOnOrBeforeJan3 = api.list(null, null, null, null, "2023-01-03", null, null);
        List<Main.TaskView> tasksOnOrAfterJan2 = api.list(null, null, null, null, null, "2023-01-02", null);

        assertEquals(1, tasksBetweenJan1AndJan2.size());
        assertEquals("Task 2", tasksBetweenJan1AndJan2.get(0).getTitle());

        assertEquals(3, tasksOnOrBeforeJan3.size());
        List<String> tasksOnOrBeforeJan3Titles = tasksOnOrBeforeJan3.stream().map(Main.TaskView::getTitle).collect(Collectors.toList());
        assertTrue(tasksOnOrBeforeJan3Titles.containsAll(Arrays.asList("Task 1", "Task 2", "Task 3")));

        assertEquals(3, tasksOnOrAfterJan2.size());
        List<String> tasksOnOrAfterJan2Titles = tasksOnOrAfterJan2.stream().map(Main.TaskView::getTitle).collect(Collectors.toList());
        assertTrue(tasksOnOrAfterJan2Titles.containsAll(Arrays.asList("Task 2", "Task 3")));
    }

    @Test
    void testDefaultSorting() {
        int taskId1 = api.create("Task 3", 3, "2023-01-04");
        int taskId2 = api.create("Task 2", 5, "2023-01-02");
        int taskId3 = api.create("Task 4", 4, null);
        int taskId4 = api.create("Task 5", 5, "2023-01-04");
        int taskId5 = api.create("Task 1", 5, "2023-01-04");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        List<Integer> expectedOrderOfIds = Arrays.asList(taskId2, taskId1, taskId5, taskId4, taskId3);
        List<Integer> actualOrderOfIds = tasks.stream().map(Main.TaskView::getId).collect(Collectors.toList());

        assertEquals(expectedOrderOfIds, actualOrderOfIds);
    }

    @Test
    void testSummarize() {
        int taskId1 = api.create("Task 3", 3, "2023-01-04", "tagA", "tagB");
        int taskId2 = api.create("Task 2", 5, "2023-01-02");
        int taskId3 = api.create("Task 4", 4, null, "tagB", "tagC");
        int taskId4 = api.create("Task 5", 5, "2023-01-04");
        int taskId5 = api.create("Task 1", 5, "2023-01-04");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.join("\n",
                "2|Task 2|5|2023-01-02|false|tagb",
                "1|Task 3|3|2023-01-04|false|taga,tagb",
                "5|Task 1|5|2023-01-04|false|",
                "4|Task 5|5|2023-01-04|false|",
                "3|Task 4|4|null|false|tagb,tagc"
        );

        assertEquals(expectedSummary, summary);
    }

    private void assertNotNull(Object obj) {
        if (Objects.isNull(obj)) {
            throw new AssertionError("Object was expected not to be null");
        }
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed: Expected condition to be true");
        }
    }

    private void assertFalse(boolean condition) {
        if (condition) {
            throw new AssertionError("Assertion failed: Expected condition to be false");
        }
    }
}