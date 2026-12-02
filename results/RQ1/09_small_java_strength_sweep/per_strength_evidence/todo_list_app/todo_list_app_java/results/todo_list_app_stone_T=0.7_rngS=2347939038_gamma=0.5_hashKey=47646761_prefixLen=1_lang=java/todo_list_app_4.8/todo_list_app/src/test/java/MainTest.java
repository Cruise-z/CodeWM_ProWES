import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setup() {
        Main.API.reset();
    }

    @Test
    void testMainReturnsImmediately() {
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    void testCrudOperations() {
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");
        int taskId3 = Main.API.create("Task C", 5, "2024-01-09", "Work", "Chore");

        assertEquals(taskId1, 1);
        assertEquals(taskId2, 2);
        assertEquals(taskId3, 3);

        List<Main.TaskView> allTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());

        assertThrowsExactly(IllegalArgumentException.class, () -> Main.API.create("", 5, "invalid"));
        assertThrowsExactly(IllegalArgumentException.class, () -> Main.API.create("Task X", 6, "2024-01-01"));

        assertThrowsExactly(IllegalArgumentException.class, () -> Main.API.edit(99, "Invalid Task", 5, "invalid"));
        assertThrowsExactly(IllegalArgumentException.class, () -> Main.API.setCompleted(99, true));

        assertDoesNotThrow(() -> Main.API.setCompleted(taskId2, true));

        assertThrowsExactly(IllegalArgumentException.class, () -> Main.API.setCompleted(taskId2, true));

        assertDoesNotThrow(() -> Main.API.delete(taskId2));

        List<Main.TaskView> remainingTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, remainingTasks.size());
    }

    @Test
    void testFilters() {
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, "2024-01-09", "Home");
        int taskId3 = Main.API.create("Task C", 5, "2024-01-09", "Work", "Chore");

        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());
        assertEquals("Task A", workTasks.get(0).title);
        assertEquals("Task C", workTasks.get(1).title);

        List<Main.TaskView> priority3Tasks = Main.API.list(null, 3, 3, null, null, null, null);
        assertEquals(1, priority3Tasks.size());
        assertEquals("Task A", priority3Tasks.get(0).title);

        List<Main.TaskView> dueBefore20240110Tasks = Main.API.list(null, null, null, null, "2024-01-09", null, null);
        assertEquals(2, dueBefore20240110Tasks.size());
        assertEquals("Task B", dueBefore20240110Tasks.get(0).title);
        assertEquals("Task C", dueBefore20240110Tasks.get(1).title);

        List<Main.TaskView> dueBetween20240109And20240110 = Main.API.list(null, null, null, null, "2024-01-10", "2024-01-09", null);
        assertEquals(3, dueBetween20240109And20240110.size());
    }

    @Test
    void testSorters() {
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, "2024-01-09", "Home");
        Main.API.create("Task C", 5, "2024-01-09", "Work", "Chore");

        List<Main.TaskView> allSortedTasks = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(3, allSortedTasks.size());
        assertEquals("Task C", allSortedTasks.get(0).title);
        assertEquals("Task B", allSortedTasks.get(1).title);
        assertEquals("Task A", allSortedTasks.get(2).title);
    }

    @Test
    void testSummaries() {
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, "2024-01-09", "Home");
        int taskId3 = Main.API.create("Task C", 5, "2024-01-09", "Work", "Chore");

        List<Main.TaskView> allSortedTasks = Main.API.list(null, null, null, null, null, null, null);

        String summary = Main.API.summarize(allSortedTasks);

        String expectedSummary = String.format("2|Task B|false|5|2024-01-09|home\n3|Task C|false|5|2024-01-09|work,chore\n1|Task A|false|3|2024-01-10|work,urgent");

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testEdgeCases() {
        int taskId1 = Main.API.create("Task A", 5, null, "Work", "Chore");

        List<Main.TaskView> allSortedTasks = Main.API.list(null, null, null, null, null, null, null);

        String summary = Main.API.summarize(allSortedTasks);

        String expectedSummary = String.format("1|Task A|false|5|null|work,chore");

        assertEquals(expectedSummary, summary);

        assertThrowsExactly(IllegalArgumentException.class, () -> Main.API.create("", 5, null));
        assertThrowsExactly(IllegalArgumentException.class, () -> Main.API.create("Task X", 6, null));
        assertThrowsExactly(IllegalArgumentException.class, () -> Main.API.create("Task Y", 5, "invalid"));
    }
}