import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final Main.API api = new Main.API();

    @BeforeEach
    public void setUp() {
        Main.API.reset(api);
    }

    @Test
    public void testCreateAndList() {
        int id1 = Main.API.create(api, "Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create(api, "Task B", 5, null, "Home");

        Main.API.setCompleted(api, id2, true);

        List<Main.TaskView> tasks = Main.API.list(api, false, null, null, "Work", null, null, null);

        assertEquals(1, tasks.size(), "Only Task A should remain uncompleted with the 'Work' tag");
        assertEquals(1, tasks.get(0).id, "ID should match the created task ID");
        assertEquals("Task A", tasks.get(0).title, "Title should match the created task title");
        assertEquals(false, tasks.get(0).completed, "Task should not be completed");
        assertEquals(3, tasks.get(0).priority, "Priority should match the created task priority");
        assertEquals("2024-01-10", tasks.get(0).dueIso, "Due date should match the created task due date");
        assertEquals("urgent,work", tasks.get(0).tagsCsv, "Tags should match the created task tags in CSV format");

        String summary = Main.API.summarize(api, tasks);
        assertEquals("1|Task A|3|2024-01-10| open|urgent,work", summary, "Summary should match the created task details");
    }

    @Test
    public void testCreateInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(api, "Invalid Task", 0, "2023-12-12", "Test");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testCreateInvalidDate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(api, "Invalid Task", 1, "23-12-12", "Test");
        });
        assertEquals("Invalid dueDate format. Expected ISO yyyy-MM-dd", exception.getMessage());
    }

    @Test
    public void testCreateInvalidTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(api, "   ", 1, "2023-12-12", "Test");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testSortTasksDefault() {
        int id1 = Main.API.create(api, "Zulu Task", 1, "2023-12-12", "Zulu");
        int id2 = Main.API.create(api, "Alpha Task", 5, "2023-12-12", "Alpha");
        int id3 = Main.API.create(api, "Beta Task", 5, "2023-12-11", "Beta");

        List<Main.TaskView> tasks = Main.API.list(api, false, null, null, null, null, null, null);

        assertEquals(3, tasks.size(), "Three tasks should be returned");
        assertEquals(3, tasks.get(0).id, "Beta Task (2023-12-11) with higher priority first should come first");
        assertEquals(2, tasks.get(1).id, "Alpha Task (2023-12-12) with higher priority than Zulu Task (2023-12-12) comes second");
        assertEquals(1, tasks.get(2).id, "Zulu Task (2023-12-12) with lower priority than others comes last");
    }

    @Test
    public void testSortTasksCustom() {
        int id1 = Main.API.create(api, "Zulu Task", 1, "2023-12-12", "Zulu");
        int id2 = Main.API.create(api, "Alpha Task", 5, "2023-12-12", "Alpha");
        int id3 = Main.API.create(api, "Beta Task", 5, "2023-12-11", "Beta");

        String sortSpec = "dueDate desc,title asc,priority desc";
        List<Main.TaskView> tasks = Main.API.list(api, false, null, null, null, null, null, sortSpec);

        assertEquals(3, tasks.size(), "Three tasks should be returned");
        assertEquals(1, tasks.get(0).id, "Zulu Task (2023-12-12) with lower dueDate compared to others comes first due to descending order");
        assertEquals(2, tasks.get(1).id, "Alpha Task (2023-12-12) comes second due to ascending alphabetical order compared to Beta Task (2023-12-11)");
        assertEquals(3, tasks.get(2).id, "Beta Task (2023-12-11) with higher priority than others comes last");
    }

    @Test
    public void testTagNormalizationAndCaseInsensitivity() {
        int id1 = Main.API.create(api, "Test Task 1", 1, "2023-12-12", "Tag1 ", " tag2", "tag3", " tag3", "Tag1");
        int id2 = Main.API.create(api, "Test Task 2", 1, "2023-12-12", "tag3", "Tag1");

        String summary = Main.API.summarize(api, Main.API.list(api, false, null, null, "tag3", null, null, null));

        assertEquals(2, countTasksInSummary(summary), "Both tasks should have tag3 and be included in the summary");
        assertTrue(summary.toLowerCase().contains("1|test task 1"), "Test Task 1 should be included in the summary");
        assertTrue(summary.toLowerCase().contains("2|test task 2"), "Test Task 2 should be included in the summary");
    }

    private int countTasksInSummary(String summary) {
        return (int) summary.lines().count();
    }
}