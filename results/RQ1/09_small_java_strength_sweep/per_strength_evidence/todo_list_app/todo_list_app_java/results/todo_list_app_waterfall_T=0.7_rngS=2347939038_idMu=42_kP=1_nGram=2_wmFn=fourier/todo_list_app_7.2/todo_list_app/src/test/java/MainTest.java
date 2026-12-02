import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Reset the API before each test
        Main.API.reset();
    }

    @Test
    public void testCreateAndListTasks() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Assert the number of tasks
        assertEquals(2, tasks.size());

        // Assert the details of each task
        assertEquals(id1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);

        assertEquals(id2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertEquals(null, tasks.get(1).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);
    }

    @Test
    public void testEditTask() {
        // Create a task
        int id = Main.API.create("Initial Title", 2, "2023-12-31", "Tag1");

        // Edit the task
        Main.API.edit(id, "Updated Title", 5, "2024-01-01", "Tag2");

        // List the task to check the changes
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Assert the number of tasks
        assertEquals(1, tasks.size());

        // Assert the details of the task after editing
        assertEquals(id, tasks.get(0).id);
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(5, tasks.get(0).priority);
        assertEquals("2024-01-01", tasks.get(0).dueIso);
        assertEquals("tag2", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Delete one task
        Main.API.delete(id1);

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Assert the number of tasks
        assertEquals(1, tasks.size());

        // Assert the remaining task is the correct one
        assertEquals(id2, tasks.get(0).id);
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Set the completion status of a task
        Main.API.setCompleted(id1, true);

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Assert the completion status of each task
        assertEquals(true, tasks.get(0).completed); // Task A
        assertEquals(false, tasks.get(1).completed); // Task B
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Set the completion status of Task B
        Main.API.setCompleted(id2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);

        // Assert the number of completed tasks
        assertEquals(1, completedTasks.size());

        // Assert the details of the completed task
        assertEquals(id2, completedTasks.get(0).id);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);

        // Assert the number of incomplete tasks
        assertEquals(1, incompleteTasks.size());

        // Assert the details of the incomplete task
        assertEquals(id1, incompleteTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home", "Urgent");

        // List tasks with the tag "Urgent"
        List<Main.TaskView> urgentTasks = Main.API.list(null, null, null, "urgent", null, null, null);

        // Assert the number of urgent tasks
        assertEquals(2, urgentTasks.size());

        // List tasks with the tag "Home"
        List<Main.TaskView> homeTasks = Main.API.list(null, null, null, "home", null, null, null);

        // Assert the number of home tasks
        assertEquals(1, homeTasks.size());

        // Assert the details of the home task
        assertEquals(id2, homeTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        int id1 = Main.API.create("Task A", 1, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 3, null, "Home", "Urgent");
        int id3 = Main.API.create("Task C", 5, null, "Home", "Urgent");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> priorityTasks = Main.API.list(null, 2, 4, null, null, null, null);

        // Assert the number of tasks within the priority range
        assertEquals(1, priorityTasks.size());

        // Assert the details of the task within the priority range
        assertEquals(id2, priorityTasks.get(0).id);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        int id1 = Main.API.create("Task A", 1, "2023-12-30", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 3, "2024-01-10", "Home", "Urgent");
        int id3 = Main.API.create("Task C", 5, "2024-01-15", "Home", "Urgent");

        // List tasks due between 2024-01-01 and 2024-01-15
        List<Main.TaskView> dueTasks = Main.API.list(null, null, null, null, "2024-01-15", "2024-01-01", null);

        // Assert the number of tasks within the due date range
        assertEquals(2, dueTasks.size());

        // Assert the details of the tasks within the due date range
        assertEquals(id2, dueTasks.get(0).id);
        assertEquals(id3, dueTasks.get(1).id);
    }

    @Test
    public void testDefaultSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-15", "Home", "Urgent");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Assert the sorting order
        assertEquals("null", tasks.get(0).dueIso); // Task B (no due date, nulls last)
        assertEquals("2024-01-10", tasks.get(1).dueIso); // Task A (earlier due date)
        assertEquals("2024-01-15", tasks.get(2).dueIso); // Task C (later due date)

        // Assert the priority ordering within the same due date
        assertEquals(2, tasks.get(2).priority); // Task C (higher priority)
        assertEquals(5, tasks.get(1).priority); // Task A (lower priority)

        // Assert the ID ordering within the same priority and due date
        assertEquals(2, tasks.get(0).id); // Task B (earlier ID)
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize the tasks
        String summary = Main.API.summarize(tasks);

        // Define the expected summary
        String expectedSummary = "2|Task B|5||false|home\n1|Task A|3|2024-01-10|false|urgent,work";

        // Assert the summary matches the expected output
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Attempt to create a task with an invalid title
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work", "Urgent");
        });

        // Attempt to create a task with an invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });

        // Attempt to create a task with an invalid date
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 3, "2024-13-32", "Work", "Urgent");
        });

        // Attempt to edit a task with an invalid title
        int id = Main.API.create("Initial Title", 2, "2023-12-31", "Tag1");
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(id, "", 5, "2024-01-01", "Tag2");
        });

        // Attempt to edit a task with an invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(id, "Updated Title", 0, "2024-01-01", "Tag2");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(id, "Updated Title", 6, "2024-01-01", "Tag2");
        });

        // Attempt to edit a task with an invalid date
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(id, "Updated Title", 5, "2024-13-32", "Tag2");
        });
    }
}