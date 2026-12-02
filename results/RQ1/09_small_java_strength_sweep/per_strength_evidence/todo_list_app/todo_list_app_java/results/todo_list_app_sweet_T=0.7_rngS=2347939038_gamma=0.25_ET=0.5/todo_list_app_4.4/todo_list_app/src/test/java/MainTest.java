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
    void testCreateAndGetTasks() {
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        assertEquals(1, id1);
        assertEquals(2, id2);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(t -> t.id == id1).findFirst().orElseThrow();
        Main.TaskView taskB = tasks.stream().filter(t -> t.id == id2).findFirst().orElseThrow();

        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", taskA.toString());
        assertEquals("2|Task B|5||false|home", taskB.toString());
    }

    @Test
    void testEditTask() {
        int id = Main.API.create("Initial Title", 4, "2024-02-15", "Tag1", "Tag2");

        Main.API.edit(id, "Updated Title", 2, "2024-02-14", "Tag3");
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).stream()
                                             .filter(t -> t.id == id)
                                             .findFirst()
                                             .orElseThrow();

        assertEquals("1|Updated Title|2|2024-02-14|false|tag1,tag2,tag3", task.toString());
    }

    @Test
    void testDeleteTask() {
        int id = Main.API.create("Task to Delete", 4, "2024-02-15", "Tag1");

        Main.API.delete(id);
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSetTaskCompleted() {
        int id = Main.API.create("Complete Me", 4, "2024-02-15", "Tag1");

        Main.API.setCompleted(id, true);
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).stream()
                                             .filter(t -> t.id == id)
                                             .findFirst()
                                             .orElseThrow();

        assertEquals("1|Complete Me|4|2024-02-15|true|tag1", task.toString());
    }

    @Test
    void testFilterTasksByCompleted() {
        Main.API.create("Completed Task", 4, "2024-02-15", "Tag1");
        Main.API.create("Incomplete Task", 4, "2024-02-15", "Tag1");
        Main.API.setCompleted(1, true);

        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals(1, incompleteTasks.size());

        assertEquals("1|Completed Task|4|2024-02-15|true|tag1", completedTasks.get(0).toString());
        assertEquals("2|Incomplete Task|4|2024-02-15|false|tag1", incompleteTasks.get(0).toString());
    }

    @Test
    void testFilterTasksByTag() {
        Main.API.create("Task A", 4, "2024-02-15", "Tag1", "Tag2");
        Main.API.create("Task B", 4, "2024-02-15", "Tag3");

        List<Main.TaskView> filteredTasks = Main.API.list(null, null, null, "tag2", null, null, null);
        assertEquals(1, filteredTasks.size());

        Main.TaskView taskA = filteredTasks.get(0);
        assertEquals("1|Task A|4|2024-02-15|false|tag1,tag2", taskA.toString());
    }

    @Test
    void testFilterTasksByPriorityRange() {
        Main.API.create("Low Priority", 1, "2024-02-15", "Tag1");
        Main.API.create("Mid Priority", 3, "2024-02-15", "Tag1");
        Main.API.create("High Priority", 5, "2024-02-15", "Tag1");

        List<Main.TaskView> filteredTasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(1, filteredTasks.size());

        Main.TaskView taskA = filteredTasks.get(0);
        assertEquals("2|Mid Priority|3|2024-02-15|false|tag1", taskA.toString());
    }

    @Test
    void testFilterTasksByDueBounds() {
        Main.API.create("Past Due", 4, "2024-02-14", "Tag1");
        Main.API.create("Future Due", 4, "2024-02-16", "Tag1");
        Main.API.create("On Due Date", 4, "2024-02-15", "Tag1");

        List<Main.TaskView> filteredTasks = Main.API.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(1, filteredTasks.size());

        Main.TaskView taskA = filteredTasks.get(0);
        assertEquals("3|On Due Date|4|2024-02-15|false|tag1", taskA.toString());
    }

    @Test
    void testSortTasksByDefaultComparator() {
        Main.API.create("Task C", 4, "2024-02-15", "Tag1");
        Main.API.create("Task B", 4, "2024-02-14", "Tag1");
        Main.API.create("Task A", 4, "2024-02-15", "Tag1");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertEquals("2|Task B|4|2024-02-14|false|tag1", tasks.get(0).toString());
        assertEquals("3|Task A|4|2024-02-15|false|tag1", tasks.get(1).toString());
        assertEquals("1|Task C|4|2024-02-15|false|tag1", tasks.get(2).toString());
    }

    @Test
    void testSummarizeTasks() {
        Main.API.create("Task X", 4, "2024-02-15", "Tag1", "Tag2");
        Main.API.create("Task Y", 4, "2024-02-15", "Tag3");
        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        assertEquals("1|Task X|4|2024-02-15|false|tag1,tag2\n2|Task Y|4|2024-02-15|true|tag3", summary);
    }

    @Test
    void testValidationRules() {
        // Testing for null/blank title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 4, "2024-02-15", "Tag1");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        // Testing for null tags
        Main.API.create("Valid Task", 4, "2024-02-15"); // No exception should be thrown

        // Testing for null/invalid due date
        Main.API.create("Valid Task 2", 4, null); // No exception should be thrown
        Main.API.create("Invalid Date Task", 4, "invalid-date", "Tag1");

        // Testing for priority range
        Main.API.create("Lowest Priority", 1, "2024-02-15", "Tag1");
        Main.API.create("Highest Priority", 5, "2024-02-15", "Tag1");

        // Out of range low
        Exception priorityExceptionLow = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Too Low Priority", 0, "2024-02-15", "Tag1");
        });
        assertEquals("Priority must be between 1 and 5", priorityExceptionLow.getMessage());

        // Out of range high
        Exception priorityExceptionHigh = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Too High Priority", 6, "2024-02-15", "Tag1");
        });
        assertEquals("Priority must be between 1 and 5", priorityExceptionHigh.getMessage());
    }
}