import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCrudOperations() {
        // Create
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Read
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task A", tasks.get(0).getTitle());
        assertEquals("Task B", tasks.get(1).getTitle());

        // Edit
        api.edit(taskId1, "Task A Updated", 4, "2024-01-20", "Work", "Important");
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task A Updated", tasks.get(0).getTitle());
        assertEquals(4, tasks.get(0).getPriority());
        assertEquals("2024-01-20", tasks.get(0).getDueIso());
        assertEquals("important,work", tasks.get(0).getTagsCsv());

        // Delete
        api.delete(taskId2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    void testCompletionAndFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-20", "Home");
        api.create("Task C", 5, "2024-01-20", "Work", "Emergency");
        api.create("Task D", 1, "2024-01-20", "Work", "Low");

        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, null, null, "work", "2024-01-20", "2024-01-01", null);

        assertEquals(2, tasks.size());
        assertEquals("Task A", tasks.get(0).getTitle());
        assertEquals("Task C", tasks.get(1).getTitle());

        tasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals("Task B", tasks.get(0).getTitle());
    }

    @Test
    void testSortOrder() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-20", "Home");
        api.create("Task C", 5, null, "Work", "Emergency");
        api.create("Task D", 1, "2024-01-20", "Work", "Low");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("Task A", tasks.get(0).getTitle());
        assertEquals("Task C", tasks.get(1).getTitle());
        assertEquals("Task B", tasks.get(2).getTitle());
        assertEquals("Task D", tasks.get(3).getTitle());

        tasks = api.list(null, null, null, null, null, null, "priority:asc");

        assertEquals("Task D", tasks.get(0).getTitle());
        assertEquals("Task A", tasks.get(1).getTitle());
        assertEquals("Task C", tasks.get(2).getTitle());
        assertEquals("Task B", tasks.get(3).getTitle());
    }

    @Test
    void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 5, "2024-01-20", "Work", "Emergency");
        api.create("Task D", 1, "2024-01-20", "Work", "Low");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|false|home\n3|Task C|5|2024-01-20|false|emergency,work\n4|Task D|1|2024-01-20|false|low", summary);
    }

    @Test
    void testValidationFailures() {
        Exception exception;

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or empty.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());

        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, null, 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, null, 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Task X", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Task with id 999 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(999, true);
        });
        assertEquals("Task with id 999 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Task X", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Task with id 999 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Task X", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Task with id 999 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Task X", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Task with id 999 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.getSortComparator("invalid");
        });
        assertEquals("Invalid sort specification: invalid", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.getSortComparator("field:not-asc-or-desc");
        });
        assertEquals("Unsupported sort field: field", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.getSortComparator("title:not-asc-or-desc");
        });
        assertEquals("Unsupported sort order: not-asc-or-desc", exception.getMessage());
    }
}