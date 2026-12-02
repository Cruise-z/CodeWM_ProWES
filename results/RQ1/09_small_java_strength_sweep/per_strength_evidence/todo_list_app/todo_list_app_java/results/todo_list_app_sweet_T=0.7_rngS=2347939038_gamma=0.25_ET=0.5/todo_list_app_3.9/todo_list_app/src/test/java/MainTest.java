import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.API.reset();
    }

    @Test
    void testMainEntryPoint() {
        Main.main(new String[]{});
        // No assertions needed as the main method should return immediately
    }

    @Test
    void testCreateAndRetrieveTask() {
        int id = Main.API.create("Buy groceries", 3, "2024-01-15", "shopping", "essential");
        assertNotNull(id);
        assertEquals(1, id);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(id, task.id);
        assertEquals("Buy groceries", task.title);
        assertFalse(task.completed);
        assertEquals(3, task.priority);
        assertEquals("2024-01-15", task.dueIso);
        assertEquals("essential,shopping", task.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id = Main.API.create("Initial Title", 2, "2024-02-20", "initialTag");
        Main.API.edit(id, "Updated Title", 4, "2024-02-25", "updatedTag1", "updatedTag2");

        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, task.id);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-25", task.dueIso);
        assertEquals("updatedtag1,updatedtag2", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = Main.API.create("Task to Delete", 1, null, "deleteTest");
        Main.API.delete(id);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSetCompleted() {
        int id = Main.API.create("Complete Me", 5, "2024-03-30", "completionTest");
        Main.API.setCompleted(id, true);

        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertTrue(task.completed);
    }

    @Test
    void testFilterTasksByCompleted() {
        Main.API.create("Completed Task", 4, "2024-04-30", "filter");
        Main.API.create("Pending Task", 3, "2024-05-30", "filter");
        Main.API.setCompleted(1, true);

        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    void testFilterTasksByTag() {
        Main.API.create("Tagged Task 1", 4, "2024-06-30", "filterTag1");
        Main.API.create("Tagged Task 2", 4, "2024-07-30", "filterTag2");
        Main.API.create("Non Tagged Task", 4, "2024-08-30");

        List<Main.TaskView> filteredTasks = Main.API.list(null, null, null, "filtertag1", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Tagged Task 1", filteredTasks.get(0).title);
    }

    @Test
    void testFilterTasksByPriorityRange() {
        Main.API.create("Priority 1", 1, "2024-09-30");
        Main.API.create("Priority 4", 4, "2024-10-30");
        Main.API.create("Priority 5", 5, "2024-11-30");

        List<Main.TaskView> filteredTasks = Main.API.list(null, 4, 5, null, null, null, null);
        assertEquals(2, filteredTasks.size());
        assertEquals("Priority 4", filteredTasks.get(0).title);
        assertEquals("Priority 5", filteredTasks.get(1).title);
    }

    @Test
    void testFilterTasksByDueBounds() {
        Main.API.create("Past Due", 4, "2023-12-31");
        Main.API.create("On Due Date", 4, "2024-01-01");
        Main.API.create("Future Due", 4, "2024-02-01");

        List<Main.TaskView> filteredTasks = Main.API.list(null, null, null, null, "2024-01-01", "2024-01-01", null);
        assertEquals(1, filteredTasks.size());
        assertEquals("On Due Date", filteredTasks.get(0).title);
    }

    @Test
    void testSortTasksByDefaultComparator() {
        Main.API.create("Late Task", 4, "2024-02-01");
        Main.API.create("Earlier Task", 4, "2024-01-01");
        Main.API.create("Even Later Task", 4, "2024-03-01");
        Main.API.create("Same Day High Priority", 5, "2024-02-01");
        Main.API.create("Same Day Low Priority", 1, "2024-02-01");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(5, tasks.size());

        assertEquals("Earlier Task", tasks.get(0).title);
        assertEquals("Late Task", tasks.get(1).title);
        assertEquals("Same Day High Priority", tasks.get(2).title);
        assertEquals("Same Day Low Priority", tasks.get(3).title);
        assertEquals("Even Later Task", tasks.get(4).title);
    }

    @Test
    void testSummarizeTasks() {
        Main.API.create("Summary Task 1", 4, "2024-02-01", "summary", "tag1");
        Main.API.create("Summary Task 2", 4, "2024-02-02", "summary", "tag2");
        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        String expectedSummary = "1|Summary Task 1|4|2024-02-01|false|summary,tag1\n" +
                                "2|Summary Task 2|4|2024-02-02|true|summary,tag2";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Test invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority", 6, null);
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid title
        Exception exceptionNullTitle = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(null, 4, null);
        });
        assertEquals("Title cannot be null or blank", exceptionNullTitle.getMessage());

        // Test invalid date format
        Exception exceptionInvalidDate = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date", 4, "invalid-date");
        });
        assertTrue(exceptionInvalidDate.getMessage().startsWith("Invalid date format, expected yyyy-MM-dd"));

        // Test tag normalization
        int id = Main.API.create("Normalize Tags", 4, null, " TAG1 ", "Tag2 ");
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals("tag1,tag2", task.tagsCsv);
    }
}