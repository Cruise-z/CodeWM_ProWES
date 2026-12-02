import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{});
        api = new Main().new API(
                new Main.InMemoryRepository(),
                new Main.IdGenerator(),
                new Main.Validator(),
                new Main.Filters(),
                new Main.Sorters()
        );
    }

    @Test
    void testReset() {
        int id1 = api.create("Task 1", 3, "2023-09-01", "tagA");
        int id2 = api.create("Task 2", 5, null, "tagB", "tagC");

        api.reset();

        Exception exception = assertThrows(NoSuchElementException.class, () -> {
            api.edit(id1, "Task 3", 4, null, "");
        });

        assertEquals("Task not found", exception.getMessage());

        exception = assertThrows(NoSuchElementException.class, () -> {
            api.edit(id2, "Task 4", 3, "", "");
        });

        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    void testCreate() {
        int id1 = api.create("Task 1 ", 3, "2023-09-01 ", "tagA ");
        int id2 = api.create("Task 2  ", 5, null, "tagB", "tag C ");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Task 1|3|2023-09-01|false|taga",
                "2|Task 2|5||false|tagb,tag_c"
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testEditAndValidation() {
        int id1 = api.create("Task 1 ", 3, "2023-09-01 ", "tagA ");
        int id2 = api.create("Task 2  ", 5, null, "tagB", "tag C ");

        api.edit(id1, "Task 3", 4, "", "");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "", 4, "", "");
        });

        assertEquals("Title cannot be empty or only whitespace.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id1, "Task 3", 6, "", "");
        });

        assertEquals("Priority must be between 1 and 5 (inclusive)", exception.getMessage());

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Task 3|4|2023-09-01|false|taga",
                "2|Task 2|5||false|tagb,tag_c"
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testDelete() {
        int id1 = api.create("Task 1 ", 3, "2023-09-01 ", "tagA ");
        int id2 = api.create("Task 2  ", 5, null, "tagB", "tag C ");

        api.delete(id1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "2|Task 2|5||false|tagb,tag_c"
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testSetCompleted() {
        int id1 = api.create("Task 1 ", 3, "2023-09-01 ", "tagA ");
        int id2 = api.create("Task 2  ", 5, null, "tagB", "tag C ");

        api.setCompleted(id1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Task 1|3|2023-09-01|true|taga",
                "2|Task 2|5||false|tagb,tag_c"
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testFilteringAndSorting() {
        int id1 = api.create("Task 1 ", 3, "2023-09-01 ", "tagA ");
        int id2 = api.create("Task 2  ", 5, "2023-09-02", "tagB", "tag C ");
        int id3 = api.create("Task 3 ", 3, null, "tagA ");
        int id4 = api.create("Task 4 ", 5, "2023-09-01", "tagB", "tagD ");
        int id5 = api.create("Task 5 ", 4, "2023-09-02", "");

        List<Main.TaskView> tasks = api.list(
                false,
                3, // min priority inclusive
                5, // max priority inclusive
                "tagB", // filter by tag
                "2023-09-02", // due before inclusive
                "2023-09-01",  // due after inclusive
                null // use default sorting
        );

        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "2|Task 2|5|2023-09-02|false|tagb,tag_c",
                "4|Task 4|5|2023-09-01|false|tagb,tagd"
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testSummarizer() {
        int id1 = api.create("Task 1 ", 3, "2023-09-01 ", "tagA ");
        int id2 = api.create("Task 2  ", 5, null, "tagB", "tag C ");
        int id3 = api.create("Task 3 ", 3, null, "tagA ");
        int id4 = api.create("Task 4 ", 5, "2023-09-01", "tagB", "tagD ");
        int id5 = api.create("Task 5 ", 4, "2023-09-02", "");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Task 1|3|2023-09-01|false|taga",
                "2|Task 2|5||false|tagb,tag_c",
                "3|Task 3|3||false|taga",
                "4|Task 4|5|2023-09-01|false|tagb,tagd",
                "5|Task 5|4|2023-09-02|false|"
        );

        assertEquals(expectedSummary, summary);
    }

    private class Main extends com.example.Main {
        @Override
        public String normalizeTitle(String title) {
            String trimmedTitle = title.trim();
            if (Objects.requireNonNull(trimmedTitle).isEmpty())
                throw new IllegalArgumentException("Title cannot be empty or only whitespace.");
            return trimmedTitle;
        }

        @Override
        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5)
                throw new IllegalArgumentException("Priority must be between 1 and 5 (inclusive)");
            return priority;
        }
    }
}