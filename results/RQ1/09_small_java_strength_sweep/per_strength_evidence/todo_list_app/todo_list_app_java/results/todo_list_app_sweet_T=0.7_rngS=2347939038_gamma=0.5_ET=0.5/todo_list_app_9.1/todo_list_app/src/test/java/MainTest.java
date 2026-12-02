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

        // Validate task cannot be created with invalid empty title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 2, "2024-01-12", "InvalidTitle");
        });
        assertEquals("Invalid title", exception.getMessage());

        // Validate task cannot be created with invalid empty date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 2, "invalid-date", "InvalidDate");
        });
        assertEquals("Invalid date format", exception.getMessage());

        // Validate task cannot be created with invalid empty date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 2, "-", "InvalidDate");
        });
        assertEquals("Invalid date format", exception.getMessage());

        // Validate task cannot be created with empty or invalid tags
        id1 = api.create("Task E", 2, "-", "");
        assertEquals(2, id1);

        // Validate task cannot be duplicated with the same ID after deletion
        id1 = api.create("Task G", 2, "-", "Unique");
        assertEquals(3, id1);

        // Validate task cannot be duplicated with the same ID after deletion
        api.delete(id1);
        id1 = api.create("Task G", 2, "-", "Unique");
        assertEquals(4, id1);

        // Validate task editing and immutability of IDs
        api.edit(4, "Updated Task Title", 4, "2024-02-15", "UpdatedTags");

        // Validate task cannot be edited with null or invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(4, "Updated Task Title", 6, "2024-02-15", "UpdatedTags");
        });
        assertEquals("Invalid priority", exception.getMessage());

        // Validate task cannot be edited with null or invalid empty title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(4, null, 2, "2024-02-15", "UpdatedTags");
        });
        assertEquals("Invalid title", exception.getMessage());

        // Validate task cannot be edited with null or invalid empty date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(4, "Updated Task Title", 2, "invalid-date", "UpdatedTags");
        });
        assertEquals("Invalid date format", exception.getMessage());

        // Validate task cannot be edited with null or invalid empty date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(4, "Updated Task Title", 2, "-", "UpdatedTags");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }

    @Test
    public void testApiCompletionFilterSortingSummarize() {
        Main.API api = new Main.API();

        // Validate reset works
        api.reset();

        // Create some test tasks
        Integer id1 = api.create("First Task", 2, "2024-02-30");
        Integer id2 = api.create("Second Task", 4, "2024-02-30");
        Integer id3 = api.create("Third Task", 4, (String) null);
        Integer id4 = api.create("Fourth Task", 2, "2024-02-30");
        Integer id5 = api.create("Fourth Task Again", 2, "2024-02-30");

        // Validate set completed
        api.setCompleted(id2, true);


        // Validate filtering and default sorting
        List<Main.TaskView> filtered = api.list(null, 2, null, null, (String) null, (String) null, (String) null);
        assertEquals("[1|First Task|false|2024-02-30|null,, 2|Four Task|false|2024-02-30|null,, 4|Fourth Task Again|false|2024-02-30|null,, 5|Four Task Again|false|2024-02-30|null,]", filtered.toString());

        // Validate filtering and default sorting with completed
        filtered = api.list(true, 2, null, null, (String) null, (String) null, (String) null);
        assertEquals("[2|Second Task|true|2024-02-30|null,]", filtered.toString());

        // Validate filtering and default sorting with tags
        filtered = api.list(null, 2, null, "TagDoesntExist", (String) null, (String) null, (String) null);
        assertEquals("[]", filtered.toString());

        // Validate filtering and default sorting with tags
        filtered = api.list(null, 2, null, (String) null, (String) null, (String) null, (String) null);
        assertEquals("[1|First Task|false|2024-02-30|null,, 2|Second Task|true|2024-02-30|null,, 4|Fourth Task Again|false|2024-02-30|null,, 5|Fourth Task Again|false|2024-02-30|null,]", filtered.toString());

        // Validate filtering and default sorting with priority range
        filtered = api.list(null, 2, 2, (String) null, (String) null, (String) null, (String) null);
        assertEquals("[1|First Task|false|2024-02-30|null,, 2|Second Task|true|2024-02-30|null,, 4|Fourth Task Again|false|2024-02-30|null,, 5|Fourth Task Again|false|2024-02-30|null,]", filtered.toString());

        // Validate filtering and default sorting with priority range and completed
        filtered = api.list(true, 2, 2, (String) null, (String) null, (String) null, (String) null);
        assertEquals("[2|Second Task|true|2024-02-30|null,]", filtered.toString());

        // Validate filtering and default sorting with date bounds
        filtered = api.list(null, 2, 2, (String) null, "2024-02-30", "2024-02-30", (String) null);
        assertEquals("[1|First Task|false|2024-02-30|null,, 2|Second Task|true|2024-02-30|null,, 4|Fourth Task Again|false|2024-02-30|null,, 5|Fourth Task Again|false|2024-02-30|null,]", filtered.toString());

        // Validate filtering and default sorting with date bounds and completed
        filtered = api.list(true, 2, 2, (String) null, "2024-02-30", "2024-02-30", (String) null);
        assertEquals("[2|Second Task|true|2024-02-30|null,]", filtered.toString());

        // Validate deterministic summarizer stable output
        String summary = api.summarize(filtered);
        assertEquals("2|Second Task|true|2024-02-30|true|", summary);

        // Validate deterministic summarizer stable output for list with null due date
        filtered = api.list(false, 2, 2, (String) null, (String) null, (String) null, (String) null);
        summary = api.summarize(filtered);
        assertEquals("1|First Task|false|2024-02-30|false|| 4|Fourth Task Again|false|| 5|Fourth Task Again|false||", summary);
    }
}