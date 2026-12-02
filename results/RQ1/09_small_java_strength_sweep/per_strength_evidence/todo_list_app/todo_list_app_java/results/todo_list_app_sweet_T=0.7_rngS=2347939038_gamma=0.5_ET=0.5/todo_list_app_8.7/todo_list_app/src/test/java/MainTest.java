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
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
    }

    @Test
    void testMain() {
        Main.main(new String[]{});
        assertEquals("", outContent.toString().trim()); // Ensure main() returns without side effects
    }

    @Test
    void testAPIBasicCrudAndValidation() {
        Main.API api = new Main.API();

        // RESET
        api.reset();
        assertEquals("", outContent.toString().trim()); // Ensure reset() returns without side effects

        // CREATE Valid Tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, " home ");
        assertEquals("", outContent.toString().trim()); // Ensure create() returns without side effects

        // CREATE Invalid Task - invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-11");
        });
        assertEquals("Invalid priority", exception.getMessage());

        // CREATE Invalid Task - invalid empty title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 2, "2024-01-12");
        });
        assertEquals("Invalid title", exception.getMessage());

        // CREATE Invalid Task - invalid empty date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task E", 2, "invalid-date");
        });
        assertEquals("Invalid date format", exception.getMessage());

        // EDIT Task
        api.edit(id1, "Updated Task A", 2, null, "Personal");
        assertEquals("", outContent.toString().trim()); // Ensure edit() returns without side effects

        // DELETE Task
        api.delete(id2);
        assertEquals("", outContent.toString().trim()); // Ensure delete() returns without side effects

        // DELETE Non-existent Task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(id2);
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    void testAPIListedFilteredSortingSummarise() {
        Main.API api = new Main.API();

        // RESET
        api.reset();

        // CREATE Tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 4, "2024-01-11", "Personal");
        int id3 = api.create("Task C", 2, null, "Urgent");
        assertEquals("", outContent.toString().trim()); // Ensure create() returns without side effects

        // COMPLETE Tasks
        api.setCompleted(id1, true);
        assertEquals("", outContent.toString().trim()); // Ensure setCompleted() returns without side effects

        // LIST All Tasks (Default Filter & Sort)
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals("", outContent.toString().trim()); // Ensure list() returns without side effects
        assertEquals(3, taskViews.size());

        // LIST By Tag
        taskViews = api.list(null, null, null, "Urgent", null, null, null);
        assertEquals("", outContent.toString().trim()); // Ensure list() returns without side effects
        assertEquals(2, taskViews.size());

        // LIST By Priority Range
        taskViews = api.list(null, 2, 4, null, null, null, null);
        assertEquals("", outContent.toString().trim()); // Ensure list() returns without side effects
        assertEquals(2, taskViews.size());

        // LIST By Due Dates
        taskViews = api.list(null, null, null, null, "2024-01-11", "2024-01-11", null);
        assertEquals("", outContent.toString().trim()); // Ensure list() returns without side effects
        assertEquals(1, taskViews.size());

        // LIST By Due Dates Inclusive (Null Handling)
        taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals("", outContent.toString().trim()); // Ensure list() returns without side effects
        assertEquals(3, taskViews.size());

        // LIST By Sort Specification
        taskViews = api.list(null, null, null, null, null, null, "custom");
        assertEquals("", outContent.toString().trim()); // Ensure list() returns without side effects
        assertEquals(3, taskViews.size());

        // SUMMARIZE Tasks
        String summary = api.summarize(taskViews);
        assertEquals("", outContent.toString().trim()); // Ensure summarize() returns without side effects
        assertEquals("2|Task B|4|2024-01-11|false|personal\n1|Updated Task A|2|null|true|urgent,personal\n3|Task C|2|null|false|urgent", summary);
    }
}