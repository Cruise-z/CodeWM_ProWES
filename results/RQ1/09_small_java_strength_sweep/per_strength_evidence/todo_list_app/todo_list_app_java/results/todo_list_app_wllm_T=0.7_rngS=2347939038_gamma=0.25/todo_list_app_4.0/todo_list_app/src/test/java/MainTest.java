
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
        assertEquals(2, filteredByMultiple.size());

        // By Multiple Criteria including completion
        List<Main.TaskView> filteredByAll = Main.API.list(
                true, 4, 4, "TagA", "2024-05-02", "2024-05-02", null
        );
        assertEquals(1, filteredByAll.size());

        // No matches should result in empty list
        List<Main.TaskView> filteredByNone = Main.API.list(
                null, 4, 4, "TagD", "2024-05-02", "2024-05-02", null
        );
        assertTrue(filteredByNone.isEmpty());
    }

    @Test
    void testSortedListTasks() {
        Main.API.create("Zoo", 4, "2024-09-30");
        Main.API.create("Yard Work", 4, "2024-09-30");
        Main.API.create("Dog Food", 4, null);
        Main.API.create("Annoying", 4, "2024-11-30");

        // Tasks are expected in this order: Annoying, Dog Food, Yard Work, Zoo
        // Based on:
        // 1. Due date asc (Dog Food's null goes last)
        // 2. Priority same across all, so id asc comes next for remaining (Dog Food gets id = 4 and hence will be second to last)
        // 3. Alphabetical order of titles for Yard Work and Zoo

        List<Main.TaskView> allTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, allTasks.size());

        Main.TaskView expectedFirst = new Main.TaskView();
        expectedFirst.id = 4; // Annoying
        Main.TaskView expectedSecond = new Main.TaskView();
        expectedSecond.id = 3; // Dog Food
        Main.TaskView expectedThird = new Main.TaskView();
        expectedThird.id = 2; // Yard Work
        Main.TaskView expectedFourth = new Main.TaskView();
        expectedFourth.id = 1; // Zoo

        assertEquals(expectedFirst.id, allTasks.get(0).id);
        assertEquals(expectedSecond.id, allTasks.get(1).id);
        assertEquals(expectedThird.id, allTasks.get(2).id);
        assertEquals(expectedFourth.id, allTasks.get(3).id);
    }

    @Test
    void testSummarize() {
        Main.API.create("Summary Task 1", 4, "2024-12-31", "Tag1", "Tag2");
        Main.API.create("Summary Task 2", 3, null, "Tag3");
        Main.TaskView completedTask = new Main.TaskView();
        completedTask.id = Main.API.create("Summary Task 3", 5, "2024-12-31", "Tag1");
        Main.API.setCompleted(completedTask.id, true);

        String summary = Main.API.summarize(Main.API.list(null, null, null, null, null, null, null));
        String expected = "1|Summary Task 1|4|2024-12-31|false|tag1,tag2\n" +
                          "2|Summary Task 2|3||false|tag3\n" +
                          "3|Summary Task 3|5|2024-12-31|true|tag1";
        assertEquals(expected, summary);
    }
}