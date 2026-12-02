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
        // No assertions needed as the main method should only initialize resources and return immediately
    }

    @Test
    void testCreateAndGetTask() {
        int id = Main.API.create("Buy groceries", 3, "2024-01-15", "shopping", "essential");
        assertNotNull(Main.API.API.repository.findById(id));

        TaskView taskView = Main.API.API.toTaskView(Main.API.API.repository.findById(id).orElse(null));
        assertEquals(id, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(false, taskView.completed);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertEquals("essential,shopping", taskView.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id = Main.API.create("Walk dog", 4, "2024-02-10", "petcare");
        Main.API.edit(id, "Play with dog", 4, "2024-02-15", "fun", "petcare");
        TaskView editedTaskView = Main.API.API.toTaskView(Main.API.API.repository.findById(id).orElse(null));
        assertEquals(id, editedTaskView.id);
        assertEquals("Play with dog", editedTaskView.title);
        assertEquals(false, editedTaskView.completed);
        assertEquals(4, editedTaskView.priority);
        assertEquals("2024-02-15", editedTaskView.dueIso);
        assertEquals("fun,petcare", editedTaskView.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = Main.API.create("Attend meeting", 4, "2024-02-20", "work");
        Main.API.delete(id);
        assertFalse(Main.API.API.repository.findById(id).isPresent());
    }

    @Test
    void testSetTaskCompleted() {
        int id = Main.API.create("Complete project report", 4, "2024-02-24", "work");
        Main.API.setCompleted(id, true);
        TaskView completedTaskView = Main.API.API.toTaskView(Main.API.API.repository.findById(id).orElse(null));
        assertTrue(completedTaskView.completed);
    }

    @Test
    void testListTasksByFilterAndSort() {
        Main.API.create("Buy groceries", 3, "2024-01-15", "shopping", "essential");
        Main.API.create("Play with dog", 4, "2024-02-15", "fun", "petcare");
        Main.API.create("Attend meeting", 4, "2024-02-20", "work");
        Main.API.create("Complete project report", 4, "2024-02-24", "work");

        List<TaskView> filteredSortedTasks = Main.API.list(null, 4, 4, null, "2024-02-24", "2024-02-20", null);
        assertEquals(2, filteredSortedTasks.size());

        // Verify default sorting behavior: by due date asc, priority desc, id asc
        assertEquals("Attend meeting", filteredSortedTasks.get(0).title);
        assertEquals("Complete project report", filteredSortedTasks.get(1).title);
    }

    @Test
    void testSummarizeTasks() {
        Main.API.create("Buy groceries", 3, "2024-01-15", "shopping", "essential");
        Main.API.create("Play with dog", 4, "2024-02-15", "fun", "petcare");
        Main.API.create("Attend meeting", 4, "2024-02-20", "work");
        Main.API.create("Complete project report", 4, "2024-02-24", "work");

        List<TaskView> allTasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(allTasks);
        String expectedSummary = "1|Buy groceries|3|2024-01-15|false|essential,shopping\n" +
                                "2|Play with dog|4|2024-02-15|false|fun,petcare\n" +
                                "3|Attend meeting|4|2024-02-20|false|work\n" +
                                "4|Complete project report|4|2024-02-24|false|work";

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testTitleUniqueness() {
        Main.API.create("My Unique Title", 4, "2024-02-15", "unique");
        // Creating another task with the same title should result in an exception
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("My Unique Title", 4, "2024-02-15", "duplicate");
        });
    }

    @Test
    void testTitleNormalization() {
        Main.API.create(" Normalize  Title ", 4, "2024-02-15", "normalization", " tag ");
        TaskView taskView = Main.API.API.toTaskView(Main.API.API.repository.findById(1).orElse(null));
        assertEquals("Normalize Title", taskView.title);
        assertEquals("normalization,tag", taskView.tagsCsv);
    }

    @Test
    void testInvalidTitleOrPriority() {
        // Testing empty title
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 4, "2024-02-15", "invalid");
        });

        // Testing priority below range
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority", 0, "2024-02-15", "invalid");
        });

        // Testing priority above range
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority", 6, "2024-02-15", "invalid");
        });
    }

    @Test
    void testInvalidDueDate() {
        // Testing invalid date format
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date", 4, "not-a-date", "invalid");
        });
    }

    @Test
    void testNormalizeTags() {
        Main.API.create("Normalize Tags", 4, "2024-02-15", " Tag ", " TAG  ", "duplicate", "duplicate");
        TaskView taskView = Main.API.API.toTaskView(Main.API.API.repository.findById(1).orElse(null));
        assertEquals("duplicate,tag", taskView.tagsCsv);
    }
}