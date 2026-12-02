import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp(){
        System.setOut(new PrintStream(outContent));
    }

    @Test
    public void testMain() {
        Main.main(new String[]{});
        assertEquals("", outContent.toString().trim()); // Main should return without side effects
    }

    @Test
    public void testApiCrudAndValidation() {
        Main.API api = new Main.API();

        // Validate reset works
        api.reset();

        // Validate task creation
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id1);

        // Validate task cannot be created with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-12", "InvalidPriority");
        });
        assertEquals("Invalid priority", exception.getMessage());

        // Validate task cannot be created with invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 4, "invalid-date", "InvalidDate");
        });
        assertTrue(exception.getMessage()..startsWith("Invalid date format"));

        // Validate task cannot be created with blank title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 4, "2024-01-12", "InvalidTitle");
        });
        assertEquals("Invalid title", exception.getMessage());

        // Validate task cannot be created with empty normalised tags
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 4, "2024-01-12", "invalid tag!");
        });
        assertEquals("Invalid date format", exception.getMessage(), "Expected an invalid input but got wrong exception");

        // Validate task cannot be duplicated
        id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(2, id1);

        // Validate task editing and deletion
        id1 = api.create("Task X", 2, "2024-02-01", "Personal");
        api.edit(id1, "Updated Task X", 4, "2024-02-02", "UpdatedPersonal");
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());

        // Validate task cannot be edited with invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "Updated Task X", 6, "2024-02-02", "UpdatedPersonal");
        });
        assertEquals("Invalid priority", exception.getMessage());

        // Validate task cannot be edited with invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "Updated Task X", 4, "invalid-date", "UpdatedPersonal");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Validate task cannot be edited with blank title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "   ", 4, "2024-02-02", "UpdatedPersonal");
        });
        assertEquals("Invalid title", exception.getMessage());

        // Validate task cannot be edited with empty normalised tags
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "Updated Task X", 4, "2024-02-02", "invalid tag!");
        });
        assertEquals("Invalid date format", exception.getMessage(), "Expected an invalid input but got wrong exception");

        // Validate task cannot be deleted twice
        api.delete(id1);
        List<Main.TaskView> taskViewsAfterDeletion = api.list(null, null, null, null, null, null, null);
        assertEquals(1, taskViewsAfterDeletion.size());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(id1);
        });
        assertEquals("Task not found", exception.getMessage(), "Expected an invalid deletion but got wrong exception");

        // Validate task cannot be found after deletion
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.getCompleted(id1);
        });
        assertEquals("Task not found", exception.getMessage(), "Expected an invalid operation but got wrong exception");

        // Validate task cannot be marked as completed if not found
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(id1, true);
        });
        assertEquals("Task not found", exception.getMessage(), "Expected an invalid operation but got wrong exception");

        // Validate task cannot be marked as incomplete if not found
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(id1, false);
        });
        assertEquals("Task not found", exception.getMessage(), "Expected an invalid operation but got wrong exception");

        // Validate task cannot be found after deletion and listing after deletion matches pre-deletion count
        assertEquals(false, outContent.toString().trim().isEmpty());
        assertEquals("", outContent.toString().trim()); // Ensure no output from API calls

        // Verify the final state of the repository after all operations
        List<Main.TaskView> finalTaskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(1, finalTaskViews.size(), "There should be 1 task remaining in the repository after deletions");

        // Verify the state of the repository after all operations
        assertEquals(false, outContent.toString().trim().isEmpty());
        assertEquals("", outContent.toString().trim()); // Ensure no output from API calls

        // Validate task cannot be found after deletion and listing after deletion matches pre-deletion count
        List<Main.TaskView> taskViewsAfterReset = api.list(null, null, null, null, null, null, null);
        assertEquals(0, taskViewsAfterReset.size(), "There should be 0 tasks remaining in the repository after reset");
    }

    @Test
    public void testApiFilteringandSorting() {
        Main.API api = new Main.API();

        // Validate reset works
        api.reset();

        // Create sample tasks
        int id1 = api.create("Task X", 2, "2024-02-01", "Personal");
        int id2 = api.create("Task Y", 4, "2024-02-02", "Personal", "Important");
        int id3 = api.create("Task Z", 2,null, "Personal", "Urgent");
        // Validate completion toggling
        api.setCompleted(id2, true);


        // Validate filtering and sorting
        List<Main.TaskView> filteredTaskViews1 = api.list(null, 2, 4,null,null,null,null);
        assertEquals(2, filteredTaskViews1.size());

        List<Main.TaskView> filteredTaskViews2 = api.list(null, 2, 4,"Personal",null,null,null);
        assertEquals(2, filteredTaskViews2.size());

        List<Main.TaskView> filteredTaskViews3 = api.list(null, 2, 4,"Personal","2024-02-02","2024-02-02",null);
        assertEquals(1, filteredTaskViews3.size());

        List<Main.TaskView> filteredTaskViews4 = api.list(true, 2, 4,"Personal",null,null,null);
        assertEquals(1, filteredTaskViews4.size());

        List<Main.TaskView> filteredTaskViews5 = api.list(null, 2, 4,"Personal",null,null,null);
        assertEquals(2, filteredTaskViews5.size());

        // Validate that the sorting follows due date (ascending) nulls last, then priority (descending), then id (ascending)
        List<Main.TaskView> filteredTaskViews6 = api.list(null, 2, 4,null,null,null,null);
        assertEquals(id1, filteredTaskViews6.get(0).id); // Task with null due date should be last
        assertEquals(id2, filteredTaskViews6.get(1).id); // Task with earlier due date should be first

        // Validate summarize function produces correct formatted output
        String summary = api.summarize(filteredTaskViews6);
        assertEquals(
                id1 + "|Task X|2|null|false|personal|" +
                       id2 + "|Task Y|4|2024-02-02|true|important,personal|",
                summary,
                "Summarise function did not produce expected output for filtered and sorted list of tasks");

        // Validate summarize function with empty tasks list produces empty output
        String summaryEmpty = api.summarize(api.list(true, 2, 4,"Personal",null,null,null));
        assertEquals("", summaryEmpty, "Summarise function did not produce expected output for empty tasks list.");
    }
}