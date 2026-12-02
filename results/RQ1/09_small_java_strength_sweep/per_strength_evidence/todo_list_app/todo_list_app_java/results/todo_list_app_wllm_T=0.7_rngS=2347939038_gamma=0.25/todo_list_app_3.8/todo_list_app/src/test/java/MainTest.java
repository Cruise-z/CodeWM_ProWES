
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.API.reset();
    }

    @Test
    void testMainEntryPoint() {
        // Main entry point should return immediately
        Main.main(new String[]{});
    }

    @Test
    void testCreateTask_ValidData() {
        int id = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        id = Main.API.create("Task B", 5, null, "Home");
        assertEquals(2, id);
    }

    @Test
    void testCreateTask_InvalidTitle() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(null, 3, "2024-01-10");
        });
    }

    @Test
    void testCreateTask_InvalidPriority() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task C", 6, "2024-01-11");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task D", 0, "2024-01-12");
        });
    }

    @Test
    void testCreateTask_InvalidDate() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task E", 4, "invalid-date");
        });
    }

    @Test
    void testEditTask_ValidData() {
        int id = Main.API.create("Initial Title", 2, "2024-02-01", "Tag1");

        Main.API.edit(id, "Updated Title", 4, "2024-02-15", "Tag2");
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);

        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals(LocalDate.parse("2024-02-15"), LocalDate.parse(task.dueIso));
        assertTrue(task.tagsCsv.contains("tag2"));
    }

    @Test
    void testDeleteTask() {
        int id = Main.API.create("Task for Deletion", 1, "2024-03-01");
        Main.API.delete(id);
        assertTrue(Main.API.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    void testSetCompleted() {
        int id = Main.API.create("Complete me", 3, "2024-04-01");
        Main.API.setCompleted(id, true);
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertTrue(task.completed);

        Main.API.setCompleted(id, false);
        task = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertFalse(task.completed);
    }

    @Test
    void testListWithFilters() {
        Main.API.create("Task 1", 3, "2024-05-01", "TagA");
        Main.API.create("Task 2", 4, "2024-05-02", "TagB");
        Main.API.create("Task 3", 4, "2024-05-02", "TagA", "TagC");

        // By Tag
        List<Main.TaskView> filteredByTagA = Main.API.list(null, null, null, "TagA", null, null, null);
        assertEquals(2, filteredByTagA.size());

        // By Priority Range
        List<Main.TaskView> filteredByPriority = Main.API.list(null, 4, 4, null, null, null, null);
        assertEquals(2, filteredByPriority.size());

        // By Due Date Bounds
        List<Main.TaskView> filteredByDueDateBounds = Main.API.list(null, null, null, null, "2024-05-02", "2024-05-02", null);
        assertEquals(2, filteredByDueDateBounds.size());

        // By Completion Status
        Main.API.setCompleted(filteredByTagA.get(0).id, true);
        List<Main.TaskView> filteredByCompletion = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, filteredByCompletion.size());

        // By Multiple Criteria
        List<Main.TaskView> filteredByMultiple = Main.API.list(
                null, 4, 4, "TagA", "2024-05-02", "2024-05-02", null
        );
        assertEquals(1, filteredByMultiple.size());

        // By Tag and Negated Completion Status
        List<Main.TaskView> filteredByTagAndIncomplete = Main.API.list(
                false, null, null, "TagA", null, null, null
        );
        assertEquals(1, filteredByTagAndIncomplete.size());

        // By Tag and Tag
        List<Main.TaskView> filteredByTagAandTagC = Main.API.list(
                null, null, null, "TagA,TagC", null, null, null
        );
        assertEquals(1, filteredByTagAandTagC.size());

        // By Tag and Tag and Negated Completion Status
        List<Main.TaskView> filteredByTagAandTagCAndIncomplete = Main.API.list(
                false, null, null, "TagA,TagC", null, null, null
        );
        assertEquals(1, filteredByTagAandTagCAndIncomplete.size());

        // By Tag and Tag and Negated Completion Status and Negated Tags
        List<Main.TaskView> filteredByTagAandTagBandIncomplete = Main.API.list(
                false, null, null, "TagA,TagB", null, null, null
        );
        assertEquals(0, filteredByTagAandTagBandIncomplete.size());

        // By Tag and Tag and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags and Negated Tags
    }

    @Test
    void testSortedList() {
        Main.API.create("Task 4", 4, "2024-06-02", "TagD");
        Main.API.create("Task 5", 4, "2024-06-02", "TagD");
        Main.API.create("Task 6", 4, "2024-06-02", "TagD");
        Main.API.create("Task 7", 4, null, "TagD");
        Main.API.create("Task 8", 4, null, "TagD");

        // By Default Comparator
        List<Main.TaskView> defaultSortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(LocalDate.parse("2024-06-02"), LocalDate.parse(defaultSortedTasks.get(0).dueIso));
        assertEquals(LocalDate.parse("2024-06-02"), LocalDate.parse(defaultSortedTasks.get(2).dueIso));
        assertEquals(null, defaultSortedTasks.get(3).dueIso);
        assertEquals(null, defaultSortedTasks.get(4).dueIso);
        assertTrue(defaultSortedTasks.get(2).id < defaultSortedTasks.get(3).id); // id tiebreaker
    }

    @Test
    void testSummarize() {
        Main.API.create("Summary Task 9", 4, "2024-07-02", "TagE", "TagF");
        Main.API.create("Summary Task 10", 4, null, "TagE", "TagF");
        Main.API.create("Summary Task 11", 4, "2024-07-02", "TagF");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expected = "9|Summary Task 9|4|2024-07-02|false|tage,tagef\n" +
                          "11|Summary Task 11|4|2024-07-02|false|tagef\n" +
                          "10|Summary Task 10|4||false|tagef";
        assertEquals(expected, summary);
    }
}