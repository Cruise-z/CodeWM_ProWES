import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    void setUp() {
        Main.API.reset();
    }

    @Test
    void testMain() {
        // This method is the entry point. It does nothing except initializing.
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    void testCreateValidTask() {
        int taskId = Main.API.create("Sample Task", 3, "2023-01-01", "work", "urgent");

        List<Main.TaskView> taskViews = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(1, taskViews.size());
        assertEquals(taskId, taskViews.get(0).id);
        assertEquals("Sample Task", taskViews.get(0).title);
        assertEquals(3, taskViews.get(0).priority);
        assertEquals("2023-01-01", taskViews.get(0).dueIso);
        assertEquals("urgent,work", taskViews.get(0).tagsCsv);
        assertFalse(taskViews.get(0).completed);
    }

    @Test
    void testEditTask() {
        int taskId = Main.API.create("Initial Title", 1, null, "tag1");

        Main.API.edit(taskId, "Updated Title", 5, "2023-01-01", "tag2");

        List<Main.TaskView> taskViews = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(1, taskViews.size());
        assertEquals(taskId, taskViews.get(0).id);
        assertEquals("Updated Title", taskViews.get(0).title);
        assertEquals(5, taskViews.get(0).priority);
        assertEquals("2023-01-01", taskViews.get(0).dueIso);
        assertEquals("tag1,tag2", taskViews.get(0).tagsCsv);
        assertFalse(taskViews.get(0).completed);
    }

    @Test
    void testDeleteTask() {
        int taskId = Main.API.create("TaskToDelete", 2, null);

        assertNotNull(Main.API.list(null, null, null, null, null, null, null));

        Main.API.delete(taskId);

        List<Main.TaskView> taskViews = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(0, taskViews.size());
    }

    @Test
    void testSetCompleted() {
        int taskId = Main.API.create("Incomplete Task", 5, null);

        List<Main.TaskView> taskViewsBefore = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(1, taskViewsBefore.size());
        assertEquals(taskId, taskViewsBefore.get(0).id);
        assertEquals("Incomplete Task", taskViewsBefore.get(0).title);
        assertEquals(5, taskViewsBefore.get(0).priority);
        assertNull(taskViewsBefore.get(0).dueIso);
        assertEquals("", taskViewsBefore.get(0).tagsCsv);
        assertFalse(taskViewsBefore.get(0).completed);

        Main.API.setCompleted(taskId, true);

        List<Main.TaskView> taskViewsAfter = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(1, taskViewsAfter.size());
        assertEquals(taskId, taskViewsAfter.get(0).id);
        assertEquals("Incomplete Task", taskViewsAfter.get(0).title);
        assertEquals(5, taskViewsAfter.get(0).priority);
        assertNull(taskViewsAfter.get(0).dueIso);
        assertEquals("", taskViewsAfter.get(0).tagsCsv);
        assertTrue(taskViewsAfter.get(0).completed);
    }

    @Test
    void testFilterByCompleted() {
        int taskId1 = Main.API.create("Task1", 1, null);
        int taskId2 = Main.API.create("Task2", 5, "2022-01-01", "work");

        Main.API.setCompleted(taskId2, true);

        List<Main.TaskView> completedTasks = Main.API.list(Boolean.TRUE, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);

        List<Main.TaskView> incompleteTasks = Main.API.list(Boolean.FALSE, null, null, null, null, null, null);

        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId1, incompleteTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        int taskId1 = Main.API.create("Task1", 1, null, "work");
        int taskId2 = Main.API.create("Task2", 5, "2022-01-01", "home", "work");
        int taskId3 = Main.API.create("Task3", 5, "2022-01-01", "shopping");

        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);

        assertEquals(2, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);
        assertEquals(taskId2, workTasks.get(1).id);

        List<Main.TaskView> homeTasks = Main.API.list(null, null, null, "home", null, null, null);

        assertEquals(1, homeTasks.size());
        assertEquals(taskId2, homeTasks.get(0).id);
    }

    @Test
    void testFilterByPriorityRange() {
        int taskId1 = Main.API.create("Task1", 1, null);
        int taskId2 = Main.API.create("Task2", 5, "2022-01-01");

        List<Main.TaskView> priority1To3Tasks = Main.API.list(null, 1, 3, null, null, null, null);

        assertEquals(1, priority1To3Tasks.size());
        assertEquals(taskId1, priority1To3Tasks.get(0).id);

        List<Main.TaskView> priority4To6Tasks = Main.API.list(null, 4, 6, null, null, null, null);

        assertEquals(0, priority4To6Tasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        int taskId1 = Main.API.create("Task1", 5, "2022-01-01", "work");
        int taskId2 = Main.API.create("Task2", 5, "2022-01-03", "work");
        int taskId3 = Main.API.create("Task3", 5, "2022-01-07");

        List<Main.TaskView> dueBefore20220103Tasks = Main.API.list(null, null, null, null, "2022-01-03", null, null);

        assertEquals(2, dueBefore20220103Tasks.size());
        assertEquals(taskId1, dueBefore20220103Tasks.get(0).id);
        assertEquals(taskId2, dueBefore20220103Tasks.get(1).id);

        List<Main.TaskView> dueBetween20220103And20220107Tasks = Main.API.list(null, null, null, null, "2022-01-07", "2022-01-03", null);

        assertEquals(2, dueBetween20220103And20220107Tasks.size());
        assertEquals(taskId2, dueBetween20220103And20220107Tasks.get(0).id);
        assertEquals(taskId3, dueBetween20220103And20220107Tasks.get(1).id);
    }

    @Test
    void testSortTasks() {
        int taskId1 = Main.API.create("Task1", 5, "2022-01-01", "work");
        int taskId2 = Main.API.create("Task2", 5, null);
        int taskId3 = Main.API.create("Task3", 5, "2022-01-01", "work");
        int taskId4 = Main.API.create("Task4", 5, "2022-01-01", "work");
        int taskId5 = Main.API.create("Task5", 5, null);

        List<Main.TaskView> allTasks = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(5, allTasks.size());
        assertEquals(taskId2, allTasks.get(0).id);  // dueDate null first
        assertEquals(taskId5, allTasks.get(1).id);  // dueDate null first
        assertEquals(taskId1, allTasks.get(2).id);  // dueDate same, id order
        assertEquals(taskId3, allTasks.get(3).id);  // dueDate same, id order
        assertEquals(taskId4, allTasks.get(4).id);  // dueDate same, id order
    }

    @Test
    void testSummarize() {
        int taskId1 = Main.API.create("Task1", 5, "2022-01-01", "work");
        int taskId2 = Main.API.create("Task2", 5, null);

        List<Main.TaskView> taskViews = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(2, taskViews.size());
        assertEquals(taskId2, taskViews.get(0).id);  // dueDate null first
        assertEquals(taskId1, taskViews.get(1).id);  // dueDate same, id order

        String summary = Main.API.summarize(taskViews);

        assertEquals("2|Task2|5|null|false|\n1|Task1|5|2022-01-01|false|work", summary);
    }

    @ParameterizedTest(name = "Test invalid title {0}")
    @ValueSource(strings = {"   ", ""})
    void testCreateWithEmptyOrNullTitle(String title) {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(title, 3, "2022-01-01", "work");
        });
        assertEquals("Title cannot be empty or blank", exception.getMessage());
    }

    @Test
    void testCreateWithInvalidPriority() {
        Exception exceptionTooLow = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("TaskTooLowPriority", 0, "2022-01-01", "work");
        });
        assertEquals("Priority must be between 1 and 5", exceptionTooLow.getMessage());

        Exception exceptionTooHigh = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("TaskTooHighPriority", 6, "2022-01-01", "work");
        });
        assertEquals("Priority must be between 1 and 5", exceptionTooHigh.getMessage());
    }

    @Test
    void testParseValidDate() {
        int taskId = Main.API.create("TaskWithDate", 5, "2022-01-01", "work");

        List<Main.TaskView> taskViews = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(1, taskViews.size());
        assertEquals(taskId, taskViews.get(0).id);
        assertEquals("2022-01-01", taskViews.get(0).dueIso);
    }

    @Test
    void testParseInvalidDate() {
        Exception exceptionInvalidDateFormat = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("TaskInvalidDateFormat", 5, "invalid-date", "work");
        });
        assertEquals("Invalid date format for dueIso: invalid-date", exceptionInvalidDateFormat.getMessage());

        Exception exceptionNullDate = assertThrows(NullPointerException.class, () -> {
            Main.API.create("TaskWithNullDate", 5, null, "work");
        });
        assertNull(exceptionNullDate.getMessage()); // This should be handled better in the API layer to avoid NullPointerException.
    }

    @Test
    void testNormalizeTags() {
        int taskId = Main.API.create("TaskWithTags", 5, "2022-01-01", "   TAG1   ", "tag2", "", "tag1");

        List<Main.TaskView> taskViews = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(1, taskViews.size());
        assertEquals(taskId, taskViews.get(0).id);
        assertEquals("tag1,tag2", taskViews.get(0).tagsCsv);  // tags are trimmed, lowercased, deduped, and sorted
    }
}