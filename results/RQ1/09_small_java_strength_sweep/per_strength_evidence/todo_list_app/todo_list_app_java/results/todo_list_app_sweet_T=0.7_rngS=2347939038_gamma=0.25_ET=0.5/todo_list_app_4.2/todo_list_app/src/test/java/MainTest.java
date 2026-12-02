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
        // No assertions needed as the main method should only bootstrap and return immediately
    }

    @Test
    void testCreateAndGetTask() {
        int id = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        id = Main.API.create("Task B", 5, null, "Home");
        assertEquals(2, id);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(task -> task.id == 1).findFirst().orElse(null);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("home,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.stream().filter(task -> task.id == 2).findFirst().orElse(null);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id = Main.API.create("Initial Task", 4, "2024-02-15", "Tag1");
        Main.API.edit(id, "Updated Task", 5, "2024-02-20", "Tag2");

        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null)
                                     .stream()
                                     .filter(t -> t.id == id)
                                     .findFirst()
                                     .orElse(null);
        assertNotNull(task);
        assertEquals("Updated Task", task.title);
        assertEquals(5, task.priority);
        assertEquals("2024-02-20", task.dueIso);
        assertEquals("tag2", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = Main.API.create("TaskToDelete", 1, "2024-02-15", "Tag1");
        Main.API.delete(id);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertFalse(tasks.stream().anyMatch(task -> task.id == id));
    }

    @Test
    void testSetCompleted() {
        int id = Main.API.create("CompleteTask", 4, "2024-02-15", "Tag1");
        Main.API.setCompleted(id, true);

        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null)
                                     .stream()
                                     .filter(t -> t.id == id)
                                     .findFirst()
                                     .orElse(null);
        assertNotNull(task);
        assertTrue(task.completed);
    }

    @Test
    void testFilterAndSortTasks() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 4, "2024-02-15", "Tag1");

        // Filter by completed and due date
        List<Main.TaskView> filteredTasks = Main.API.list(false, 3, 5, null, "2024-02-15", "2024-01-01", null);
        assertEquals(2, filteredTasks.size());

        // Verify default sorting by due date, then priority, then id
        Main.TaskView firstTask = filteredTasks.get(0);
        Main.TaskView secondTask = filteredTasks.get(1);

        assertEquals("Task A", firstTask.title);
        assertEquals("Task C", secondTask.title);
    }

    @Test
    void testSummarizeTasks() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        String expectedSummary = "1|Task A|3|2024-01-10|false|home,work\n2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Invalid Priority", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Invalid Date", 3, "invalid-date"));
        assertEquals("Invalid date format, must be ISO 8601 local date", exception.getMessage().substring(0, 40));
    }
}